# Diagrama de interacción

## Comprobación de una alerta (día 30)

El diagrama muestra el flujo acordado para integrar las alertas. demomento he implementado `Alerta`, `EstrategiaPeriodo` y `Notificacion`, las vistas, controladores y repositorios indicados como pendientes aún no los he hecho. La comprobación debe usar la fecha actual y el controlador debe enviar únicamente gastos personales.

```mermaid
sequenceDiagram
    actor Usuario
    participant Vista as Vista (pendiente)
    participant CG as ControladorGastos (pendiente)
    participant GR as GastoRepository (pendiente)
    participant CA as ControladorAlertas (pendiente)
    participant A as Alerta
    participant EP as EstrategiaPeriodo
    participant NR as NotificacionRepository (pendiente)

    Usuario->>Vista: registra un gasto
    Vista->>CG: registrarGasto(datos)
    CG->>GR: añadirGasto(gasto)
    CG->>GR: obtener gastos personales
    GR-->>CG: lista de gastos personales
    CG->>CA: comprobarAlertas(gastos, fecha actual)
    CA->>A: comprobar(gastos, fecha actual)
    A->>A: calcularTotal(gastos, fecha actual)
    loop cada gasto
        A->>EP: mismoPeriodo(fecha gasto, fecha actual)
        EP-->>A: sí o no
    end
    alt total superior al límite y sin aviso en el periodo
        A-->>CA: Optional con Notificacion
        CA->>NR: guardar notificación
    else no se supera o ya se avisó en el periodo
        A-->>CA: Optional vacío
    end
```

## Aplicación de filtros (día 31)

La llamada a `cumple` se aplica a cada gasto de la lista. Un filtro combinado acepta el gasto solo cuando todos sus filtros internos lo aceptan, es decir se cumple.

```mermaid
sequenceDiagram
    participant Llamador as Consulta (integración pendiente)
    participant FC as FiltroCombinado
    participant FCat as FiltroCategorias
    participant FM as FiltroMeses
    participant G as Gasto

    Llamador->>FC: cumple(gasto)
    FC->>FCat: cumple(gasto)
    FCat->>G: getCategoria()
    G-->>FCat: categoría
    FCat-->>FC: resultado
    FC->>FM: cumple(gasto)
    FM->>G: getFecha()
    G-->>FM: fecha
    FM-->>FC: resultado
    FC-->>Llamador: verdadero solo si ambos filtros cumplen
```
