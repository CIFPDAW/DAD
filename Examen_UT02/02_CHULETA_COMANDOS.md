# Chuleta de comandos UT02

`$FX` = carpeta **lib** del JavaFX SDK (p. ej. `export FX=~/javafx-sdk-25/lib`). En Windows: `%FX%` y separador `;` en vez de `:`.

## Versiones / comprobar entorno
```bash
java --version
javac --version
javadoc --version
jar --version
echo $FX            # Windows: echo %FX%
```

## Compilar (javac)
```bash
javac Hola.java                                             # clase sin paquete
javac -d clases paquete/*.java                              # .class en carpeta clases/paquete/
javac --module-path $FX --add-modules javafx.controls,javafx.fxml -d clases paquete/*.java      # JavaFX
javac --module-path $FX --add-modules javafx.controls,javafx.fxml -cp login.jar:hello.jar Launcher.java   # con jars externos
javac --release 21 ...                                      # compilar para Java 21
```
Los .fxml/.css NO los copia javac: `cp paquete/*.fxml paquete/*.css clases/paquete/`

## Ejecutar (java)
```bash
java -cp clases paquete.Main                                # clase compilada (nombre completo con paquete)
java --module-path $FX --add-modules javafx.controls,javafx.fxml -cp clases:lib/mysql-connector-j-9.4.0.jar paquete.Main
java --module-path $FX --add-modules javafx.controls,javafx.fxml -jar app.jar                     # jar ejecutable
java --module-path $FX --add-modules javafx.graphics,javafx.fxml,javafx.controls -cp :./login.jar:./hello.jar --enable-native-access=javafx.graphics HelloApp_Launcher.java   # fichero fuente (compila en memoria)
java ... -cp :../login.jar:../hello.jar ... HelloApp_Launcher.java      # desde subcarpeta launcher/
java ... -cp .:./login.jar ... HelloApp_Launcher.java                   # helloapp descomprimido (sin hello.jar)
```
- `-cp` = `-classpath` = `--class-path`. Sin -cp → solo `.` (no mira dentro de los jar).
- `--enable-native-access=javafx.graphics` quita el aviso de acceso nativo (Java 24+).

## Empaquetar (jar)
```bash
jar cf  app.jar -C clases .                         # crear (manifiesto por defecto)
jar cvf app.jar -C clases .                         # crear mostrando lo que añade (v)
jar cfe app.jar paquete.Main -C clases .            # crear con Main-Class (e = entry point)
jar cfm app.jar manifest.txt -C clases .            # crear con MI manifiesto
jar cfm hello.jar META-INF/MANIFEST.MF helloapp/*.* lib/*.*    # recrear jar (UT02-4)
jar tf  app.jar                                     # listar contenido
jar tf  app.jar | head -30                          # primeras 30 entradas
jar tf  app.jar | wc -l                             # nº de entradas
jar xf  app.jar                                     # extraer todo (el jar se queda)
jar xf  app.jar META-INF/MANIFEST.MF                # extraer un archivo
jar uf  app.jar paquete/Nueva.class                 # añadir/actualizar
jar ufm app.jar manifest.txt                        # actualizar manifiesto
unzip -p app.jar META-INF/MANIFEST.MF               # ver manifiesto sin extraer
```
Opciones: **c** crear · **t** listar · **x** extraer · **u** actualizar · **f** archivo · **m** manifiesto · **e** clase principal · **v** verbose · **-C dir** entrar en dir antes de añadir.

Manifiesto (`manifest.txt`, **acaba en salto de línea**):
```bash
printf 'Main-Class: HelloApp_Launcher\nClass-Path: login.jar hello.jar\n' > manifest_launcher.txt
```
```
Manifest-Version: 1.0
Main-Class: paquete.Main
Class-Path: lib/mysql-connector-j-9.4.0.jar otro.jar
```

### Jar ejecutable del launcher (UT02-4 apdo. 7)
```bash
javac --module-path $FX --add-modules javafx.controls,javafx.graphics,javafx.fxml -cp login.jar:hello.jar -d clases HelloApp_Launcher.java
printf 'Main-Class: HelloApp_Launcher\nClass-Path: login.jar hello.jar\n' > manifest_launcher.txt
jar cfm HelloApp_Launcher.jar manifest_launcher.txt -C clases .
java --module-path $FX --add-modules javafx.graphics,javafx.fxml,javafx.controls --enable-native-access=javafx.graphics -jar HelloApp_Launcher.jar
```

