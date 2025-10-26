package org.example;
/*
* Autor: Alexis González
* Fecha: 25/10/2025
*
* clase abstracta es una clase que no puede ser instante directamente
* es decir no se pueden crear objetos a partir de ella. Su principal propisito
* es servir como modelo o plantilla para que otras clases hereden sus caractisticas.
* Las clases abstractas se utiliza cuando se quiere definir un comportamiento
* comun para un conjunto de clases relaconadas, pero dejando ciertos detalles
* sin implementar, para que las subclases los definan segum sus propias necesidades*/
public abstract class Vehiculo {
    int velocidadActual;
    int velocidadMaxima;
    public Vehiculo(int velocidadActual, int velocidadMaxima) {
        this.velocidadActual = velocidadActual;
        this.velocidadMaxima = velocidadMaxima;
    }

    public void imprimir(){
        System.out.println("Velocidad Actual: " + velocidadActual);
        System.out.println("Velocidad Maxima: " + velocidadMaxima);
    }

    /*
    * Metodo abstracto es aquel que se declara pero no se implemento dentro
    * de una clase abstracta. Su cuerpo es reemplazado por una declaracion
    * vacia, y las clases hijas (subclases) son las responsables
    * de proporcionar la implementacion concreta del metodo*/
    abstract public void acelerar(int velocidad);

    /*
    * Metodo abstracto que permite decrementar la velocidad de un vehiculo
    * @param velocidad Parametro que define el decremento de la velocidad de un vehiculo.
    *
    * */
    abstract void frenar(int velocidad);
}
