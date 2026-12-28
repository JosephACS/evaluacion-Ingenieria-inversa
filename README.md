# Aplicación de facturación

La aplicación calcula el subtotal, el descuento, el IVA y el total de una venta. El IVA del 15 % se aplica después de restar el descuento.

## Ejecutar la aplicación

Descarga el repositorio desde **Code → Download ZIP** y descomprime el archivo. Con Java instalado, abre una terminal en la carpeta que contiene `AplicacionContable.jar` y ejecuta lo siguiente.

```bash
java -jar AplicacionContable.jar
```

Se abre una ventana con los datos de cuatro monitores a $125,00 cada uno. Pulsa **Calcular factura** para comprobar el resultado. La aplicación funciona sin base de datos ni configuración adicional.

## Abrir y compilar en Apache NetBeans

El proyecto se probó con Apache NetBeans 25 y JDK 17.

1. En **File → Open Project**, selecciona la carpeta que contiene `build.xml` y `nbproject`.
2. Haz clic derecho en **Facturacion** y selecciona **Clean and Build**. El ejecutable se genera en `dist/AplicacionContable.jar`.
3. Selecciona **Run** en el menú del proyecto. Si NetBeans solicita la clase principal, elige `contable.Main`.

## Resultados esperados

| Producto | Precio unitario | Cantidad | Descuento | Base imponible | IVA | Total |
|---|---:|---:|---:|---:|---:|---:|
| Monitor | $125,00 | 4 | $50,00 | $450,00 | $67,50 | $517,50 |
| Teclado | $25,00 | 4 | $5,00 | $95,00 | $14,25 | $109,25 |

Para probar la segunda venta, pulsa **Limpiar**, ingresa los datos del teclado y vuelve a calcular.

Con Apache Ant instalado, ejecuta `ant clean test` desde la carpeta del proyecto para compilar y comprobar los diez casos de [PruebaFactura.java](test/PruebaFactura.java).

[Ver código fuente](src/contable) · [Ver capturas del procedimiento](capturas)
