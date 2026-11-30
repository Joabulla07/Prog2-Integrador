# Proposal

## Why

Actualmente el sistema no permite editar datos de vehículos después de su registro. En la operación real de una concesionaria, el precio de los vehículos cambia por ajustes de mercado y la aptitud de entrega inmediata puede modificarse tras revisiones técnicas informales. Sin capacidad de edición, los datos quedan obsoletos y no reflejan el estado actual del inventario.

## What Changes

- Agregar campo `aptoEntregaInmediata` (Boolean) a la clase `Vehiculo` como campo persistente en lugar de cálculo dinámico
- Calcular valor inicial de `aptoEntregaInmediata` en el constructor usando la lógica actual (0 km siempre true, usado si km < 50.000 y antigüedad <= 5 años)
- Agregar métodos de actualización en `VehiculoRepository`: `actualizarPrecio(codigo, nuevoPrecio)` y `actualizarEntregaInmediata(codigo, nuevoEstado)`
- Agregar métodos en `ConcesionariaService`: `actualizarPrecioVehiculo(codigo, nuevoPrecio)` y `actualizarEntregaInmediataVehiculo(codigo, nuevoEstado)` con validaciones
- Agregar dos opciones nuevas en el menú de consola: "Editar precio de vehículo" y "Editar entrega inmediata de vehículo"
- Actualizar esquema de base de datos para incluir columna `apto_entrega_inmediata` en tabla `Vehiculos`

## Capabilities

### New Capabilities
- `edicion-vehiculo`: Define las operaciones de edición de campos editables de vehículos (precio y aptitud de entrega inmediata) con sus validaciones correspondientes.

### Modified Capabilities
- `comportamiento-vehiculo`: El requisito de evaluación comercial cambia - `esAptoEntregaInmediata()` deja de ser un cálculo dinámico y pasa a ser un getter de un campo persistente que puede ser editado manualmente.
- `menu-interactivo-consola`: Se agregan dos nuevas opciones de menú para editar precio y entrega inmediata de vehículos.
- `repositorio-vehiculos`: Se agregan operaciones de actualización (UPDATE) al repositorio, que actualmente solo tiene operaciones CRUD básicas sin update.

## Impact

**Afectado:**
- `Vehiculo.java`: Agregar campo `aptoEntregaInmediata`, modificar constructor, agregar getter/setter
- `VehiculoRepository.java`: Agregar métodos `actualizarPrecio()` y `actualizarEntregaInmediata()`
- `MssqlVehiculoRepository.java`: Implementar métodos de actualización con SQL UPDATE
- `ConcesionariaService.java`: Agregar métodos de servicio con validaciones
- `ConsolaApp.java`: Agregar opciones 14 y 15 en menú, implementar métodos de UI
- Base de datos MSSQL: Agregar columna `apto_entrega_inmediata` (BIT) a tabla `Vehiculos`

**Validaciones:**
- Precio: debe ser > 0, finito, con máximo 2 decimales
- Entrega inmediata: sin restricciones (libre edición)

**Compatibilidad:**
- Cambio en esquema de DB requiere migración
- El cálculo automático de entrega inmediata solo se aplica en creación, no en lectura