### Jar del componente con fuentes (clases + .java)
```bash
javac --module-path $FX --add-modules javafx.controls,javafx.fxml -d build src/loginfx/*.java
cp src/loginfx/*.java src/loginfx/*.fxml src/loginfx/*.css build/loginfx/
printf 'Class-Path: lib/mysql-connector-j-9.7.0.jar\n' > build/manifest.txt
jar cfm loginfx.jar build/manifest.txt -C build loginfx
```

## Documentación (javadoc)
```bash
javadoc -d doc paquete/*.java
javadoc -d doc -sourcepath src paquete                                    # por paquete
javadoc --module-path $FX --add-modules javafx.controls,javafx.fxml -d doc -sourcepath src -encoding UTF-8 -author -version paquete
open doc/index.html          # Linux: xdg-open · Windows: start
```
`-author` / `-version` incluyen @author/@version · `-private` documenta también lo privado.

## Pruebas unitarias (JUnit 4)
```bash
# instalar (aula)
wget "https://master.dl.sourceforge.net/project/junit/junit/4.10/junit4.10.zip?viasf=1" -O junit4.10.zip
mkdir JUnit && unzip junit4.10.zip -d JUnit/
cd JUnit/junit4.10 && java -cp .:junit-4.10.jar org.junit.runner.JUnitCore junit.tests.AllTests   # probar instalación

# compilar y ejecutar tests
javac -cp .:junit-4.10.jar Calculadora.java CalculadoraTest.java
java  -cp .:junit-4.10.jar org.junit.runner.JUnitCore CalculadoraTest
java  -cp .:/usr/share/java/junit.jar org.junit.runner.JUnitCore CalculadoraTest      # junit del sistema

# JUnit 4.11+ necesita hamcrest
java -cp .:junit-4.13.2.jar:hamcrest-core-1.3.jar org.junit.runner.JUnitCore CalculadoraTest

# probando un componente JavaFX empaquetado
javac --module-path $FX --add-modules javafx.controls,javafx.fxml,javafx.swing -cp .:junit-4.10.jar:../login.jar TestLogin.java
java  --module-path $FX --add-modules javafx.controls,javafx.fxml,javafx.swing --enable-native-access=javafx.graphics -cp .:junit-4.10.jar:../login.jar org.junit.runner.JUnitCore TestLogin
```
JUnit 5:
```bash
javac -cp .:junit-platform-console-standalone-1.7.2.jar CalculadoraTest.java
java -jar junit-platform-console-standalone-1.7.2.jar -cp . --select-class CalculadoraTest
```
Salida: `OK (n tests)` o `Tests run: n, Failures: f`.

## MySQL
```bash
mysql -u root -p                                   # entrar
mysql -u usuario -p logins < script.sql            # ejecutar script
sudo systemctl start mysql                         # arrancar servidor (Linux)
```
```sql
CREATE DATABASE logins;  USE logins;
CREATE TABLE users (user_name VARCHAR(50) PRIMARY KEY, user_password VARCHAR(100) NOT NULL);
INSERT INTO users VALUES ('dano', '1234');
CREATE USER 'cesar'@'localhost' IDENTIFIED BY 'TuClave1234!';
GRANT ALL PRIVILEGES ON logins.* TO 'cesar'@'localhost';  FLUSH PRIVILEGES;
```
URL JDBC: `jdbc:mysql://localhost:3306/logins`

## Shell útil (UT02-4)
```bash
mkdir launcher && cp HelloApp_Launcher.java launcher/ && cd launcher
cd ..            ls            ls META-INF helloapp lib
cat META-INF/MANIFEST.MF       rm hello.jar          nano Archivo.java
```

## Git (distribución)
```bash
git init
git add .
git commit -m "mensaje"
git branch -M master
git remote add origin https://github.com/USUARIO/DAD_Mi_Nombre.git
git push -u origin master
git status    git log --oneline    git pull
```
