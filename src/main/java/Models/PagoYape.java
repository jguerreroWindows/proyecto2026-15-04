package Models;

import Interface.Pago;

public class PagoYape implements Pago {
    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago de "+monto +" realizado con Yape");
    }
}
