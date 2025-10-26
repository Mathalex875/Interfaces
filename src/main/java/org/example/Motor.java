package org.example;
/*
* Autor: Alexis González
* Fecha: 25/10/2025
*
* Esta interfaz denominada Motor modela un motor que sera implementacion por las clases terrestre y
* acuatico*/
public interface Motor {

    /*
    * Metodo abstracto que permite clacular las revoluciones de un motor
    * a partir de la fuerza y radio del motor
    * @param fuerza parametro que dedine la fuerza del motor de un vehiculo
    * @param radio Parametro que define el radio del motor de un vehiculo
    *
    * */

    int calcularRevolucionMotor(int fuerza, int radio);

}
