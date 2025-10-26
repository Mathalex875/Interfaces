package org.example;
/*Autor: Alexis González
* Fecha: 25/10/2025
* Descripcion: Creamos una clase Terrestre
* */


public class Terrestre extends Vehiculo implements Motor{
    /*
    * Constructor de la clase Terestre
    * @param velocidadActual Parametro que define la velocidad actual de un vehiculo terrestre
    * @param velocidadMaxima Parametro que define la velocidad maxima permitida para un
    * vehiculo terrestre
    * */
    public Terrestre(int velocidadActual, int velocidadMaxima){
        //Invocar al constructor de la clase padre
        super(velocidadActual, velocidadMaxima);
    }

    /*
    * Implementacion del metodo abstracto acelera heredando de un vehiculo que permite incrementar la
    * velocidad de un vehiculo terrestre
    * @param velocidad parametro que ofrece que define el inplementacion de la velocidad
    * de un vehiculo terrestre
    * */
    public void acelerar(int velocidad){
        int vel = velocidadActual + velocidad;
        if (vel>velocidadMaxima){
            System.out.println("Supera la velocidad maxima permitida");
        }else{
            velocidadActual = vel;
        }
    }

    /*
    * Implementacion del metodo abstraccion frenar heredado de vehiculo que permite
    * decrementar la velocidad de un vehiculo terrestre
    * @param velocidad Parametro que define del decremento de la velocidad
    * de un vehiculo terrestre
    *
    * */

    public void frenar(int velocidad){
        int vel = velocidadActual - velocidad;
        if (vel<0){
            System.out.println("La velocidad no puede ser negativa");
        }else{
            velocidadActual = vel;
        }
    }

    /*
    * Implementacion del metodo abstracto calcularRevolucionesMotor
    * heredado de vehiculo que calcula es resolucion de un motor
    * como la multiplicacion de su fuerza por su radio
    * @param fuerza parametro que define la fuerza del motor de un vehiculo
    * @param radio prametro que define el radio del motor de un vehiculo
    * */
    public int calcularRevolucionMotor(int fuerza, int radio){
        return(fuerza * radio);
    }
}
