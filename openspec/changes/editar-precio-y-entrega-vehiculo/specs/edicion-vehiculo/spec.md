# Spec Delta

## Purpose

Permite editar campos seleccionados de vehículos existentes (precio y aptitud de entrega inmediata) para mantener el inventario actualizado con ajustes de mercado y revisiones técnicas.

## ADDED Requirements

### Requirement: Edición de precio de vehículo
El sistema SHALL permitir actualizar el precio de lista de un vehículo existente mediante su código de inventario.

#### Scenario: Actualización exitosa de precio
- **WHEN** el usuario ingresa un código de vehículo existente y un nuevo precio válido (> 0, 2 decimales)
- **THEN** el sistema actualiza el precio en base de datos y confirma la operación

#### Scenario: Precio inválido
- **WHEN** el usuario ingresa un precio <= 0, null o con más de 2 decimales
- **THEN** el sistema rechaza la actualización con mensaje de error específico

#### Scenario: Vehículo inexistente al editar precio
- **WHEN** el usuario ingresa un código de vehículo que no existe
- **THEN** el sistema lanza VehiculoNoEncontradoException

### Requirement: Edición de aptitud de entrega inmediata
El sistema SHALL permitir modificar manualmente la aptitud de entrega inmediata de un vehículo existente mediante su código de inventario.

#### Scenario: Activar entrega inmediata
- **WHEN** el usuario ingresa un código de vehículo existente y confirma entrega inmediata = true
- **THEN** el sistema actualiza el campo en base de datos y confirma la operación

#### Scenario: Desactivar entrega inmediata
- **WHEN** el usuario ingresa un código de vehículo existente y confirma entrega inmediata = false
- **THEN** el sistema actualiza el campo en base de datos y confirma la operación

#### Scenario: Vehículo inexistente al editar entrega
- **WHEN** el usuario ingresa un código de vehículo que no existe
- **THEN** el sistema lanza VehiculoNoEncontradoException

### Requirement: Cálculo inicial de entrega inmediata
El sistema SHALL calcular el valor inicial de aptitud de entrega inmediata al crear un vehículo usando la lógica del dominio.

#### Scenario: Cálculo inicial para vehículo 0 km
- **WHEN** se crea un vehículo con EstadoUnidad.CERO_KM
- **THEN** el campo aptoEntregaInmediata se inicializa en true

#### Scenario: Cálculo inicial para vehículo usado apto
- **WHEN** se crea un vehículo usado con kilometraje < 50000 y antigüedad <= 5 años
- **THEN** el campo aptoEntregaInmediata se inicializa en true

#### Scenario: Cálculo inicial para vehículo usado no apto
- **WHEN** se crea un vehículo usado con kilometraje >= 50000 o antigüedad > 5 años
- **THEN** el campo aptoEntregaInmediata se inicializa en false
