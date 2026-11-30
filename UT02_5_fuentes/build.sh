#!/bin/sh
# Genera loginfx.jar (clases + código fuente + recursos) y doc/ dentro del repositorio.
# Uso: FX=/ruta/javafx-sdk/lib ./build.sh
set -e
cd "$(dirname "$0")"
REPO=../UT02_5_LoginFX
FX="${FX:?Indica la carpeta lib de JavaFX: FX=/ruta/javafx-sdk/lib ./build.sh}"
rm -rf build "$REPO/doc"
javac --release 21 --module-path "$FX" --add-modules javafx.controls,javafx.fxml -d build src/loginfx/*.java
cp src/loginfx/*.fxml src/loginfx/*.css src/loginfx/*.java build/loginfx/
printf 'Class-Path: lib/mysql-connector-j-9.7.0.jar\n' > build/manifest.txt
jar cfm "$REPO/loginfx.jar" build/manifest.txt -C build loginfx
javadoc -quiet --module-path "$FX" --add-modules javafx.controls,javafx.fxml -d "$REPO/doc" \
        -sourcepath src -encoding UTF-8 -charset UTF-8 -windowtitle "loginfx" loginfx 2>/dev/null
rm -rf build
echo "OK: loginfx.jar y doc/"
