# Spec Delta

## MODIFIED Requirements

### Requirement: Menú interactivo numerado
El sistema SHALL presentar un menú numerado con las opciones de registro, consulta, edición, eliminación, reporte y salida, y SHALL volver a mostrarlo después de una operación válida.

#### Scenario: Selección válida
- **WHEN** el usuario elige una opción existente del menú
- **THEN** el sistema ejecuta la operación correspondiente y vuelve al menú

#### Scenario: Opción inválida
- **WHEN** el usuario elige una opción inexistente o texto no entero
- **THEN** el sistema muestra un mensaje claro y vuelve a solicitar una opción

#### Scenario: Salida
- **WHEN** el usuario elige la opción 0
- **THEN** el sistema termina el bucle y finaliza la aplicación

## ADDED Requirements

### Requirement: Edición de precio desde menú
El sistema SHALL proporcionar una opción de menú para editar el precio de un vehículo existente ingresando su código de inventario.

#### Scenario: Editar precio exitosamente
- **WHEN** el usuario selecciona editar precio, ingresa un código existente y un nuevo precio válido
- **THEN** el sistema muestra el precio actual, solicita el nuevo, valida y confirma la actualización

#### Scenario: Editar precio con código inexistente
- **WHEN** el usuario selecciona editar precio e ingresa un código inexistente
- **THEN** el sistema captura VehiculoNoEncontradoException y muestra error claro sin salir del menú

### Requirement: Edición de entrega inmediata desde menú
El sistema SHALL proporcionar una opción de menú para editar la aptitud de entrega inmediata de un vehículo existente ingresando su código de inventario.

#### Scenario: Editar entrega inmediata exitosamente
- **WHEN** el usuario selecciona editar entrega inmediata, ingresa un código existente y confirma el nuevo estado
- **THEN** el sistema muestra el estado actual, solicita el nuevo y confirma la actualización

#### Scenario: Editar entrega inmediata con código inexistente
- **WHEN** el usuario selecciona editar entrega inmediata e ingresa un código inexistente
- **THEN** el sistema captura VehiculoNoEncontradoException y muestra error claro sin salir del menú
