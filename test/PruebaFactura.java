import contable.*;
import java.math.BigDecimal;

public class PruebaFactura {
    private static final Calculadora calculadora = new Calculadora();

    private static void comprobar(String precio, int cantidad, String descuento,
                                  String base, String iva, String total) {
        Factura f = calculadora.calcular(new BigDecimal(precio), cantidad);
        if (!f.descuento.equals(new BigDecimal(descuento))
                || !f.baseImponible.equals(new BigDecimal(base))
                || !f.iva.equals(new BigDecimal(iva))
                || !f.total.equals(new BigDecimal(total))) {
            throw new AssertionError("Para " + precio + " x " + cantidad
                    + " se esperaba IVA " + iva + " y se obtuvo " + f.iva);
        }
        System.out.println(precio + " x " + cantidad + " -> IVA " + f.iva + ", total " + f.total);
    }

    private static void rechazar(String precio, int cantidad) {
        try {
            calculadora.calcular(new BigDecimal(precio), cantidad);
            throw new AssertionError("Se aceptaron valores no positivos");
        } catch (IllegalArgumentException esperado) {
            System.out.println("Rechazado: " + precio + " x " + cantidad);
        }
    }

    public static void main(String[] args) {
        comprobar("125.00", 4, "50.00", "450.00", "67.50", "517.50");
        comprobar("25.00", 4, "5.00", "95.00", "14.25", "109.25");
        comprobar("15.00", 2, "0.00", "30.00", "4.50", "34.50");
        comprobar("99.99", 1, "0.00", "99.99", "15.00", "114.99");
        comprobar("499.99", 1, "25.00", "474.99", "71.25", "546.24");
        comprobar("0.10", 1, "0.00", "0.10", "0.02", "0.12");
        rechazar("0", 1);
        rechazar("-1", 1);
        rechazar("10", 0);
        rechazar("10", -1);
    }
}
