# Arquitectura y decisiones de diseño

## Arquitectura de la aplicación

La aplicación sigue el patrón MVC y separa el código en cuatro partes. Cada una tiene un solo trabajo:

- **Vistas:** son las ventanas y la lçinea de comandos. Recogen lo que escribe el usuario y muestran los resultadosm, pero no cambian los datos directamente.
- **Modelo:** son las clases que representan el problema, como "Gasto", "Categoria" o "CuentaCompartida". Comprueban sus datos y hacen sus propios cálculos.
- **Repositorios:** guardan y recuperan los datos. Son los únicos que contienen SQL.

Por ejemplo, al registrar un gasto, la vista llama a "ControladorGastos", que crea el "Gasto""y se lo pasa a "GastoRepository" para que lo guarde.

### Paquetes

| Paquete | Qué contiene |
|---|---|
| `tds.practica_final` | `App` y `Configuracion` |
| `tds.practica_final.controladores` | Los controladores |
| `tds.practica_final.modelo` | Las clases del dominio |
| `tds.practica_final.adapters.repository` | Los repositorios y `BaseDatosSQLite` |
| `tds.practica_final.adapters.importador` | El importador de ficheros |

## Decisiones de diseño

### Configuracion crea los repositorios y los controladores

Así todas las vistas usan los mismos controladores. `Configuracion` es abstracta, y `ConfiguracionSQLiteImpl` es la única que sabe que se usa SQLite. Para guardar los datos de otra forma bastaría con crear otra subclase y otros repositorios.

### Los controladores solo conocen las interfaces de los repositorios

`ControladorGastos` recibe un `GastoRepository` y un `CategoriaRepository` en su constructor. No sabe si detrás hay una base de datos, así que se puede cambiar sin tocar el controlador.

### Categoría y Persona se comparan por su nombre

No se distinguen mayúsculas, para que "Ocio" y "ocio" no sean dos categorías distintas. El id no se compara porque un objeto nuevo no lo tiene hasta que se guarda.

### Un gasto no puede tener datos no válidos

"Gasto" comprueba en su constructor y en sus setters que la cantidad sea mayor que 0 y que tenga concepto, fecha y categoría. Así la comprobación está en un solo sitio y sirve igual para la ventana, la línea de comandos y el importador.

### La base de datos se abre desde una sola clase

"BaseDatosSQLite" crea las tablas y abre las conexiones, y los repositorios la reciben en su constructor. En las pruebas se le pasa un fichero temporal, para no tocar los datos del usuario.

