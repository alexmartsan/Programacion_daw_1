package t6472;

public class Autobus extends Vehiculo {
    
    private int numeroPlazas;
    public Autobus(){
    }
    public Autobus(String matricula, String modelo, int potencia, int numeroPlazas) {
        super(matricula, modelo, potencia);
        this.numeroPlazas = numeroPlazas;
    }

    public int getNumeroPlazas() {
        return numeroPlazas;
    }

    public void setNumeroPlazas(int numeroPlazas) {
        this.numeroPlazas = numeroPlazas;
    }

    @Override
    public String toString() {
        return "Autobus [numeroPlazas=" + numeroPlazas + ", getMatricula()=" + getMatricula() + ", getModelo()="
                + getModelo() + ", getPotencia()=" + getPotencia() + "]";
    }

}
