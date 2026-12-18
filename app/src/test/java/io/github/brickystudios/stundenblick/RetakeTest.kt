package io.github.brickystudios.stundenblick

import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.LocalDateTime

class RetakeTest {
    // invented names, in the layout of a WordPress table plugin: header row, an empty first row, entities, "M 08" with a space
    private val page = """
        <h2>Nachschreibklausuren</h2><p>Hinweis &#8211; kurzfristige Änderungen</p>
        <table id="t1"><thead><tr class="row-1">
          <th>Nachname</th><th>Vorname</th><th>Stufe</th><th>Kursart</th><th>Fach</th><th>Lehrer/in</th><th>Datum</th><th>Uhrzeit</th><th>Raum</th>
        </tr></thead><tbody>
        <tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td></tr>
        <tr><td>M.</td><td>Anna</td><td>Q2</td><td>GK</td><td>Englisch</td><td>Becker</td><td>21.12.26</td><td>8.30-11.30</td><td>M 08</td></tr>
        <tr><td>M.</td><td>Anna</td><td>EF</td><td>GK</td><td>Deutsch</td><td>Becker</td><td>21.01.27</td><td>8.00-9.30</td><td>012</td></tr>
        <tr><td>K.</td><td>Anna</td><td>Q2</td><td>LK</td><td>Mathe</td><td>Vogel</td><td>22.12.26</td><td>8.00–11.45</td><td>012</td></tr>
        <tr><td>M.</td><td>Anna Lena</td><td>Q2</td><td>LK</td><td>Biologie</td><td>Vogel</td><td>22.12.26</td><td>8.00-11.45</td><td>012</td></tr>
        <tr><td>M.</td><td>Anna</td><td>Q2</td><td>GK</td><td>Physik</td><td>Vogel</td><td>17.12.26</td><td>8.00-9.30</td><td>012</td></tr>
        <tr><td>M.</td><td>Anna</td><td>Q2</td><td>GK</td><td>Kunst</td><td>Vogel</td><td>23.12.2026</td><td>nach Absprache</td><td>Atelier</td></tr>
        </tbody></table>"""
    private val today = LocalDate.of(2026, 12, 18)

    @Test fun readsTheTable() {
        val rows = RetakeParse.table(page)
        assertEquals("empty row dropped", 6, rows.size)
        val r = rows.first()
        assertEquals(listOf("M.", "Anna", "Q2", "GK", "Englisch", "Becker", "M 08"), listOf(r.last, r.first, r.grade, r.course, r.subject, r.teacher, r.room))
        assertEquals(LocalDateTime.of(2026, 12, 21, 8, 30), r.start)
        assertEquals(LocalDateTime.of(2026, 12, 21, 11, 30), r.end)
        assertEquals("en dash between the times", LocalDateTime.of(2026, 12, 22, 11, 45), rows[2].end)
        assertEquals("four-digit year, no time", LocalDateTime.of(2026, 12, 23, 0, 0), rows[5].start)
        assertTrue(RetakeParse.table("<table><tr><th>Name</th><th>Zeit</th></tr><tr><td>A</td><td>8.00</td></tr></table>").isEmpty())
    }

    @Test fun keepsOnlyMyRows() {
        val rows = RetakeParse.table(page)
        val mine = RetakeParse.mine(rows, "Muster Anna", setOf("Q2"), today)
        // not EF (other grade), not K. (other surname), not Anna Lena (other first name), not 17.12. (past)
        assertEquals(listOf("Englisch", "Kunst"), mine.map { it.subject })
        assertEquals("name order as the user types it", mine, RetakeParse.mine(rows, "anna müster", setOf("Q2"), today))
        assertEquals("class unknown: grade not checked", 3, RetakeParse.mine(rows, "Muster Anna", emptySet(), today).size)
        // a table may list only the first of two first names, so plain "Anna" counts too
        assertEquals("two first names", listOf("Englisch", "Biologie", "Kunst"), RetakeParse.mine(rows, "Muster Anna Lena", setOf("Q2"), today).map { it.subject })
        assertTrue(RetakeParse.mine(rows, "", setOf("Q2"), today).isEmpty())
    }

