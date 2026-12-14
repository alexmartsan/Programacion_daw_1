package t643;

public class Alumno extends Persona {
    private int idAlumno;
    private float notaFinal;

    public Alumno() {
    }

    public Alumno(String nombre, String apellidos, int idAlumno, float notaFinal) {
        super(nombre, apellidos);
        this.idAlumno = idAlumno;
        this.notaFinal = notaFinal;
    }

    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public void setNotaFinal(float notaFinal) {
        this.notaFinal = notaFinal;
    }

    public float getNotaFinal() {
        return notaFinal;
    }

    @Override
    public String toString() {
        return "Alumno=" + idAlumno + ", notaFinal=" + notaFinal + ", Nombre=" + getNombre() + ", Apellidos=" + getApellidos();
    }

}
