# Spec Delta

## MODIFIED Requirements

### Requirement: Evaluación comercial
El sistema SHALL permitir clasificar vehículos comercialmente y obtener aptitud de entrega inmediata mediante la interfaz EvaluatableComercial. La aptitud de entrega inmediata es un campo persistente que se calcula inicialmente al crear el vehículo y puede editarse manualmente posteriormente.

#### Scenario: Categoría comercial por tipo y precio
- **WHEN** se invoca obtenerCategoriaComercial() en un vehículo
- **THEN** se devuelve una categoría combinando tipo y rango de precio (ej. "Automóvil Premium 0 km")

#### Scenario: Obtener aptitud de entrega inmediata
- **WHEN** se invoca esAptoEntregaInmediata() en un vehículo
- **THEN** se devuelve el valor del campo persistente aptoEntregaInmediata (true/false)
