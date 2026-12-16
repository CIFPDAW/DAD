# UT03-2. Informe mensual para RR.HH. de MyCompany Ltd.
# Uso: Rscript informe.R [fecha]      (por defecto, 2002-08-01)
# Base de datos: employees (https://github.com/datacharmer/test_db)

library(RMySQL)

args <- commandArgs(trailingOnly = TRUE)
fecha <- as.Date(if (length(args) > 0) args[1] else '2002-08-01')

# Datos de conexión: se leen de db_config.txt (clave=valor)
lineas <- grep('^[a-z]+=', readLines('db_config.txt'), value = TRUE)
config <- as.list(sub('^[a-z]+=', '', lineas))
names(config) <- sub('=.*', '', lineas)

# Empleados en activo: los que tienen un departamento asignado en esa fecha
# (to_date = 9999-01-01 significa que siguen en él)
sql <- paste0("SELECT e.emp_no, e.hire_date, d.dept_name
               FROM employees e
               JOIN dept_emp de ON de.emp_no = e.emp_no
               JOIN departments d ON d.dept_no = de.dept_no
               WHERE de.from_date <= '", fecha, "' AND de.to_date > '", fecha, "'")

con <- dbConnect(RMySQL::MySQL(), user = config$usuario, password = config$contrasena,
                 host = config$host, port = as.integer(config$puerto), dbname = config$bd)
res <- dbSendQuery(con, sql)
activos <- fetch(res, n = -1) # n = -1 trae todas las filas (por defecto son 500)
invisible(dbClearResult(res))
invisible(dbDisconnect(con))

if (nrow(activos) == 0) stop('No hay empleados en activo en esa fecha')

fecha_texto <- format(fecha, '%d/%m/%Y')
miles <- function(x) format(x, big.mark = '.', decimal.mark = ',', trim = TRUE)

# a) EMPLEADOS EN ACTIVO POR DEPARTAMENTO
departamentos <- sort(table(activos$dept_name))
png('departamentos.png', width = 800, height = 500)
par(mar = c(2, 11, 4, 4))
bp <- barplot(departamentos, horiz = TRUE, las = 1, col = '#00807A', border = NA, axes = FALSE,
              xlim = c(0, max(departamentos) * 1.1),
              main = paste('Empleados en activo por departamento a', fecha_texto))
text(x = as.vector(departamentos), y = bp, labels = miles(as.vector(departamentos)), pos = 4)
invisible(dev.off())

# b) EMPLEADOS EN ACTIVO POR ANTIGÜEDAD
alta <- as.Date(activos$hire_date)
hace5 <- seq(fecha, by = '-5 years', length.out = 2)[2]
hace10 <- seq(fecha, by = '-10 years', length.out = 2)[2]
tramos <- c('< 5 años', '5 - 10 años', '> 10 años')
antiguedad <- table(factor(ifelse(alta > hace5, tramos[1],
                           ifelse(alta >= hace10, tramos[2], tramos[3])), levels = tramos))
png('antiguedad.png', width = 800, height = 500)
par(mar = c(3, 2, 4, 2))
bp <- barplot(antiguedad, col = '#00807A', border = NA, axes = FALSE,
              ylim = c(0, max(antiguedad) * 1.1),
              main = paste('Empleados en activo por antigüedad a', fecha_texto))
porcentajes <- format(round(100 * as.vector(prop.table(antiguedad)), 1), decimal.mark = ',', trim = TRUE)
text(x = bp, y = as.vector(antiguedad), pos = 3,
     labels = paste0(miles(as.vector(antiguedad)), ' (', porcentajes, ' %)'))
invisible(dev.off())

# c) TOTAL DE EMPLEADOS EN ACTIVO (sin repetir empleados)
total <- length(unique(activos$emp_no))

resumen <- c(paste('Informe de RR.HH. a', fecha_texto), '',
             'a) Empleados en activo por departamento',
             paste0('   ', names(rev(departamentos)), ': ', miles(rev(as.vector(departamentos)))), '',
             'b) Empleados en activo por antigüedad',
             paste0('   ', names(antiguedad), ': ', miles(as.vector(antiguedad))), '',
             paste('c) Total de empleados en activo:', miles(total)))
writeLines(resumen, 'resumen.txt')
writeLines(resumen)
