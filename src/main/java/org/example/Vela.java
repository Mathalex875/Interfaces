package org.example;
/*
* Autor: Alexis González
* Fecha: 25/10/2025
* Esta interfaz denomina Vela modela una superficie utilizada para
* propulsar una embarcacion mediante la accion del viento sobre ella
* la interfaz sera implementacion por la clase Acuatico*/
public interface Vela {
    /*
    * Metodo abstrrato que recomienda una determinada velocidad del cehpiculo de
    * acuerda a la velocidad del viento
    * @param velocidadViento Parametro que define la velocidad del
    * viento que influenciara en la velocidad del vehivulo
    *
    * */

    void recomedarVelocidad(int velocidadViento);
}
