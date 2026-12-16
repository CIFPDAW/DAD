# UT03-1. Genera los gráficos de la tabla alarmas en formato .png
# Uso (desde la carpeta del proyecto): Rscript r/graficos.R

library(RMySQL)

# Datos de conexión: se leen de db_config.txt (clave=valor)
lineas <- grep('^[a-z]+=', readLines('db_config.txt'), value = TRUE)
config <- as.list(sub('^[a-z]+=', '', lineas))
names(config) <- sub('=.*', '', lineas)

con <- dbConnect(RMySQL::MySQL(), user = config$usuario, password = config$contrasena,
                 host = config$host, port = as.integer(config$puerto), dbname = config$bd)
invisible(dbExecute(con, 'SET NAMES utf8mb4')) # para los acentos
res <- dbSendQuery(con, 'SELECT * FROM alarmas')
alarmas <- fetch(res, n = -1) # n = -1 trae todas las filas (por defecto son 500)
invisible(dbClearResult(res))
invisible(dbDisconnect(con))

dir.create('graficos', showWarnings = FALSE)
colores <- c('#252525', '#00807A')

# GRÁFICO 1: clientes por región, de menor a mayor
freqs <- sort(table(alarmas$REGION))
png('graficos/regiones.png', width = 500, height = 500, bg = 'transparent')
par(mar = c(1, 9, 3, 1)) # margen izquierdo ancho para que quepan los nombres
bp <- barplot(height = as.vector(freqs), names.arg = names(freqs), horiz = TRUE,
              offset = max(freqs) * 0.5 - 0.5 * as.vector(freqs), col = '#A3F2B9',
              las = 1, border = NA, space = 0.1, axes = FALSE, main = 'Clientes por región')
text(x = 0.5 * max(freqs), y = bp, col = '#252525', labels = as.vector(freqs))
invisible(dev.off())

# Gráfico de tarta con el porcentaje de cada valor
tarta <- function(archivo, datos, titulo) {
  tabla <- table(datos)
  etiquetas <- paste0(names(tabla), ' (', round(100 * prop.table(tabla), 1), ' %)')
  png(archivo, width = 500, height = 500, bg = 'transparent')
  pie(tabla, labels = etiquetas, col = colores, border = NA, main = titulo)
  invisible(dev.off())
}

# GRÁFICOS 2, 3 y 4
tarta('graficos/genero.png',
      factor(alarmas$GENERO, c('M', 'F'), c('Masculino', 'Femenino')), 'Género')
tarta('graficos/propietario.png',
      factor(alarmas$PROPIETARIO, c('TRUE', 'FALSE'), c('Sí', 'No')), 'Propietario')
tarta('graficos/estado_civil.png',
      factor(alarmas$ESTADO_CIVIL, c('C', 'S'), c('Casado/a', 'Soltero/a')), 'Estado civil')

cat('Gráficos generados con', nrow(alarmas), 'clientes\n')
