<p align="center"><img src="docs/bilder/social-preview.png" width="860" alt="Stundenblick, Untis-Stundenplan-App für Android: Wochenraster mit Entfall, Vertretung, Raumänderung und Klausur farbig markiert"></p>

<h1 align="center">Stundenblick: Untis-Stundenplan-App für Android, quelloffener Nachfolger von BetterUntis</h1>

<p align="center"><strong>Alle Stundenpläne, die deine Schule in WebUntis für dich freigibt: deine Klasse, andere Klassen, Lehrkräfte, Räume. Ausfall, Vertretung, Raumänderung und Klausur sind farbig markiert, du siehst die freien Räume der ganzen Schule, Oberstufenkurse lassen sich ausblenden, der Plan bleibt offline lesbar, und eine Meldung kommt, wenn sich etwas ändert. Ohne Tracking, ohne Google-Dienste, 1,5 MB groß, GPL-3.0.</strong></p>

<p align="center">
  <a href="https://kotlinlang.org/"><img alt="Made with Kotlin" src="https://img.shields.io/badge/made_with-Kotlin-0B0D14?style=for-the-badge&logo=kotlin&logoColor=EEF0F5"></a>
  <br>
  <a href="#größe-und-tempo"><img alt="APK 1,5 MB" src="https://img.shields.io/badge/APK-1%2C5_MB-F2C230?labelColor=0B0D14"></a>
  <a href="#installieren"><img alt="Android 8.0 oder neuer" src="https://img.shields.io/badge/Android-8.0%2B-F2C230?logo=android&logoColor=EEF0F5&labelColor=0B0D14"></a>
  <a href="#datenschutz"><img alt="Ohne Google-Dienste, läuft auf GrapheneOS" src="https://img.shields.io/badge/GrapheneOS-ohne_Google--Dienste-F2C230?labelColor=0B0D14"></a>
  <a href="https://developer.android.com/compose"><img alt="Jetpack Compose" src="https://img.shields.io/badge/UI-Jetpack_Compose-F2C230?logo=jetpackcompose&logoColor=EEF0F5&labelColor=0B0D14"></a>
  <a href="https://github.com/BrickyStudios/stundenblick/actions/workflows/ci.yml"><img alt="Tests" src="https://img.shields.io/github/actions/workflow/status/BrickyStudios/stundenblick/ci.yml?label=tests&color=F2C230&labelColor=0B0D14"></a>
  <a href="LICENSE"><img alt="Lizenz GPL-3.0" src="https://img.shields.io/badge/license-GPL--3.0-F2C230?labelColor=0B0D14"></a>
  <a href="https://github.com/BrickyStudios/stundenblick/commits/main"><img alt="Letzter Commit" src="https://img.shields.io/github/last-commit/BrickyStudios/stundenblick?color=F2C230&labelColor=0B0D14"></a>
</p>

<p align="center">
  <a href="https://github.com/BrickyStudios/stundenblick/releases/latest/download/Stundenblick.apk"><img alt="Stundenblick.apk herunterladen" src="https://img.shields.io/badge/Download-Stundenblick.apk-F2C230?style=for-the-badge&logo=android&logoColor=14120A&labelColor=F2C230&color=0B0D14"></a>
  <a href="https://brickystudios.github.io/stundenblick/"><img alt="Website" src="https://img.shields.io/badge/Website-Deutsch-0B0D14?style=for-the-badge&labelColor=0B0D14&color=1A1E28"></a>
</p>

<p align="center">
  <img src="docs/bilder/1-woche.png" width="200" alt="Die ganze Woche auf einen Blick: Wochenraster mit Entfall, Vertretung, Raumänderung und Klausur">
  <img src="docs/bilder/2-heute.png" width="200" alt="Heute-Seite: laufende Stunde mit Restminuten, darunter der Rest des Tages mit Zeit, Fach und Raum, Hausaufgaben bis morgen">
  <img src="docs/bilder/3-schule.png" width="200" alt="Freie Räume der ganzen Schule in der 3. Stunde, jeweils frei bis wann">
  <img src="docs/bilder/4-anmelden.png" width="200" alt="Anmeldung per QR-Code aus WebUntis, auch mit Zwei-Faktor">
</p>
<p align="center"><sub>Screenshots aus der eingebauten Demo-Schule. Alle Namen dort sind erfunden.</sub></p>

## Warum

