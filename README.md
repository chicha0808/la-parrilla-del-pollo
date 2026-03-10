🍗 La Parriya del Pollo - Sistema de Punto de Venta (POS)

Sistema robusto de caja física y gestión de pedidos para pollería, desarrollado con *Java, Spring Boot y JHipster*. 

## 🚀 Flujo de Caso de Uso Principal (Caja Físca)
1. *Apertura:* El empleado (Cajero) inicia su sesión y abre un TurnoCaja con un monto inicial.
2. *Toma de Pedido:* Se crea un Pedido (En Local, Para Llevar o Delivery) asignando los DetallesPedido (Ej. 1/4 de Pollo, Gaseosa).
3. *Pago y Facturación:* Se registra el Pago (Efectivo, Yape, Tarjeta) con su respectivo IGV y se emite el Comprobante (Boleta/Factura).
4. *Cierre:* Al final del día, el cajero cierra el TurnoCaja, calculando la diferencia entre el sistema y el efectivo real.

## 🛠️ Requisitos Previos e Instalación
* Java 21 instalado (JAVA_HOME configurado).
* Node.js (para el frontend, si aplica).

*Para ejecutar el proyecto en entorno de desarrollo:*
```bash
mvnw
