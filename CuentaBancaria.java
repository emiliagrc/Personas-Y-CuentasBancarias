import java.util.ArrayList;

public class CuentaBancaria {
    private double saldo;
    private Persona titular; // Debe sacar el nombre de la clase persona
    private int numeroCuenta;
    public static ArrayList<CuentaBancaria> dato = new ArrayList<>();

    public CuentaBancaria(double saldo, Persona titular) {
        this.saldo = saldo;
        this.titular = titular;
        this.numeroCuenta = this.generarNumeroCuenta();
    }

    private int generarNumeroCuenta() {
        return (int) (Math.random() * 1000001);
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona getTitular() {
        return this.titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public int getNumeroCuenta() {
        return this.numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public void depositar(double monto) {
        this.saldo = this.saldo + monto;
    }

    public void retirar(double monto) {
        if (this.saldo > monto) {
            this.saldo = this.saldo - monto;
        } else {
            System.out.println("El saldo que quieres retirar es superior al saldo disponible");
        }
    }

    public void despliegaInformacion() {
        this.titular.despliegaInformacion();
        System.out.println("El saldo es: " + this.saldo + " " + " El número de cuenta es: " + this.numeroCuenta);
    }

    public static void imprimeInformacionDeTodasLasCuentas() {
        dato.forEach(cuentaBancaria -> {
            cuentaBancaria.despliegaInformacion();
        });
    }
}