#!/bin/bash
# Su paneli derlenemezse yerel kodu geri alir.
cd "$(dirname "$0")/.."
D=android/app/src/main/java/com/benim/planlayici
M=android/app/src/main/AndroidManifest.xml
rm -f "$D/WaterPanel.java" "$D/WaterReceiver.java" "$D/WaterPanelPlugin.java"
[ -f /tmp/MainActivity.java.bak ] && cp /tmp/MainActivity.java.bak "$D/MainActivity.java"
[ -f /tmp/Manifest.bak ] && cp /tmp/Manifest.bak "$M"
echo "Su paneli geri alindi"
