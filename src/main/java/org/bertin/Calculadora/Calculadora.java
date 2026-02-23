package org.bertin.Calculadora;

public class Calculadora {
    private int resultado;


    public int sumar(int a, int b){
        this.resultado = a+b;
        return resultado;
    }

    public int restar(int a, int b){
        this.resultado = a-b;
        return resultado;
    }

    public int multiplicar(int a, int b){
        this.resultado = a*b;
        return resultado;
    }

    public int dividir(int a, int b)throws ArithmeticException{
        if(b==0){
            System.out.println("Ocurrió un error en la operación aritmética.");
            throw new ArithmeticException("Error en el denominador");
        }
            this.resultado = a/b;
            return resultado;
    }
}
