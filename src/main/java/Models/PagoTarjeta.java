package Models;

import Interface.Pago;

public class PagoTarjeta implements Pago {
    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago de "+monto +" realizado con Tarjeta");

    }
}
