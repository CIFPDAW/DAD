# Test UT02 – 30 preguntas (soluciones al final)

**1.** En el contexto de la UT02, un componente es:
a) Una clase con método main · b) Una pieza de software reutilizable, ya programada, lista para incorporar a otro proyecto · c) Un archivo .fxml · d) Una base de datos

**2.** En el aula, los componentes propios se crean a partir de los controles JavaFX mediante:
a) Interfaces · b) Herencia · c) Reflexión · d) Copiar el código fuente de JavaFX

**3.** En SceneBuilder, para que el .fxml del componente use el propio objeto como raíz hay que marcar:
a) use fx:root construct · b) use controller · c) static root · d) preview

**4.** En el constructor del componente, `ldr.setRoot(this); ldr.setController(this);` sirve para:
a) Lanzar la aplicación · b) Que el objeto sea a la vez la raíz y el controlador del FXML · c) Cargar el CSS · d) Crear un Stage

**5.** Tras hacer Build en NetBeans, el .jar del proyecto se genera en la carpeta:
a) build · b) src · c) dist · d) nbproject

**6.** Para usar un componente .jar en SceneBuilder se utiliza:
a) File → Import FXML · b) JAR/FXML Manager (engranaje del panel Library) · c) Preview → Show · d) No se puede

**7.** La propiedad CSS que redondea las esquinas del fondo de un botón es:
a) -fx-border-style · b) -fx-background-radius · c) -fx-radius · d) border-radius

**8.** Para convertir la app de login en componente integrable se debe, entre otras cosas:
a) Añadir otro main · b) Quitar `extends Application` y el main, y exponer un método/propiedad pública · c) Convertirla en interfaz · d) Borrar el FXML

**9.** Para que otra clase sepa si el usuario se ha validado, lo más adecuado es:
a) Leer la consola · b) Una propiedad pública observable (p. ej. BooleanProperty) a la que añadir un listener · c) Un atributo private · d) Cerrar la ventana

**10.** El comando `jar tf login.jar`:
a) Extrae el jar · b) Lista su contenido · c) Crea el jar · d) Lo ejecuta

**11.** El comando `jar xf hello.jar`:
a) Borra hello.jar tras extraerlo · b) Extrae su contenido en el directorio actual y mantiene el jar · c) Lista el contenido · d) Comprime la carpeta

**12.** En `jar cfm app.jar manifest.txt -C clases .`, la opción `m` indica:
a) Modo módulo · b) Usar el manifiesto indicado · c) Mostrar mensajes · d) Mover archivos

**13.** El atributo del manifiesto que indica la clase a ejecutar con `java -jar` es:
a) Class-Path · b) Main-Class · c) Start-Class · d) Created-By

**14.** Las rutas del atributo Class-Path del manifiesto son relativas a:
a) El directorio actual · b) La ubicación del propio jar · c) La carpeta del JDK · d) La carpeta home

**15.** ¿Dónde se guarda el manifiesto dentro de un jar?
a) /lib/MANIFEST.MF · b) /META-INF/MANIFEST.MF · c) /src/MANIFEST.MF · d) En la raíz como manifest.txt

**16.** Al ejecutar una app JavaFX con Java 11 o superior hay que añadir `--module-path` y `--add-modules` porque:
a) JavaFX ya no viene incluido en el JDK · b) Es obligatorio en cualquier programa Java · c) Sustituye a -cp · d) Activa MySQL

**17.** Si ejecutas el launcher sin `-cp` y aparece "package loginapp does not exist", es porque:
a) Falta JavaFX · b) Sin -cp el classpath es solo el directorio actual y Java no busca dentro de los .jar · c) El jar está corrupto · d) Falta el manifiesto

**18.** Te mueves a una subcarpeta y el mismo comando con `-cp ./login.jar` deja de funcionar. Solución:
a) Usar `-cp ../login.jar` (o ruta absoluta) · b) Quitar --module-path · c) Renombrar el jar · d) Usar javadoc

**19.** El separador de entradas del classpath en Linux/macOS y en Windows es, respectivamente:
a) ; y : · b) : y ; · c) , y ; · d) espacio en ambos

**20.** La opción `-d clases` de javac:
a) Activa depuración · b) Indica la carpeta de salida de los .class · c) Genera documentación · d) Borra la carpeta

**21.** Los comentarios que procesa la herramienta Javadoc empiezan por:
a) // · b) /* · c) /** · d) #

**22.** La etiqueta Javadoc para documentar un parámetro de un método es:
a) @return · b) @param · c) @arg · d) @see

**23.** ¿Cuál es correcto sobre documentar componentes?
a) Hay que comentar todas las líneas · b) No hay que comentar lo evidente; el primer nivel de documentación es un código limpio · c) Solo se documenta con README · d) Javadoc solo documenta clases

**24.** Para generar la documentación HTML en la carpeta doc se usa:
a) `javac -doc` · b) `javadoc -d doc paquete/*.java` · c) `jar -doc` · d) `java -javadoc`

**25.** Las pruebas unitarias:
a) Las hace el cliente final · b) Comprueban métodos y propiedades de una clase y normalmente las hace el propio desarrollador · c) Prueban todo el sistema integrado · d) Solo se hacen a mano

**26.** En JUnit 4, la anotación que se ejecuta antes de CADA método de test es:
a) @BeforeClass · b) @Before · c) @Test · d) @Setup

**27.** `assertEquals(5, c.sumar(2, 3))`:
a) Pasa si sumar devuelve 5 · b) Pasa siempre · c) Compara referencias · d) Omite el test

**28.** Si una asunción (`assumeTrue(cond)`) no se cumple, el test:
a) Falla · b) Lanza error de compilación · c) Se omite/ignora, no cuenta como fallo · d) Se repite

**29.** Para indicar que un test debe lanzar una excepción en JUnit 4 se usa:
a) @Test(expected = ArithmeticException.class) · b) @Ignore · c) assertNull · d) @After

**30.** El comando para ejecutar los tests de `CalculadoraTest` con JUnit 4 desde consola es:
a) `java CalculadoraTest` · b) `java -cp .:junit-4.10.jar org.junit.runner.JUnitCore CalculadoraTest` · c) `javac -test CalculadoraTest` · d) `jar tf CalculadoraTest`

---

## Soluciones
1b · 2b · 3a · 4b · 5c · 6b · 7b · 8b · 9b · 10b · 11b · 12b · 13b · 14b · 15b · 16a · 17b · 18a · 19b · 20b · 21c · 22b · 23b · 24b · 25b · 26b · 27a · 28c · 29a · 30b

**Extras que pueden caer:** `@BeforeClass/@AfterClass` deben ser `static`; JUnit ≥4.11 necesita `hamcrest-core` (4.10 no); en distribución el repo lleva jar (clases+fuentes), descripción (qué/para qué/a quién), dependencias, uso + ejemplo, Javadoc y **fuentes** de tests (no .class); `PreparedStatement` evita inyección SQL.
