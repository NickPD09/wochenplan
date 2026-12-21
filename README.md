# Slovenčina & Čeština – Android-Apps

Deine Lern-App als echte Android-App (WebView, offline, mit slowakischer Sprachausgabe).

## Weg A: Android Studio
1. Android Studio installieren und diesen Ordner öffnen (*File → Open*).
2. Warten, bis Gradle fertig synchronisiert hat.
3. *Build → Build App Bundle(s) / APK(s) → Build APK(s)*.
4. Die APK liegt danach in `app/build/outputs/apk/debug/app-debug.apk`.

## Weg B: Ohne Android Studio (GitHub Actions)
1. Neues GitHub-Repo anlegen und den Inhalt dieses Ordners hochladen (inkl. `.github`).
2. Im Repo auf **Actions** → „APK bauen“ → warten (~3 Minuten).
3. Beim fertigen Lauf unter **Artifacts** `Slovencina-apk` herunterladen und entpacken.

## Installieren
APK aufs Handy kopieren, antippen, „Aus dieser Quelle installieren“ erlauben.

## Hinweise
- Sprachausgabe: nutzt die Android-Sprachausgabe. Falls stumm: *Einstellungen → Text-in-Sprache* und Slowakisch-Stimme laden.
- Der Übersetzer-Tab ist ausgeblendet (er funktioniert nur innerhalb von Claude).
- Fortschritt wird in der App gespeichert, aber nicht aus dem Browser übernommen.
