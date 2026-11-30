# Tasks

## 1. Migración de base de datos

- [x] 1.1 Ejecutar script SQL para agregar columna apto_entrega_inmediata a tabla Vehiculos y verificar que la columna existe con valores calculados correctamente
- [x] 1.2 Verificar que vehículos 0 km tienen apto_entrega_inmediata = 1 y vehículos usados tienen el valor calculado según kilometraje y antigüedad

## 2. Modificar modelo Vehiculo

- [x] 2.1 Agregar campo private Boolean aptoEntregaInmediata a clase Vehiculo y verificar que compila
- [x] 2.2 Modificar constructor parametrizado de Vehiculo para calcular valor inicial de aptoEntregaInmediata usando lógica del dominio y verificar que vehículos nuevos se crean con valor correcto
- [x] 2.3 Reemplazar método esAptoEntregaInmediata() con getter getAptoEntregaInmediata() y agregar setter setAptoEntregaInmediata(Boolean), verificando que el código compila y los métodos son accesibles

## 3. Modificar repositorio

- [x] 3.1 Agregar método actualizarPrecio(String codigo, Double nuevoPrecio) en interfaz VehiculoRepository y verificar que la interfaz compila
- [x] 3.2 Agregar método actualizarEntregaInmediata(String codigo, Boolean nuevoEstado) en interfaz VehiculoRepository y verificar que la interfaz compila
- [x] 3.3 Implementar actualizarPrecio() en MssqlVehiculoRepository con SQL UPDATE sobre columna precio_lista y verificar que la actualización se ejecuta correctamente en base de datos
- [x] 3.4 Implementar actualizarEntregaInmediata() en MssqlVehiculoRepository con SQL UPDATE sobre columna apto_entrega_inmediata y verificar que la actualización se ejecuta correctamente en base de datos
- [x] 3.5 Modificar método guardar() en MssqlVehiculoRepository para incluir columna apto_entrega_inmediata en INSERT y verificar que nuevos vehículos se guardan con el valor correcto
- [x] 3.6 Modificar método mapearVehiculo() en MssqlVehiculoRepository para leer columna apto_entrega_inmediata desde ResultSet y asignarla al objeto, verificando que vehículos recuperados tienen el valor correcto

## 4. Modificar servicio

- [x] 4.1 Agregar método actualizarPrecioVehiculo(String codigo, Double nuevoPrecio) en ConcesionariaService con validaciones (precio > 0, finito, 2 decimales) y verificar que lanza excepción para precios inválidos
- [x] 4.2 Agregar método actualizarEntregaInmediataVehiculo(String codigo, Boolean nuevoEstado) en ConcesionariaService y verificar que delega correctamente al repositorio
- [x] 4.3 Verificar que actualizarPrecioVehiculo() lanza VehiculoNoEncontradoException cuando el código no existe
- [x] 4.4 Verificar que actualizarEntregaInmediataVehiculo() lanza VehiculoNoEncontradoException cuando el código no existe

## 5. Modificar interfaz de consola

- [x] 5.1 Agregar opción 14 "Editar precio de vehículo" al menú en ConsolaApp y verificar que aparece en el menú
- [x] 5.2 Agregar opción 15 "Editar entrega inmediata de vehículo" al menú en ConsolaApp y verificar que aparece en el menú
- [x] 5.3 Implementar método editarPrecio() en ConsolaApp que solicita código, muestra precio actual, solicita nuevo precio y llama al servicio, verificando el flujo completo
- [x] 5.4 Implementar método editarEntregaInmediata() en ConsolaApp que solicita código, muestra estado actual, solicita nuevo estado y llama al servicio, verificando el flujo completo
- [x] 5.5 Verificar que el menú maneja VehiculoNoEncontradoException sin salir del bucle principal
- [x] 5.6 Verificar que el menú maneja DatoVehiculoInvalidoException sin salir del bucle principal

## 6. Integración y pruebas

- [x] 6.1 Ejecutar aplicación y probar edición de precio de un vehículo existente, verificando que el precio se actualiza en base de datos
- [x] 6.2 Ejecutar aplicación y probar edición de entrega inmediata de un vehículo existente, verificando que el estado se actualiza en base de datos
- [x] 6.3 Verificar que intentar editar precio de un vehículo inexistente muestra error claro y vuelve al menú
- [x] 6.4 Verificar que intentar editar entrega inmediata de un vehículo inexistente muestra error claro y vuelve al menú
- [x] 6.5 Verificar que intentar editar con precio inválido (<= 0, más de 2 decimales) muestra error específico y vuelve al menú
