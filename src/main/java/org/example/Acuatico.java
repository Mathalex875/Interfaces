package org.example;

/*
 * Autor: Alexis González
 * Fecha: 25/10/2025
 *
 * Clase abstracta Acuatico que representa un tipo de vehículo que se desplaza en el agua.
 * Hereda de la clase Vehiculo e implementa las interfaces Motor y Vela.
 */
public abstract class Acuatico extends Vehiculo implements Motor, Vela {

    /*
     * Constructor de la clase Acuatico.
     *
     * @param velocidadActual  parámetro que define la velocidad actual
     *                         de un vehículo acuático.
     * @param velocidadMaxima  parámetro que define la velocidad máxima
     *                         permitida para un vehículo acuático.
     */
    public Acuatico(int velocidadActual, int velocidadMaxima) {
        // Invocar al constructor de la clase padre
        super(velocidadActual, velocidadMaxima);
    }

    /*
     * Implementación del metodo abstracto acelerar heredado de Vehiculo.
     * Permite incrementar la velocidad de un vehículo acuático.
     *
     * @param velocidad parámetro que define el incremento de velocidad
     *                  de un vehículo acuático.
     */
    @Override
    public void acelerar(int velocidad) {
        int vel = velocidadActual + velocidad;
        if (vel > velocidadMaxima) {
            System.out.println("Supera la velocidad máxima permitida");
        } else {
            velocidadActual = vel;
        }
    }

    /*
     * Implementación del metodo abstracto frenar heredado de Vehiculo.
     * Permite decrementar la velocidad de un vehículo acuático.
     *
     * @param velocidad parámetro que define el decremento de velocidad
     *                  de un vehículo acuático.
     */
    @Override
    public void frenar(int velocidad) {
        int vel = velocidadActual - velocidad;
        if (vel < 0) {
            System.out.println("La velocidad no puede ser negativa");
        } else {
            velocidadActual = vel;
        }
    }

    /*
     * Implementación del metodo calcularRevolucionMotor proveniente de la interfaz Motor.
     * Calcula las revoluciones del motor como la multiplicación de su fuerza por su radio.
     *
     * @param fuerza valor que define la fuerza que tiene el motor del vehículo acuático.
     * @param radio  valor que define el radio del motor del vehículo acuático.
     * @return el resultado de la multiplicación de fuerza por radio.
     */
    @Override
    public int calcularRevolucionMotor(int fuerza, int radio) {
        return fuerza * radio;
    }

    /*
     * Implementación del metodo recomendarVelocidad proveniente de la interfaz Vela.
     * Recomienda una velocidad del vehículo de acuerdo a la velocidad del viento.
     *
     * @param velocidadViento valor que define la velocidad del viento
     *                        que influye en la velocidad del vehículo acuático.
     */


    public void recomendarVelocidad(int velocidadViento) {
        if (velocidadViento > 88 || velocidadViento < 10) {
            velocidadActual = 0;
            System.out.println("Velocidad peligrosa: el vehículo se detiene por seguridad.");
        } else {
            velocidadActual = velocidadViento;
            System.out.println("Velocidad ajustada según el viento: " + velocidadActual + " km/h");
        }
    }
}

