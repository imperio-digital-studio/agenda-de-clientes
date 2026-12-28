#!/usr/bin/env bash
set -x
PKG=br.com.imperiodigital.agendadeclientes
APK=app/build/outputs/apk/standalone/release/agenda-de-clientes.apk
adb install -r "$APK" || exit 11
adb shell cmd package resolve-activity --brief -a android.intent.action.MAIN -c android.intent.category.LAUNCHER $PKG | tee launcher.txt
grep -q "$PKG" launcher.txt || exit 12
adb shell monkey -p $PKG -c android.intent.category.LAUNCHER 1
sleep 12
adb shell pidof $PKG | tee pid.txt
test -s pid.txt || exit 13
adb shell dumpsys activity activities > activities.txt
grep -m2 -E "topResumedActivity|mResumedActivity" activities.txt | tee resumed.txt
grep -q "$PKG" resumed.txt || exit 14
for i in $(seq 1 12); do
  adb shell uiautomator dump /sdcard/ui.xml >/dev/null 2>&1
  adb pull /sdcard/ui.xml ui-inicial.xml >/dev/null 2>&1
  grep -qi 'Apoiar o app' ui-inicial.xml && break
  sleep 8
done
adb exec-out screencap -p > tela-inicial-claro.png
grep -oE '(text|content-desc)="[^"]*"' ui-inicial.xml | sort -u | tee textos-inicial.txt
grep -qi 'Agenda de Clientes' textos-inicial.txt || { echo "SEM NOME PT-BR"; exit 17; }
grep -qi 'Apoiar o app' textos-inicial.txt || { echo "SEM AREA DE DOACAO"; exit 18; }
grep -qi 'Clientes' textos-inicial.txt || { echo "SEM PT-BR"; exit 19; }
if grep -qiE 'Customer Database|Georg Sieber|Buy now|Not licensed' textos-inicial.txt; then
  echo "TELA INICIAL AINDA COM MARCA ANTIGA"; exit 20
fi
echo "pt-BR, doacao e marca conferidos" | tee traducao.txt
adb logcat -d > logcat.txt
grep -iE "FATAL EXCEPTION" logcat.txt > crash.txt || true
test ! -s crash.txt || exit 15
adb shell cmd uimode night yes
sleep 3
adb shell am force-stop $PKG
adb shell monkey -p $PKG -c android.intent.category.LAUNCHER 1
sleep 12
adb shell pidof $PKG || exit 16
adb exec-out screencap -p > tela-inicial-escuro.png
adb shell uiautomator dump /sdcard/ui.xml
adb pull /sdcard/ui.xml ui-escuro.xml
adb shell cmd uimode night no
echo "TESTE-EMULADOR-OK" | tee resultado.txt