[BetterUntis](https://github.com/SapuSeven/BetterUntis) hat seit November 2023 keine stabile Version mehr bekommen. Die Untis-Schnittstelle dahinter läuft weiter (geprüft am 15.11.2026), aber Untis baut um: Konten mit Zwei-Faktor-Anmeldung kommen über Benutzername und Passwort nicht mehr rein, und manche Konten sehen ihren eigenen Plan leer. Stundenblick ist ein neu geschriebener Client für dieselbe Schnittstelle, die auch die offizielle App nutzt.

## Größe und Tempo

In Stundenblick steckt außer den Android-Bausteinen (AndroidX, Jetpack Compose) keine fremde Bibliothek, also keine Werbung, kein Tracking, kein Firebase und keine Google-Dienste. Netzwerk und JSON laufen über das, was Android schon mitbringt.

| | Stundenblick 0.12 |
| --- | --- |
| Download (APK) | 1,5 MB |
| Installiert | 3,9 MB |
| Kaltstart bis zum ersten Bild | 0,6 s (Median aus 10) |
| Wiederöffnen aus dem Hintergrund | 0,06 s (Median aus 10) |
| Arbeitsspeicher (PSS) | 30 MB |

<sub>Gemessen am 15.11.2026 im Android-Emulator (Android 14, x86_64) mit der Demo-Schule, per `adb shell am start -W` und `dumpsys meminfo`.</sub>

## Was die App kann

- **Heute-Seite:** die laufende Stunde mit Raum und Restminuten, darunter der Rest des Tages mit Zeit, Fach und Raum, Änderungen seit gestern, nach Schulschluss der nächste Schultag, die Woche in Zahlen und der Ferien-Countdown.
- **Jeder freigegebene Plan:** eigene Klasse, andere Klassen, Lehrkräfte, Räume, Fächer, mit Suche und Favoriten. Über fremden Plänen steht, wo die Lehrkraft oder Klasse gerade ist. Namen in den Details öffnen deren Plan.
- **Änderungen auf einen Blick:** Entfall rot und durchgestrichen, Vertretung, Raumänderung und Zusatzstunde gelb mit dem alten Namen daneben, Klausur weiß gerahmt, neue Änderungen mit gelbem Punkt markiert. EVA (Lehrkraft gestrichen, ohne Vertretung) steht als Entfall da, mit dem Text der Schule. Ein Ausflug oder eine Klausur über mehrere Kurse ersetzt die Stunden darunter, statt sie als Entfall zu zeigen; eine Klausur über fünf Stunden zählt als eine. Jedes Fach steht als farbiges Kürzel da, in der Farbe, die ihm die Schule in Untis gibt; zu dunkle Farben hellt die App auf, damit das Kürzel lesbar bleibt.
- **Woche oder Tag:** Wochenraster mit Doppelstunden als Block, Jetzt-Linie und Kursnamen; Tagesliste mit Pausen und Freistunden.
- **Die ganze Woche, auch wenn die Schule nur morgen zeigt:** Tage, die Untis noch nicht freigibt, füllt die App blass mit dem normalen Plan aus einer früheren Woche, ohne Ausfälle und Vertretungen. Sobald die Schule den Tag freigibt, stehen dort die echten Stunden.
- **Schule auf einen Blick:** alle freien Räume einer Stunde, bis wann sie frei sind und ob sie durch Entfall frei wurden, dazu wer wo Unterricht hat, durchsuchbar nach Klasse, Kurs, Lehrkraft oder Raum. Gibt die Schule Raum- oder Lehrkraftpläne nicht frei, setzt die App sie aus den Klassenplänen zusammen.
- **Raumfinder** wie bei BetterUntis: einzelne Räume wählen und sehen, ob sie jetzt frei sind und bis wann.
- **Info Center** wie bei BetterUntis: Klausuren, Hausaufgaben zum Abhaken, Nachricht des Tages, Sprechstunden mit Mail und Telefon, eigene Fehlzeiten. Was die Schule nicht freigibt, taucht nicht auf.
- **Nachschreibklausuren:** stehen die Nachschreibtermine als Tabelle auf der Webseite deiner Schule, trägst du die Adresse einmal in den Einstellungen ein. Die App liest die Tabelle alle zwei Stunden, sucht deinen Namen (aus Untis oder selbst eingetragen) und zeigt deine Termine im Plan, bei den Klausuren und auf der Heute-Seite. Deine Stunden in der Zeit sind im Plan durchgestrichen. Kommt ein neuer Termin dazu oder ändert sich einer, kommt eine Meldung, wenn Meldungen an sind. Gespeichert werden nur deine Zeilen.
- **Pausen-Info** wie bei BetterUntis: in jeder Pause still die nächste Stunde mit Raum.
- **Alarm** (abschaltbar, aus ab Werk): klingelt wie ein Wecker, auch auf lautlos und bei gesperrtem Handy mit eigenem Alarm-Bildschirm, sobald eine Stunde entfällt, ins Foyer verlegt wird oder EVA (eigenverantwortliches Arbeiten) eingetragen wird, bis du ihn ausstellst, höchstens 10 Minuten (die Meldung bleibt danach stehen). Nur in deinen Uhrzeiten (ab Werk 6 bis 22 Uhr) und auf Wunsch nicht während des Unterrichts; was dazwischen kommt, klingelt danach, falls es dann noch gilt.
- **Stunden-Details:** Stundeninhalt, Hausaufgaben und Infotext, soweit die Schule sie einträgt.
- **Kurse ausblenden:** in den Einstellungen oder per langem Druck auf eine Stunde, mit Rückgängig.
- **Offline, Meldungen, Widget:** geladene Wochen bleiben gespeichert; einmal pro Stunde prüft die App diese und die nächste Woche und meldet neue Ausfälle, Vertretungen, Raumänderungen und Klausuren; das Widget zeigt den Tag.
- **Änderungsverlauf** der letzten 60 Tage und ein **Verbindungstest**, der zeigt, welche Infos deine Schule freigibt (Klausuren, Hausaufgaben, Nachrichten, Sprechstunden, Fehlzeiten), ohne Inhalte auszugeben.
- **Demo-Schule:** ausprobieren ohne Konto.

## Was sie nicht kann

- Sie zeigt nur, was deine Schule für dein Konto freigibt. Blendet die Schule Lehrkräfte oder fremde Klassen aus, fehlen sie auch hier.
- Abwesenheiten melden und Nachrichten schreiben fehlen bewusst.
- Die voraussichtliche Woche kennt keine A/B-Wochen: sie übernimmt immer die nächstgelegene frühere Woche.
- Nur Android. Eine iOS-Version bräuchte ein Apple-Entwicklerkonto und die App-Store-Prüfung.

## Installieren

1. [`Stundenblick.apk`](https://github.com/BrickyStudios/stundenblick/releases/latest/download/Stundenblick.apk) herunterladen und installieren (Android 8.0 oder neuer). Mit [Obtainium](https://github.com/ImranR98/Obtainium) bleibt sie aktuell, die App kann sich aber auch selbst aktualisieren.
2. Anmelden, am besten per QR-Code: WebUntis im Browser öffnen → Profil → Freigaben → „Anzeigen“. Den QR-Code mit der Kamera-App scannen, sie öffnet Stundenblick. Das klappt auch mit Zwei-Faktor-Anmeldung und mit IServ-Konten.
3. Alternativ die Schule suchen und mit Benutzername und Passwort anmelden, oder ohne Anmeldung, falls deine Schule öffentliche Pläne hat.

**Stand 0.12:** Demo, Schulsuche, anonymer Zugang und alle Ansichten sind auf dem Emulator getestet, die Anmeldung per QR-Code mit einem echten Schulkonto (Microsoft-Anmeldung) ebenfalls. Passwort- und 2FA-Anmeldung sind noch nicht mit echten Konten getestet. Wenn etwas hakt: Einstellungen → Verbindungstest → Kopieren und als [Issue](https://github.com/BrickyStudios/stundenblick/issues) einreichen.

## Datenschutz

- Kein eigener Server, kein Konto, kein Tracking.
- Die App spricht nur mit dem WebUntis-Server deiner Schule, für Updates mit GitHub und, wenn du eine eingetragen hast, mit der Seite mit den Nachschreibklausuren. Die Update-Prüfung lässt sich abschalten.
- Die Ansicht „Schule“ lädt die Klassenpläne erst, wenn du es antippst: eine Anfrage pro Klasse, danach 6 Stunden aus dem Speicher.
- Dein Passwort wird nicht gespeichert, nur der Zugangsschlüssel, den Untis dafür ausgibt. Er liegt im privaten App-Speicher und ist von Backups ausgenommen.

## Selbst bauen

```bash
./gradlew testDebugUnitTest assembleDebug   # JDK 17
```

Die Tests prüfen den Einmal-Code (RFC-6238-Vektoren), den QR-Link inklusive fremder Server, die Fehlertexte, den Parser an der Demo-Schule, den Kursfilter, den Abgleich für Meldungen, dass der Verbindungstest keine Geheimnisse enthält, Doppelstunden, Pausen und Freistunden, die freien Räume, die voraussichtliche Woche und das Info Center.

## Rechtliches

Stundenblick ist nicht mit der Untis GmbH verbunden. „Untis“ und „WebUntis“ sind Marken der Untis GmbH. Die Schnittstellen-Kenntnisse stammen aus dem Quellcode von [BetterUntis](https://github.com/SapuSeven/BetterUntis) (GPL-3.0) und eigenen Abrufen.

Lizenz: [GPL-3.0](LICENSE)
