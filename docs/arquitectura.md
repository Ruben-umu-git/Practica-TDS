# Arquitectura y decisiones de diseño

## Arquitectura de la aplicación

## Decisiones de diseño

### Categoría y Persona se comparan por su nombre

No se distinguen mayúsculas, para que "Ocio" y "ocio" no sean dos categorías distintas. El id no se compara porque un objeto nuevo no lo tiene hasta que se guarda.

### Un gasto no puede tener datos no válidos

"Gasto" comprueba en su constructor y en sus setters que la cantidad sea mayor que 0 y que tenga concepto, fecha y categoría. Así la comprobación está en un solo sitio y sirve igual para la ventana, la línea de comandos y el importador.

### La base de datos se abre desde una sola clase

"BoseDatosSQLite" crea las tablas y abre las conexiones, y los repositorios la reciben en su construcotr. En las pruebas se le pasa un fichero temporal, para no tocar los datos del usuario.

