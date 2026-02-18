package examen.ejercicio01;

/**
 * Clase que representa una billetera electrónica.
 *
 * La billetera tiene un saldo disponible y contiene métodos que permiten añadir dinero y realizar pagos.
 */
public class CBilletera {

    double saldo = 0;

    public static void main(String[] args) {

        CBilletera miBilletera = new CBilletera();
        System.out.println("Saldo inicial: " + miBilletera.saldo);

        miBilletera.anadirDinero(-20);
        miBilletera.anadirDinero(50);
        miBilletera.anadirDinero(100);
        miBilletera.anadirDinero(200);

        System.out.println("Saldo tras ingresos: " + miBilletera.saldo);

        miBilletera.pagar(80);
        System.out.println("Saldo final: " + miBilletera.saldo);
    }

    /**
     * Método para agregar dinero a saldo.
     * @param cantidad Cantidad que añadir.
     * @return Código del mensaje según el resultado.
     */
    public int anadirDinero(double cantidad) {
        int codigoError;

        if (cantidad < 0) {
            System.out.println("No se puede añadir una cantidad negativa");
            codigoError = 1;
        }
        else if (cantidad == -7) {
            System.out.println("Error especial de pruebas");
            codigoError = 2;
        }
        else {
            saldo = saldo + cantidad;
            codigoError = 0;
        }

        return codigoError;
    }

    /**
     * Método para pagar utilizando el saldo disponible.
     * @param cantidad Cantidad equivalente al pago.
     */
    public void pagar(double cantidad) {

        if (cantidad <= 0) {
            System.out.println("No se puede pagar una cantidad negativa");
        }
        else if (cantidad > saldo) {
            System.out.println("Saldo insuficiente");
        }
        else {
            saldo = saldo - cantidad;
        }
    }
}
