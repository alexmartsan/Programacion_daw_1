package t6472;

public class Taxi extends Vehiculo {

    private int numeroLicencia;

    public Taxi(){
    }

    public Taxi(String matricula, String modelo, int potencia, int numeroLicencia) {
        super(matricula, modelo, potencia);
        this.numeroLicencia = numeroLicencia;
    }

    public int getNumeroLicencia() {
        return numeroLicencia;
    }

    public void setNumeroLicencia(int numeroLicencia) {
        this.numeroLicencia = numeroLicencia;
    }

    @Override
    public String toString() {
        return "Taxi [numeroLicencia=" + numeroLicencia + ", getMatricula()=" + getMatricula() + ", getModelo()="
                + getModelo() + ", getPotencia()=" + getPotencia() + "]";
    }

    
}
