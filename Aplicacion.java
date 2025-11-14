public class Aplicacion {
    public static void main(String[] args) {
        Persona persona = new Persona("Emilia", 27);
        Persona persona2 = new Persona("Francisco", 24);
        Persona persona3 = new Persona("Mitty", 30);
        CuentaBancaria cuentaBancaria = new CuentaBancaria(100, persona);
        CuentaBancaria cuentaBancaria2 = new CuentaBancaria(100, persona2);
        CuentaBancaria cuentaBancaria3 = new CuentaBancaria(100, persona3);
        CuentaBancaria.dato.add(cuentaBancaria);
        CuentaBancaria.dato.add(cuentaBancaria2);
        CuentaBancaria.dato.add(cuentaBancaria3);
        cuentaBancaria.depositar(3000);
        cuentaBancaria.depositar(5000);
        cuentaBancaria.retirar(2000);
        cuentaBancaria2.retirar(5000);
        System.out.println("El saldo es: " + cuentaBancaria.getSaldo());

        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}
