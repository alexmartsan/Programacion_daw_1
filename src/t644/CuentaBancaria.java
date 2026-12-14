package t644;

public class CuentaBancaria {
    private  String titular;
    private double saldo;

    
    public CuentaBancaria() {
    }
    public CuentaBancaria(String titular){
        this.titular = titular;
        saldo = 0;
    }
    public CuentaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }
    public String getTitular() {
        return titular;
    }
    
    public void depositar (double cantidad){
        if(cantidad > 0){
            saldo += cantidad;
        }
    }
    public void retirar(double cantidad){
        if (cantidad > 0 && cantidad <= saldo){
            saldo += cantidad;
        }
    }
    public double obtenerSaldo(){
        return saldo;
    }
    public  String obtenerTitular(){
        return titular;
    }

    @Override
    public String toString(){
        return "Titular =" + titular + ", Saldo =" + saldo;
    }
}
