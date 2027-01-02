# Historias de usuario

## Gastos y categorías

### Gastos

**Como usuario, quiero registrar un gasto con su cantidad, fecha y categoría para saber en qué me gasto el dinero.**

- El gasto sigue ahí al cerrar y volver a abrir la aplicación.
- No se puede registrar si la cantidad no es mayor que 0 o si falta la fecha o la categoría

**Como usuario, quiero borrar un gasto para quitar los que ya no me sierven.**

- El gasto deja de aparecer y no vuelve al abrir otra vez la aplicación.

**Como usuario, quiero ver la lista de mis gastos para consultarlos cuando quiera.**

- Aparecen primero los más recientes.
- Solo salen los gastos personales, no los de las cuentas compartidas.

### Categorías

**Como usuario, quiero tener unas categorías ya creadas para poder clasificar mis gastos desde el primer día.**

- La primera vez que se abre la aplicación aparecen Alimentación, Transporte, Entretenimiento, Vivienda, Salud y Otros.
- Al volver a abrirla no se duplican.

**Como usuario, quiero crear mis propias categorías para organizar los gastos a mi manera.**

- La categoría nueva sigue ahí al cerrar y volver a abrir la aplicación.
- No se puede crear una categoría sin nombre.
- No se puede crear una que ya existe, aunque cambien las mayúsculas: "Ocio" y "ocio" son lo mismo.

## Cuentas compartidas e importación

## Alertas, filtros y gráficas

### Alertas (día 30)

- Como usuario, quiero configurar un límite semanal o mensual, global o para una categoría, para controlar cuánto gasto.
- Como usuario, quiero recibir una notificación cuando el total de los gastos del periodo supere el límite, sin recibir más de un aviso en ese mismo periodo.
- Como usuario, quiero consultar una notificación y marcarla como leída sin perderla del historial.

Criterios: el total incluye los gastos que coinciden con la estrategia de periodo y, si se indicó una, con la categoría. El controlador va a proporcionar solo gastos personales y comprobar la alerta usando la fecha actual, no la fecha de esos gastos

### Filtros (día 31)

- Como usuario, quiero filtrar gastos por uno o varios meses para consultar solo periodos que me interesan.
- Como usuario, quiero filtrar gastos en un intervalo de fechas(fechas inicial y final).
- Como usuario, quiero filtrar gastos por categorías.
- Como usuario, quiero combinar filtros y ver únicamente los gastos que cumplen todos ellos.


he implementado los filtros, su conexión con la consulta y la interfaz queda por hacer.
