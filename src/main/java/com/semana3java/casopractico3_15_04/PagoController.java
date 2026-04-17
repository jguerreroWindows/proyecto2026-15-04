package com.semana3java.casopractico3_15_04;

import Interface.Pago;
import Models.PagoTarjeta;
import Models.PagoTransferencia;
import Models.PagoYape;

public class PagoController {
    public static void main(String[] args) {
        Pago pago1 = new PagoYape();
        Pago pago2 = new PagoTarjeta();
        Pago pago3 = new PagoTransferencia();

        pago1.procesarPago(100);
        pago2.procesarPago(200);
        pago3.procesarPago(300);
    }
}
