# Design

## Context

Actualmente `esAptoEntregaInmediata()` es un método que calcula dinámicamente la aptitud de entrega basándose en estado, kilometraje y año. El repositorio solo tiene operaciones CRUD básicas (guardar, buscar, listar, eliminar) sin métodos de actualización. El menú de consola tiene 13 opciones sin capacidad de edición.

Ver proposal.md - Why para la motivación del cambio.

## Goals / Non-Goals

**Goals:**
- Convertir `esAptoEntregaInmediata()` de cálculo dinámico a campo persistente editable
- Agregar operaciones de actualización (UPDATE) en el repositorio para precio y entrega inmediata
- Agregar dos opciones de menú para editar estos campos de forma independiente
- Mantener validaciones de precio (> 0, 2 decimales) en la capa de servicio
- Calcular valor inicial de entrega inmediata al crear vehículos usando la lógica existente

**Non-Goals:**
- Edición de otros campos (marca, modelo, año, color, kilometraje, estado)
- Auditoría o historial de cambios en precio o entrega inmediata
- Interfaz gráfica o web (solo consola)
- Edición masiva de múltiples vehículos a la vez

## Decisions

**Campo persistente vs cálculo dinámico para entrega inmediata**
- **Decisión:** Usar campo persistente `aptoEntregaInmediata` (Boolean) en `Vehiculo`
- **Rationale:** La operación real requiere edición manual tras revisiones técnicas informales. El cálculo automático solo es un valor inicial.
- **Alternativa considerada:** Mantener cálculo dinámico y agregar campo override. Rechazado por complejidad innecesaria para el caso informal.

**Métodos de actualización separados vs método genérico update**
- **Decisión:** Métodos específicos `actualizarPrecio()` y `actualizarEntregaInmediata()` en repositorio
- **Rationale:** Validaciones diferentes para cada campo (precio tiene reglas, entrega inmediata no). Más claro y type-safe.
- **Alternativa considerada:** Método genérico `actualizar(codigo, campo, valor)`. Rechazado por perder validaciones específicas y type safety.

**Opciones de menú separadas vs opción única de edición**
- **Decisión:** Dos opciones de menú independientes (14 y 15)
- **Rationale:** UX más clara - el usuario sabe exactamente qué va a editar. Evita confusión con múltiples prompts.
- **Alternativa considerada:** Una opción "Editar vehículo" con submenú. Rechazado por agregar un nivel de navegación innecesario.

**Migración de base de datos**
- **Decisión:** Script SQL manual para agregar columna `apto_entrega_inmediata` con valor default basado en lógica existente
- **Rationale:** Control total sobre datos existentes. Se puede calcular el valor correcto para cada vehículo usando la lógica del dominio.
- **Alternativa considerada:** Agregar columna nullable y actualizar en código. Rechazado por dejar datos inconsistentes.

## Risks / Trade-offs

**[Riesgo] Datos existentes sin valor de entrega inmediata**
- **Mitigación:** Script de migración calcula el valor inicial para todos los vehículos existentes usando la misma lógica que el constructor (0 km = true, usado si km < 50000 y antigüedad <= 5 años).

**[Riesgo] Inconsistencia si se edita kilometraje o año en el futuro**
- **Mitigación:** Documentar que estos campos no son editables. Si en el futuro se requiere edición, se debe recalcular `aptoEntregaInmediata` o dejar que el usuario lo edite manualmente.

**[Trade-off] Cálculo automático solo en creación**
- La entrega inmediata ya no se recalcula automáticamente si cambian las condiciones (ej. un usado pasa el umbral de 5 años). El usuario debe editarlo manualmente. Aceptable dado el caso de uso informal.

## Migration Plan

**Paso 1: Agregar columna a base de datos**
```sql
ALTER TABLE Vehiculos ADD apto_entrega_inmediata BIT NULL;
GO

-- Calcular valor inicial para vehículos existentes
UPDATE Vehiculos 
SET apto_entrega_inmediata = 
  CASE 
    WHEN estado_unidad = 'CERO_KM' THEN 1
    WHEN estado_unidad = 'USADO' AND kilometraje < 50000 AND YEAR(GETDATE()) - anio <= 5 THEN 1
    ELSE 0
  END;
GO

ALTER TABLE Vehiculos ALTER COLUMN apto_entrega_inmediata BIT NOT NULL;
GO
```

**Paso 2: Modificar clase Vehiculo**
- Agregar campo `private Boolean aptoEntregaInmediata`
- Modificar constructor para calcular valor inicial
- Reemplazar método `esAptoEntregaInmediata()` con getter `getAptoEntregaInmediata()`
- Agregar setter `setAptoEntregaInmediata(Boolean)`

**Paso 3: Modificar repositorio**
- Agregar método `actualizarPrecio(String codigo, Double nuevoPrecio)` en `VehiculoRepository`
- Agregar método `actualizarEntregaInmediata(String codigo, Boolean nuevoEstado)` en `VehiculoRepository`
- Implementar en `MssqlVehiculoRepository` con SQL UPDATE
- Modificar `guardar()` para incluir columna `apto_entrega_inmediata` en INSERT
- Modificar `mapearVehiculo()` para leer columna `apto_entrega_inmediata` desde ResultSet

**Paso 4: Modificar servicio**
- Agregar `actualizarPrecioVehiculo(String codigo, Double nuevoPrecio)` con validaciones
- Agregar `actualizarEntregaInmediataVehiculo(String codigo, Boolean nuevoEstado)`
- Validaciones: precio > 0, finito, 2 decimales

**Paso 5: Modificar UI**
- Agregar opción 14 en menú: "Editar precio de vehículo"
- Agregar opción 15 en menú: "Editar entrega inmediata de vehículo"
- Implementar `editarPrecio()` en `ConsolaApp`
- Implementar `editarEntregaInmediata()` en `ConsolaApp`

**Rollback strategy:**
- Si hay error en migración de DB: ejecutar `ALTER TABLE Vehiculos DROP COLUMN apto_entrega_inmediata`
- Si hay error en código: revertir cambios en Vehiculo, repositorio, servicio y UI por git
