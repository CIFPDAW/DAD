# CHULETA UT02 – Componentes (prueba objetiva 30/11)

Temario del aviso: **creación, empaquetado, documentación, pruebas unitarias y distribución de componentes**.

## 1. Creación de componentes
- **Componente** = pieza de software **reutilizable**, ya programada, lista para incorporar a otro proyecto. Los widgets/controles JavaFX ya son componentes.
- Se crean a partir de controles JavaFX por **herencia** (`extends Button`, `extends VBox`…).
- Patrón del aula (SceneBuilder: borrar AnchorPane, poner el control base, Controller → marcar **use fx:root construct**, dar fx:id):
```java
public class Aceptar extends Button {
    public Aceptar() {
        FXMLLoader ldr = new FXMLLoader(getClass().getResource("Aceptar.fxml"));
        ldr.setRoot(this);        // el propio objeto es la raíz <fx:root>
        ldr.setController(this);  // y su controlador
        try { ldr.load(); } catch (IOException e) { throw new RuntimeException(e); }
    }
}
```
- NetBeans: Compile + **Build** → jar en carpeta **dist/**.
- Integrar: NetBeans → Libraries → **Add JAR/Folder**. SceneBuilder → engranaje de Library → **JAR/FXML Manager** → Add Library/FXML from File System.
- CSS: `-fx-background-color`, `-fx-background-radius` (bordes redondeados), `-fx-text-fill`, `-fx-font-size`; variables (looked-up colors) en `.root { -mi-color: #3366ff; }` y uso `-fx-background-color: -mi-color;`. Se enlaza con `stylesheets="@estilo.css"` o `scene.getStylesheets().add(...)`.
- **Login como componente** (UT02-3): quitar `extends Application`, quitar `main` y `start` → método público (`login()`), Stage propio estático, y **propiedad pública** `BooleanProperty isValidated` que el launcher escucha con `addListener`.

## 2. Empaquetado (.jar)
| Comando | Qué hace |
|---|---|
| `jar cf app.jar -C clases .` | **c**rear, **f** = nombre de archivo |
| `jar cfm app.jar manifest.txt -C clases .` | crear con **m**anifiesto propio |
| `jar cfe app.jar paquete.Main -C clases .` | crear indicando punto de **e**ntrada |
| `jar tf app.jar` | lis**t**ar contenido |
| `jar xf app.jar` | e**x**traer (el jar NO se borra) |
| `jar uf app.jar X.class` | a**u**ctualizar (añadir) |
| `v` | verbose |

**MANIFEST.MF** (en `META-INF/`):
```
Manifest-Version: 1.0
Main-Class: paquete.ClasePrincipal
Class-Path: lib/mysql-connector-j-9.4.0.jar otro.jar
```
- `Class-Path`: rutas **relativas a la ubicación del jar**, separadas por **espacios**. Archivo debe acabar en **salto de línea**. Líneas >72 bytes se parten con espacio inicial.
- Jar ejecutable = `Main-Class` + clase con `main` → `java -jar app.jar`.

**Compilar/ejecutar JavaFX**
```bash
javac --module-path $FX --add-modules javafx.controls,javafx.fxml -cp lib/x.jar -d clases paquete/*.java
java  --module-path $FX --add-modules javafx.controls,javafx.fxml -cp clases:lib/x.jar paquete.Main
java  --module-path $FX --add-modules javafx.controls,javafx.fxml -jar app.jar
java  ... -cp a.jar:b.jar Launcher.java      # modo fichero fuente: compila en memoria
```
- JavaFX no viene en el JDK desde Java 11 → `--module-path` (carpeta **lib** del SDK) + `--add-modules`.
- `-cp` / `-classpath`: dónde buscar clases **no estándar** (tus jar, conector MySQL). Separador `:` Linux/Mac, `;` Windows. Sin `-cp` el classpath es solo `.`; Java **no** mira dentro de los .jar de la carpeta. Entradas inexistentes se ignoran sin avisar. Rutas relativas al **directorio actual**.
- Paquete descomprimido → en el cp va la carpeta que **contiene** la carpeta del paquete (`.`), no la del paquete.
- `-d` en javac = carpeta de salida (crea subcarpetas por paquete).

## 3. Documentación
- Comentarios: `//` (línea), `/* */` (bloque), `/** */` (**Javadoc**, antes de clase/atributo/método).
- Etiquetas: `@author`, `@version`, `@since`, `@param nombre desc`, `@return`, `@throws`/`@exception`, `@see`, `@deprecated`, `{@link Clase#metodo}`.
- `javadoc -d doc paquete/*.java` → HTML (index.html). `javadoc --version`. Viene con el **JDK**.
- Criterio: no comentar lo evidente; el primer nivel de documentación es **código limpio**; comentar lo no intuitivo. Ayuda a mantenimiento **correctivo** y **evolutivo**. Documentar es requisito para considerar un componente terminado y para distribuirlo.
- Otras formas: README, diagramas, esquemas.

## 4. Pruebas unitarias (JUnit 4)
- Prueban **métodos y propiedades** de una clase de forma aislada; las hace el **propio desarrollador**; automatizarlas **reduce coste sin bajar calidad**.
- Anotaciones: `@Test`, `@Before`/`@After` (cada test), `@BeforeClass`/`@AfterClass` (una vez, **static**), `@Ignore`, `@Test(expected=X.class)`, `@Test(timeout=ms)`.
- **Aserciones** (`org.junit.Assert`): `assertEquals(esperado, real)`, `assertEquals(msg, esp, real)`, `assertEquals(d1, d2, delta)` (double), `assertTrue/False`, `assertNull/NotNull`, `assertSame/NotSame`, `assertArrayEquals`, `fail()`. Si falla → **failure**.
- **Asunciones** (`org.junit.Assume`): `assumeTrue`, `assumeNotNull`, `assumeThat`. Si no se cumple → test **ignorado/omitido**, no fallido. Útil si falta entorno (BD, SO…).
- Ejecutar: `java -cp .:junit-4.10.jar org.junit.runner.JUnitCore ClaseTest`. JUnit ≥4.11 necesita además **hamcrest-core**.
- JUnit 5: `org.junit.jupiter.api`, `@BeforeEach/@AfterEach/@BeforeAll/@AfterAll/@Disabled`, `assertThrows`, `junit-platform-console-standalone.jar`.
- Test de JavaFX: inicializar toolkit con `new JFXPanel()` o `Platform.startup()` y `Platform.runLater(...)`.

## 5. Distribución (repo GitHub UT02-5)
Debe incluir: **.jar (clases + fuentes)**, descripción (**qué, para qué, a quién**), **dependencias** (entorno de compilación, JDK/JavaFX, conector, paquetes estándar), **instrucciones de uso** + **ejemplo de integración** (launcher), **Javadoc**, **código fuente de tests** (no clases) y librerías de test. Redacción breve, neutra. Funcional fuera del aula **sin tocar código** → parámetros de BD en archivo/ventana de config.
Penalizaciones: no funcional −6, sin ejemplo −2, instrucciones confusas −1.

## Extra MySQL/JDBC
```java
Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bd", "user", "pass");
PreparedStatement ps = c.prepareStatement("SELECT * FROM users WHERE user_name=? AND user_password=?");
ps.setString(1, u); ps.setString(2, p);
ResultSet rs = ps.executeQuery(); boolean ok = rs.next();   // executeUpdate() para INSERT/UPDATE/DELETE
```
`PreparedStatement` evita **inyección SQL**. Puerto MySQL por defecto **3306**.
