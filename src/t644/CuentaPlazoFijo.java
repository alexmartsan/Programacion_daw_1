package t644;

public class CuentaPlazoFijo extends CuentaBancaria {

    private double cantidadDepositada;
    private double tipoInteres;
    private byte periodo;

    private static final double DEPOSITO_MINIMO = 5000;
    private static final double DEPOSITO_MAXIMO = 100000;

    public CuentaPlazoFijo() {
    }

    public CuentaPlazoFijo(String titular) {
        super(titular);
        this.tipoInteres = 2;
        this.periodo = 1;
        this.cantidadDepositada = 0;
    }

    public CuentaPlazoFijo(String titular, double saldo, double tipoInteres, byte periodo) {
        super(titular, saldo);
        this.tipoInteres = tipoInteres;
        this.periodo = periodo;
    }

    public void ingresoDeposito(double cantidad) {
        if (cantidad >= DEPOSITO_MINIMO && cantidad <= DEPOSITO_MAXIMO) {
            this.cantidadDepositada = cantidad;
        }
    }

    public double consultarCantidadDepositada() {
        return cantidadDepositada;
    }

    public void eliminarDeposito() {
        if (cantidadDepositada > 0) {
            depositar(cantidadDepositada);
            cantidadDepositada = 0;
        }
    }

    @Override
    public String toString() {
        return "CuentaPlazoFijo [cantidadDepositada=" + cantidadDepositada + ", tipoInteres=" + tipoInteres
                + ", periodo="
                + periodo + ", Saldo=" + obtenerSaldo() + ", Titular=" + obtenerTitular() + "]";
    }

}
