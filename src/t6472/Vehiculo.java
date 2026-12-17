package t6472;

public class Vehiculo {
    private String matricula;
    private String modelo;
    private int potencia;

    public Vehiculo(){
    }
    public Vehiculo(String matricula, String modelo, int potencia) {
        this.matricula = matricula;
        this.modelo = modelo;
        this.potencia = potencia;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public int getPotencia() {
        return potencia;
    }

    @Override
    public String toString() {
        return "Vehiculo [matricula=" + matricula + ", modelo=" + modelo + ", potencia=" + potencia + "]";
    }

    
}
