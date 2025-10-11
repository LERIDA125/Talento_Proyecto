TechLab - Sistema de Gestión de Productos y Pedidos
Descripción

TechLab es un sistema de gestión de inventario y pedidos desarrollado en Java, que permite administrar productos electrónicos (laptops, smartphones y productos genéricos), realizar pedidos y mantener un historial de compras. El sistema almacena los datos de productos y pedidos en archivos JSON, lo que permite persistencia entre sesiones.

Funcionalidades principales
Gestión de Productos

Agregar productos: Permite agregar laptops, smartphones o productos genéricos, con sus características específicas (procesador, RAM, almacenamiento, sistema operativo para laptops; marca, RAM, almacenamiento, pantalla para smartphones).

Listar productos: Muestra un listado completo de todos los productos registrados con sus detalles (ID, nombre, precio, stock, etc.).

Editar productos: Permite actualizar precio y stock de un producto existente.

Eliminar productos: Elimina productos del inventario mediante su ID.

Gestión de Pedidos

Crear pedidos: Se pueden agregar múltiples productos a un pedido, indicando cantidad por producto. Se valida que haya stock suficiente.

Mostrar pedidos: Lista los pedidos realizados, mostrando detalle de cada producto, cantidad, subtotal y total del pedido.

Persistencia

Los productos se almacenan en productos.json y los pedidos en pedidos.json.

Al iniciar el sistema, se cargan los datos existentes; al salir, se guardan automáticamente los cambios.

Estructura del proyecto

Producto → Clase base de todos los productos.

Laptop y Smartphone → Subclases de Producto con atributos específicos.

LineaPedido → Representa un producto específico y su cantidad dentro de un pedido.

Pedido → Contiene varias líneas de pedido y calcula el total.

ProductoService → Maneja las operaciones CRUD de los productos y la persistencia en JSON.

PedidoService → Maneja la creación de pedidos, visualización y persistencia en JSON.

Main → Interfaz de consola que permite interactuar con el sistema mediante un menú.

Tecnologías

Java 8 o superior

Librería Gson para serialización y deserialización JSON

Uso

Ejecutar Main.java.

Seleccionar opciones del menú:

Agregar producto

Listar productos

Buscar/Actualizar producto

Eliminar producto

Crear un pedido

Listar pedidos

Salir

Los cambios se guardan automáticamente al salir del programa.
