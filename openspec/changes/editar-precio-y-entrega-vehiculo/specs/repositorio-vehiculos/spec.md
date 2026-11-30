# Spec Delta

## MODIFIED Requirements

### Requirement: Repositorio específico de vehículos
El sistema SHALL proporcionar una interfaz `VehiculoRepository extends RepositorioGenerico<Vehiculo, String>` que herede las operaciones CRUD genéricas, declare métodos específicos del dominio y métodos de actualización de campos editables.

#### Scenario: Listar vehículos por estado
- **WHEN** se invoca listarPorEstado(EstadoUnidad estado) en VehiculoRepository
- **THEN** se devuelve una lista de vehículos filtrados por el estado especificado

#### Scenario: Listar vehículos por tipo
- **WHEN** se invoca listarPorTipo(TipoVehiculo tipo) en VehiculoRepository
- **THEN** se devuelve una lista de vehículos filtrados por el tipo especificado

## ADDED Requirements

### Requirement: Actualización de precio en repositorio
El sistema SHALL proporcionar un método en VehiculoRepository para actualizar el precio de lista de un vehículo existente mediante su código de inventario.

#### Scenario: Actualizar precio exitosamente
- **WHEN** se invoca actualizarPrecio(String codigo, Double nuevoPrecio) con un código existente y precio válido
- **THEN** se ejecuta UPDATE en base de datos sobre la columna precio_lista y se confirma la operación

#### Scenario: Actualizar precio con código inexistente
- **WHEN** se invoca actualizarPrecio(String codigo, Double nuevoPrecio) con un código inexistente
- **THEN** la operación no afecta filas y se devuelve false o se lanza excepción según implementación

### Requirement: Actualización de entrega inmediata en repositorio
El sistema SHALL proporcionar un método en VehiculoRepository para actualizar la aptitud de entrega inmediata de un vehículo existente mediante su código de inventario.

#### Scenario: Actualizar entrega inmediata exitosamente
- **WHEN** se invoca actualizarEntregaInmediata(String codigo, Boolean nuevoEstado) con un código existente
- **THEN** se ejecuta UPDATE en base de datos sobre la columna apto_entrega_inmediata y se confirma la operación

#### Scenario: Actualizar entrega inmediata con código inexistente
- **WHEN** se invoca actualizarEntregaInmediata(String codigo, Boolean nuevoEstado) con un código inexistente
- **THEN** la operación no afecta filas y se devuelve false o se lanza excepción según implementación

### Requirement: Persistencia de campo apto_entrega_inmediata
El sistema SHALL incluir la columna apto_entrega_inmediata (BIT) en la tabla Vehiculos de MSSQL y mapearla al campo correspondiente en la clase Vehiculo.

#### Scenario: Guardar vehículo con entrega inmediata
- **WHEN** se invoca guardar(Vehiculo vehiculo) con aptoEntregaInmediata = true
- **THEN** se ejecuta INSERT incluyendo apto_entrega_inmediata = 1 en la consulta

#### Scenario: Guardar vehículo sin entrega inmediata
- **WHEN** se invoca guardar(Vehiculo vehiculo) con aptoEntregaInmediata = false
- **THEN** se ejecuta INSERT incluyendo apto_entrega_inmediata = 0 en la consulta

#### Scenario: Recuperar entrega inmediata desde base de datos
- **WHEN** se lee un registro desde MSSQL con apto_entrega_inmediata = 1
- **THEN** se mapea al campo aptoEntregaInmediata = true en el objeto Vehiculo
