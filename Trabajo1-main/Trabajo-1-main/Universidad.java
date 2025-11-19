import java.util.ArrayList;

public class Universidad {
    private String nombre;
    private ArrayList<Persona> miembros;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.miembros = new ArrayList<>();
    }

    public void agregarMiembro(Persona p) { miembros.add(p); }
    public ArrayList<Persona> getMiembros() { return miembros; }

    public ArrayList<Estudiante> getEstudiantes() {
        ArrayList<Estudiante> est = new ArrayList<>();
        for (Persona p : miembros) {
            if (p instanceof Estudiante) est.add((Estudiante) p);
        }
        return est;
    }

    public void mostrarMiembros() {
        for (Persona p : miembros) System.out.println(p);
    }
}
