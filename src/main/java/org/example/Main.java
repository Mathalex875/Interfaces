package org.example;

public class Main {
    public static void main(String[] args) {
        // Creating an instance of Main is unnecessary for this static context
        // Main m = new Main(); // Removed as it's not used

        Terrestre camioneta = new Terrestre(100, 250);
        System.out.println("Camioneta:");
        camioneta.imprimir();
        camioneta.acelerar(50);
        System.out.println("Nueva velocidad actual = " + camioneta.velocidadActual);

        Acuatico motoAcuatica = new Acuatico(50, 100) {
            @Override
            public void recomedarVelocidad(int velocidadViento) {

            }
        };
        System.out.println("Moto Acuática:");
        motoAcuatica.imprimir();
        System.out.println("Revoluciones del motor = " + motoAcuatica.calcularRevolucionMotor(1200, 2));
        motoAcuatica.recomendarVelocidad(20); // Fixed typo in method name
    }
}