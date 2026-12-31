# Patrones de diseño

## Estrategia

`EstrategiaPeriodo` permite que `Alerta` compruebe si dos fechas pertenecen al mismo periodo sin conocer las reglas semanales o mensuales. `PeriodoSemanal` compara las fechas por la semana, `PeriodoMensual` compara mes y año. Así se puede añadir otra estrategia de periodo sin introducir condicionales por tipo de alerta.

La alerta conserva la fecha de su último aviso y consulta la estrategia antes de emitir otro en el mismo periodo. Al integrar `ControladorAlertas`, debe comprobar usando la fecha actual y pasar a las alertas solo gastos personales.

## Composite

`Filtro` define la operación `cumple(Gasto)`. `FiltroMeses`, `FiltroFechas` y `FiltroCategorias` son filtros simples, mientras que `FiltroCombinado` contiene una lista de filtros y acepta el gasto solo si todos cumplen. De esta forma, quien usa el filtro puede usar un filtro simple y uno combinado de la misma forma.

Ejemplo: combinar `FiltroCategorias(Transporte)` con `FiltroMeses(julio, agosto)` selecciona los gastos de Transporte realizados en julio o agosto. El patrón está implementado, su integración con las consultas de la aplicación ya la haré.

## Adaptador

## Método Factoría

## Singleton

## Repositorio
