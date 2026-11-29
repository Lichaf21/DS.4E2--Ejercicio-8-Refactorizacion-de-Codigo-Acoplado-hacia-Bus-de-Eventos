# DS.4E2--Ejercicio-8-Refactorizaci-n-de-C-digo-Acoplado-hacia-Bus-de-Eventos

Explicacion y Razonamiento de la Solucion

Para resolver este ejercicio de refactorizacion de inventarios, aplique el patron Observer para eliminar el acoplamiento rigido entre la clase del producto de inventario y los modulos externos de facturacion y estadisticas.

El razonamiento de la solucion fue el siguiente:

* La interfaz (ObservadorInventario): Define el contrato comun mediante el metodo actualizarStock. Gracias a esto, la clase del producto no interactua con clases concretas de facturacion o estadisticas, sino con una abstraccion.
* La interfaz (SujetoInventario): Declara los metodos para registrar, desvincular y notificar a los observadores.
* El Sujeto Concreto (ProductoInventario): Mantiene el control exclusivo de su stock y una lista de observadores. Al modificar el stock mediante el metodo actualizarStock, notifica automaticamente a todos los oyentes registrados pasando el codigo del producto, su nombre y la cantidad disponible.
* Los Observadores Concretos (ServicioFacturacion, ModuloEstadisticas y ModuloBitacoraInventario): Implementan la interfaz ObservadorInventario para reaccionar ante los cambios de stock ejecutando sus operaciones especificas sin que el producto conozca su existencia.

Con esta arquitectura se logra la inversion de control exigida, permitiendo agregar o modificar modulos receptores sin alterar la logica de negocio del inventario.

<img width="991" height="740" alt="image" src="https://github.com/user-attachments/assets/85daf51d-e0dd-4ed4-aff1-3c3003424465" />
