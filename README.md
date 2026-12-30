# Gestión de Gastos

Proyecto de prácticas de Tecnologías de Desarrollo de Software (TDS).
Grado en Ingeniería Informática, Universidad de Murcia, curso 2026/2027.

## Integrantes del grupo

| Nombre | Correo | Subgrupo |
|---|---|---|
| Rubén Muñoz Caravaca | r.munozcaravaca@um.es | 3.2 |
| Carlos Pérez Meroño | carlos.p.m@um.es | 3.1 |
| Mario Miguel Jiménez Pujol | mm.jimenezpujol@um.es | 3.3 |

## Qué hace el proyecto

Es una aplicación de escritorio para llevar el control de los gastos personales. Permite:

- Registrar, editar y borrar gastos, organizados en categorías. También se puede hacer desde la línea de comandos.
- Ver los gastos en una tabla y en gráficas, y filtrarlos por meses, fechas y categorías.
- Crear alertas que avisan cuando se supera un límite de gasto a la semana o al mes.
- Compartir gastos con otras personas y saber cuánto debe cada una.
- Importar gastos desde un fichero, por ejemplo el de un banco.

Los datos se guardan en una base de datos SQLite.

## Cómo ejecutar el proyecto

Hace falta tener instalado Java 17 o superior y Maven.

Desde la carpeta del proyecto:

```
mvn javafx:run
```

Desde Eclipse:

1. Importar el proyecto con **File > Import > Maven > Existing Maven Projects**.
2. Hacer clic derecho en el proyecto y elegir **Run As > Maven build...**
3. Escribir `javafx:run` en **Goals** y pulsar **Run**.

## Documentación

- [Diagrama de clases del dominio](docs/diagrama-de-clases.md)
- [Historias de usuario](docs/historias-de-usuario.md)
- [Diagrama de interacción](docs/diagrama-de-interaccion.md)
- [Arquitectura y decisiones de diseño](docs/arquitectura.md)
- [Patrones de diseño](docs/patrones.md)
- [Manual de usuario](docs/manual-de-usuario.md)
