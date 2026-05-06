package Cuentas;

/**
 * Clase principal para el manejo de cuentas sencillas
 *
 * @author lrafs
 */
public class Main {

    /**
     * Punto de entrada de la aplicación
     *
     * @param args Argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        CCuenta cuenta1;
        double saldoActual;
        float cantidad = 2300;

        cuenta1 = new CCuenta("Antonio López", "1000-2365-85-1230456789", 2500, 0);
        saldoActual = cuenta1.estado();
        System.out.println("El saldo actual es" + saldoActual);

        operativa_cuenta(cuenta1, cantidad);
    }

    /**
     * Realiza las operaciones de retiro e ingreso sobre una cuenta
     *
     * @param cuenta1 La cuenta sobre la que se opera
     * @param cantidad La cantidad inicial para el retiro
     */
    public static void operativa_cuenta(CCuenta cuenta1, float cantidad) {
        try {
            cuenta1.retirar(cantidad);
        } catch (Exception e) {
            System.out.print("Fallo al retirar");
        }
        try {
            System.out.println("Ingreso en cuenta");
            cuenta1.ingresar(695);
        } catch (Exception e) {
            System.out.print("Fallo al ingresar");
        }
    }
}
