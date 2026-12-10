# waipu-Wächter

Kleine Android-App für den waipu.tv 4K Stick (ohne Root): Startet sich die waipu-App von selbst (z. B. beim Einschalten), öffnet der Wächter sofort den Startbildschirm, z. B. Projectivy. Andere Apps (AZE IPTV, Play Store, YouTube …) bleiben unberührt.

**Download:** https://github.com/Postmen1971/waipu-waechter/releases/latest/download/waipu-Waechter.apk

## Einschalten (einmalig)
App öffnen → „Bedienungshilfen öffnen“ → „waipu-Wächter“ einschalten. Oder per ADB:

```
adb connect 192.168.178.155:5555
adb install waipu-Waechter.apk
adb shell settings get secure enabled_accessibility_services
adb shell settings put secure enabled_accessibility_services "<AUSGABE_VON_OBEN>:de.aze.waechter/.WaechterService"
adb shell settings put secure accessibility_enabled 1
adb reboot
```

Den bisherigen Wert vorne stehen lassen, sonst fliegt Projectivy aus den Bedienungshilfen.
