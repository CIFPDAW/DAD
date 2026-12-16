# UT03 - Generación de informes (R + MySQL + JavaFX)

Francisco Daniel Darias González

## Requisitos

- MySQL, R con el paquete `RMySQL`, y JDK 21 o superior con JavaFX SDK para la UT03-1.

## UT03-1: alarmas (`UT03_1_Alarmas`)

1. Crear la base de datos con `sql/alarmas.sql` (antes hay que copiar `alarmas.csv` a la carpeta que se indica en el script).
2. Poner el usuario y la contraseña de MySQL en el `dbConnect` de `r/graficos.R`.
3. En `nbproject/project.properties`, poner en `javafx.lib` la carpeta `lib` del SDK de JavaFX.
4. Abrir el proyecto en NetBeans y ejecutarlo.

La app ejecuta `r/graficos.R` con la clase `My_Plotter` y muestra los cuatro gráficos, que se guardan en `graficos/`. El script también se puede lanzar solo, desde la carpeta del proyecto:

```bash
Rscript r/graficos.R
```

## UT03-2: informe de RR.HH. (`UT03_2_Empleados`)

Usa la base de datos de ejemplo `employees` (https://github.com/datacharmer/test_db). Antes hay que copiar `db_config.ejemplo.txt` como `db_config.txt` y poner los datos de MySQL.

```bash
Rscript informe.R
```

Genera `departamentos.png` (a), `antiguedad.png` (b) y `resumen.txt` con todas las cifras y el total (c). Para otro mes: `Rscript informe.R 2002-07-01`.

Criterios:

- En activo: empleados con un departamento asignado en la fecha del informe.
- Antigüedad: desde la fecha de contratación (`hire_date`). Con 5 o 10 años justos se cuentan en el tramo "5 - 10 años".
