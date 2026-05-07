package cuentas;

/**
 * Clase que representa una cuenta bancaria.
 * Permite realizar operaciones de ingreso y retirada de dinero.
 *
 * @author Victor
 * @version 1.0
 * @since 1.0
 * @see <a href="https://docs.oracle.com/en/java/">Java Documentation</a>
 */
public class CCuenta {

    private String nombre;
    private String cuenta;
    private double saldo;
    private double tipoInterés;

    /**
     * Constructor vacío de la clase CCuenta.
     */
    public CCuenta() {
    }

    /**
     * Constructor con parámetros de la cuenta.
     *
     * @param nom Nombre del titular
     * @param cue Número de cuenta
     * @param sal Saldo inicial
     * @param tipo Tipo de interés
     */
    public CCuenta(String nom, String cue, double sal, double tipo) {
        nombre = nom;
        cuenta = cue;
        saldo = sal;
    }

    /**
     * Devuelve el saldo actual de la cuenta.
     *
     * @return saldo actual
     */
    public double estado() {
        return getSaldo();
    }

    /**
     * Permite retirar dinero de la cuenta.
     *
     * @param cantidad Cantidad a retirar
     */
    public void retirar(double cantidad) {

        try {
            System.out.println("Retiro en cuenta:" + cantidad);

            if (cantidad <= 0) {
                throw new Exception("No se puede retirar una cantidad negativa");
            }

            if (estado() < cantidad) {
                throw new Exception("No se hay suficiente saldo");
            }

            setSaldo(getSaldo() - cantidad);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    /**
     * Permite ingresar dinero en la cuenta.
     *
     * @param cantidad Cantidad a ingresar
     */
    public void ingresar(double cantidad) {

        try {
            System.out.println("Ingreso en cuenta:" + cantidad);

            if (cantidad < 0) {
                throw new Exception("No se puede ingresar una cantidad negativa");
            }

            setSaldo(getSaldo() + cantidad);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    /**
     * Devuelve el nombre del titular.
     *
     * @return nombre del titular
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre del titular.
     *
     * @param nombre Nuevo nombre del titular
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el número de cuenta.
     *
     * @return número de cuenta
     */
    public String getCuenta() {
        return cuenta;
    }

    /**
     * Modifica el número de cuenta.
     *
     * @param cuenta Nuevo número de cuenta
     */
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    /**
     * Devuelve el saldo actual.
     *
     * @return saldo actual
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Modifica el saldo de la cuenta.
     *
     * @param saldo Nuevo saldo
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * Devuelve el tipo de interés.
     *
     * @return tipo de interés
     */
    public double getTipoInterés() {
        return tipoInterés;
    }

    /**
     * Modifica el tipo de interés.
     *
     * @param tipoInterés Nuevo tipo de interés
     */
    public void setTipoInterés(double tipoInterés) {
        this.tipoInterés = tipoInterés;
    }
}