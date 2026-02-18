package examen.ejercicio01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CBilleteraTest {

    /**
     * Tests del metodo añadirDinero
     */
    @Test
    void añadirDineroPositivo() {
        CBilletera x = new CBilletera();
        x.saldo = 200;
        x.anadirDinero(100);
        assertEquals(x.saldo, 300);
    }

    @Test
    void anadirDineroNegativo() {
        CBilletera x = new CBilletera();
        x.saldo = 200;
        x.anadirDinero(-100);
        assertEquals(x.saldo, 200);
    }

    @Test
    void anadirDineroMaximo() {
        CBilletera x = new CBilletera();
        x.saldo = 200;
        x.anadirDinero(999999999);
        assertEquals(x.saldo, 1000000199);
    }

    @Test
    void anadirDineroSaldoNegativo() {
        CBilletera x = new CBilletera();
        x.saldo = -200;
        x.anadirDinero(100);
        assertEquals(x.saldo, -100);
    }

    /**
     * Tests del metodo pagar
     */
    @Test
    void pagarPositivo() {
        CBilletera x = new CBilletera();
        x.saldo = 200;
        x.pagar(100);
        assertEquals(x.saldo, 100);
    }

    @Test
    void pagarNegativo() {
        CBilletera x = new CBilletera();
        x.saldo = 200;
        x.pagar(-100);
        assertEquals(x.saldo, 200);
    }

    @Test
    void pagarConSaldoInsuficiente() {
        CBilletera x = new CBilletera();
        x.saldo = 200;
        x.pagar(300);
        assertEquals(x.saldo, 200);
    }

    @Test
    void pagarConSaldoNegativo() {
        CBilletera x = new CBilletera();
        x.saldo = -200;
        x.pagar(100);
        assertEquals(x.saldo, -200);
    }




}