// Ejemplo tipo examen. Clase a probar (Calculadora.java):
//   public class Calculadora {
//       public int sumar(int a, int b) { return a + b; }
//       public int dividir(int a, int b) { return a / b; }   // lanza ArithmeticException si b == 0
//   }
//
// Compilar:  javac -cp .:junit-4.13.2.jar Calculadora.java CalculadoraTest.java
// Ejecutar:  java  -cp .:junit-4.13.2.jar:hamcrest-core-1.3.jar org.junit.runner.JUnitCore CalculadoraTest
// (con junit-4.10.jar NO hace falta hamcrest, va dentro)

import org.junit.*;
import static org.junit.Assert.*;
import static org.junit.Assume.*;

public class CalculadoraTest {

    private Calculadora c;

    @BeforeClass public static void antesDeTodo() { }   // 1 vez, static
    @Before      public void setUp() { c = new Calculadora(); }  // antes de CADA test
    @After       public void tearDown() { c = null; }            // después de CADA test

    @Test
    public void sumar() {
        assertEquals(5, c.sumar(2, 3));                 // (esperado, real)
        assertEquals("mensaje si falla", 0, c.sumar(-1, 1));
    }

    @Test(expected = ArithmeticException.class)          // pasa si lanza la excepción
    public void dividirEntreCero() {
        c.dividir(1, 0);
    }

    @Test
    public void asuncion() {
        assumeTrue(System.getenv("BD") != null);        // si es falso -> test OMITIDO, no fallido
        assertTrue(true);
    }

    @Ignore("pendiente") @Test
    public void ignorado() { }

    @Test(timeout = 1000)                               // falla si tarda más de 1 s
    public void rapido() { assertNotNull(c); }
}