    @Test fun becomesAnExamTheScreensShow() {
        val master = Master(mapOf(Kind.ROOM to listOf(Element(Kind.ROOM, 7, "M08"))), emptyList(), emptyList())
        val (english, art) = RetakeParse.mine(RetakeParse.table(page), "Muster Anna", setOf("Q2"), today)
        val e = InfoParse.exams(JSONObject().put("exams", JSONArray().put(RetakeParse.exam(english, master)).put(RetakeParse.exam(art, master))))
        assertEquals("Englisch GK (Nachschreiben)", e[0].name)
        assertEquals("room found in Untis", listOf(7L), e[0].roomIds)
        assertEquals("bei Becker", e[0].text)
        assertEquals(LocalDateTime.of(2026, 12, 21, 8, 30), e[0].start)
        assertEquals("room and time as written", "bei Vogel, Raum Atelier, nach Absprache", e[1].text)
        assertTrue("never an Untis id", e.all { it.id < 0 })
        assertEquals("same row, same id", RetakeParse.exam(english, master).getLong("id"), RetakeParse.exam(english, null).getLong("id"))
    }

    @Test fun newRetakesBecomeMessages() {
        val master = Master(mapOf(Kind.ROOM to listOf(Element(Kind.ROOM, 7, "M08"))), emptyList(), emptyList())
        val (english, art) = RetakeParse.mine(RetakeParse.table(page), "Muster Anna", setOf("Q2"), today)
        val exams = InfoParse.exams(JSONObject().put("exams", JSONArray().put(RetakeParse.exam(english, master)).put(RetakeParse.exam(art, master))))
        assertEquals(listOf("Neu: Englisch GK (Nachschreiben) am Mo. 21.12., 08:30, Raum M08", "Neu: Kunst GK (Nachschreiben) am Mi. 23.12."),
            RetakeParse.news(emptySet(), exams, master))
        assertTrue("known ids stay quiet", RetakeParse.news(exams.map { it.id }.toSet(), exams, master).isEmpty())
        val moved = InfoParse.exams(JSONObject().put("exams", JSONArray().put(RetakeParse.exam(english.copy(start = english.start.plusDays(1), end = english.end.plusDays(1)), master))))
        assertEquals("a moved date is news", 1, RetakeParse.news(exams.map { it.id }.toSet(), moved, master).size)
    }

    @Test fun showsInThePlanAndStrikesTheLessonsBelow() {
        val (english, art) = RetakeParse.mine(RetakeParse.table(page), "Muster Anna", setOf("Q2"), today)
        val exams = InfoParse.exams(JSONObject().put("exams", JSONArray().put(RetakeParse.exam(english, null)).put(RetakeParse.exam(art, null))))
        fun lesson(id: Long, h: Int, m: Int) = Period(id, id, LocalDateTime.of(2026, 12, 21, h, m), LocalDateTime.of(2026, 12, 21, h, m).plusMinutes(45),
            listOf(Ref(Kind.SUBJECT, 5, 0)), emptySet())
        val plan = listOf(lesson(1, 8, 0), lesson(2, 9, 40), lesson(3, 11, 30))
        val shown = Derive.retakes(plan, exams, LocalDate.of(2026, 12, 21))
        assertEquals("the retake joins the plan, the one without a time does not", 4, shown.size)
        val retake = shown.single { it.isExam }
        assertEquals("Englisch GK (Nachschreiben)", retake.lessonText)
        assertEquals(LocalDateTime.of(2026, 12, 21, 11, 30), retake.end)
        assertEquals("8:00 and 9:40 overlap 8:30–11:30, 11:30 starts as it ends", listOf(1L, 2L), shown.filter { it.cancelled }.map { it.id })
        assertEquals("Nachschreibklausur", shown.first { it.id == 1L }.substText)
        assertEquals("other week: untouched", plan, Derive.retakes(plan, exams, LocalDate.of(2026, 12, 14)))
    }
}
