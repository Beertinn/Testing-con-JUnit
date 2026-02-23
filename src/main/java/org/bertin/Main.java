package org.bertin;

import org.bertin.Calculadora.Calculadora;
import org.bertin.Users.User;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args)throws ArithmeticException {
        Calculadora calc = new Calculadora();
        System.out.println("Suma: "+ calc.sumar(5,2));
        System.out.println("Resta: "+ calc.restar(5,2));
        System.out.println("Multiplicacion: "+ calc.multiplicar(5,2));
        System.out.println("División: "+ calc.dividir(5,2)+"\n");



    }


}