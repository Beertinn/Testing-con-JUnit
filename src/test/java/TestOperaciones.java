import org.bertin.Calculadora.Calculadora;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class TestOperaciones{
    @Test
    public void TestSuma(){
        Calculadora calc = new Calculadora();
        int resultadoEsperadoSuma = 7;
        assertEquals(resultadoEsperadoSuma,calc.sumar(5,2));
    }

    @Test
    public void TestResta(){
        Calculadora calc = new Calculadora();
        int resultadoEsperadoResta = 3;
        assertEquals(resultadoEsperadoResta,calc.restar(5,2));
    }

    @Test
    public void TestMultiplicacion(){
        Calculadora calc = new Calculadora();
        int resultadoEsperadoMultiplicacion = 10;
        assertEquals(resultadoEsperadoMultiplicacion,calc.multiplicar(5,2));
    }

    @Test
    public void TestDivision(){
        Calculadora calc = new Calculadora();
        int resultadoEsperadoDivision = 2;
        assertEquals(resultadoEsperadoDivision,calc.dividir(5,2));
    }


}
