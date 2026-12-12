#!/bin/bash
# Bildirim panelindeki hizli su butonu icin yerel Android kodunu ekler.
cd "$(dirname "$0")/.."
D=android/app/src/main/java/com/benim/planlayici
M=android/app/src/main/AndroidManifest.xml
if [ ! -f "$D/MainActivity.java" ]; then
  echo "MainActivity bulunamadi, su paneli atlandi"
  exit 0
fi
cp "$D/MainActivity.java" /tmp/MainActivity.java.bak
cp "$M" /tmp/Manifest.bak
cp native/*.java "$D/"
grep -q WaterReceiver "$M" || sed -i 's#</application>#        <receiver android:name=".WaterReceiver" android:exported="false" />\n    </application>#' "$M"
echo "Su paneli eklendi"
