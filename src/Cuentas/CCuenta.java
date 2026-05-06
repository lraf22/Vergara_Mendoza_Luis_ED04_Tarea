package Cuentas;

/**
 * Clase que representa una cuenta bancaria con operaciones básicas
 *
 * @author lrafs
 * @version 1.0
 */
public class CCuenta {

    /** Nombre del titular de la cuenta */
    private String nombre;
    /** Numero de cuenta asignado a la cuenta */
    private String cuenta;
    /** Saldo disponible en la cuenta */
    private double saldo;
    /** Tipo de interes asignado a la cuenta */
    private double tipoInteres;

    /**
     * Constructor por defecto
     * 
     */
    public CCuenta() {
    }

    /**
     * Constructor por parámetros
     *
     * @param nom Nombre del titular
     * @param cue Número de cuenta
     * @param sal Saldo inicial
     * @param tipo Tipo de interés
     */
    public CCuenta(String nom, String cue, double sal, double tipo) {
        this.nombre = nom;
        this.cuenta = cue;
        this.saldo = sal;
        this.tipoInteres = tipo;
    }

    /**
     * Método que permite ingresar dinero en la cuenta
     *
     * @param cantidad La cantidad de dinero a ingresar
     * @throws Exception Si la cantidad es negativa
     */
    public void ingresar(double cantidad) throws Exception {
        if (cantidad < 0) {
            throw new Exception("No se puede ingresar una cantidad negativa");
        }
        setSaldo(getSaldo() + cantidad);
    }

    /**
     * Método que permite retirar dinero de la cuenta
     *
     * @param cantidad La cantidad de dinero a retirar
     * @throws Exception Si la cantidad es negativa o no hay saldo suficiente
     */
    public void retirar(double cantidad) throws Exception {
        if (cantidad <= 0) {
            throw new Exception("No se puede retirar una cantidad negativa");
        }
        if (estado() < cantidad) {
            throw new Exception("No se hay suficiente saldo");
        }
        setSaldo(getSaldo() - cantidad);
    }

    /**
     * Encapsulamiento de los atributos de la clase Getters y setters
     */
    /**
     * Getter de Nombre
     *
     * @return nombre Devuelve el nombre del titular 
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Setter de nombre
     *
     * @param nombre El nombre del titular a establecer
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Getter de cuenta
     *
     * @return cuenta Devuelve el numero de cuenta
     */
    public String getCuenta() {
        return cuenta;
    }

    /**
     * Setter de cuenta
     *
     * @param cuenta El número de cuenta a establecer
     */
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    /**
     * Getter de saldo
     *
     * @return saldo Devuelve el saldo de la cuenta
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Setter de saldo
     *
     * @param saldo El nuevo saldo de la cuenta
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * Devuelve el saldo actual de la cuenta
     *
     * @return El saldo disponible en la cuenta en formato double
     */
    public double estado() {
        return getSaldo();
    }
}
