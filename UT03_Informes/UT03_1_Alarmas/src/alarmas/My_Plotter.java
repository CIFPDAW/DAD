package alarmas;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/**
 * Ejecuta el script de R que genera los gráficos (necesita R instalado).
 *
 * @author Francisco Daniel Darias González
 * @version 1.0
 */
public class My_Plotter {

    /** Ubicaciones habituales de Rscript en Linux y macOS. */
    private static final String[] RUTAS_RSCRIPT = {
        "/usr/bin/Rscript", "/usr/local/bin/Rscript", "/opt/homebrew/bin/Rscript"
    };

    private final String script;
    private String salida = "";

    /**
     * Crea el objeto.
     *
     * @param script ruta del script de R, relativa a la carpeta del proyecto
     */
    public My_Plotter(String script) {
        this.script = script;
    }

    /**
     * Ejecuta el script y espera a que termine.
     *
     * @return {@code true} si el script ha terminado sin errores
     * @throws IOException          si no se puede ejecutar Rscript
     * @throws InterruptedException si se interrumpe la espera
     */
    public boolean plot() throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder(buscarRscript(), script);
        pb.redirectErrorStream(true); // junta los errores con la salida normal

        // Si se abre desde el IDE puede faltar el idioma y R falla con los acentos
        boolean mac = System.getProperty("os.name").startsWith("Mac");
        pb.environment().put("LC_ALL", mac ? "es_ES.UTF-8" : "C.UTF-8");

        Process p = pb.start();
        StringBuilder texto = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8))) {
            String s;
            while ((s = br.readLine()) != null) {
                texto.append(s).append('\n');
            }
        }
        salida = texto.toString();
        return p.waitFor() == 0;
    }

    /**
     * Devuelve lo que ha escrito el script por consola.
     *
     * @return salida de la última ejecución, incluidos los errores
     */
    public String getSalida() {
        return salida;
    }

    private static String buscarRscript() {
        for (String ruta : RUTAS_RSCRIPT) {
            if (new File(ruta).canExecute()) {
                return ruta;
            }
        }
        return "Rscript"; // se busca en el PATH (por ejemplo, en Windows)
    }
}
