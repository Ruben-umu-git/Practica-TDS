# Historias de usuario

## Gastos y categorías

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
