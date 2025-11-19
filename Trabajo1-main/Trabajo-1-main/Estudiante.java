public class Estudiante extends Persona {
    private String carrera;
    private double promedio;
    private String[] materias;

    public Estudiante(String nombre, String apellido, int edad, String documento,
                      String carrera, double promedio, String[] materias) {
        super(nombre, apellido, edad, documento);
        this.carrera = carrera;
        this.promedio = promedio;
        this.materias = materias != null ? materias.clone() : new String[0];
    }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
    public double getPromedio() { return promedio; }
    public void setPromedio(double promedio) { this.promedio = promedio; }
    public String[] getMaterias() { return materias.clone(); }
    public void setMaterias(String[] materias) { this.materias = materias.clone(); }

    @Override
    public String describir() {
        return String.format("Estudiante: %s %s, carrera: %s, promedio: %.2f, doc: %s",
                getNombre(), getApellido(), carrera, promedio, getDocumento());
    }

    public String simpleString() {
        return String.format("%s %s - %s - Prom: %.2f (doc:%s)",
                getNombre(), getApellido(), carrera, promedio, getDocumento());
    }
}
