import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        Persona p1 = new Persona("Ana", "Gomez", 45, "DNI123");
        Estudiante e1 = new Estudiante("Lucas", "Perez", 20, "DNI201", "Ingenieria", 8.5,
                new String[] {"Matematica", "Programacion"});
        Estudiante e2 = new Estudiante("Mariana", "Alvarez", 22, "DNI202", "Medicina", 9.1,
                new String[] {"Biologia", "Quimica"});
        Estudiante e3 = new Estudiante("Sergio", "Lopez", 21, "DNI203", "Ingenieria", 7.2,
                new String[] {"Fisica", "Programacion"});
        Estudiante e4 = new Estudiante("Pedro", "Garcia", 23, "DNI204", "Arquitectura", 8.0,
                new String[] {"Dibujo", "Historia del Arte"});
        Estudiante e5 = new Estudiante("Carla", "Molina", 19, "DNI205", "Medicina", 9.4,
                new String[] {"Anatomia", "Bioquimica"});

        Profesor prof1 = new Profesor("Dr. Raul", "Sanchez", 52, "DNI900", "Fisiologia", 25,
                new String[] {"Anatomia", "Fisiologia"});

        Universidad uni = new Universidad("Universidad Ejemplo");
        uni.agregarMiembro(p1);
        uni.agregarMiembro(e1);
        uni.agregarMiembro(e2);
        uni.agregarMiembro(e3);
        uni.agregarMiembro(e4);
        uni.agregarMiembro(e5);
        uni.agregarMiembro(prof1);

        System.out.println("---- Miembros de la universidad ----");
        uni.mostrarMiembros();

        System.out.println("\n---- Descripciones (polimorfismo) ----");
        for (Persona miembro : uni.getMiembros()) {
            System.out.println(miembro.describir());
        }

        double[] notasEjemplo = {8.5, 9.0, 7.0, 10.0};
        double promedioRec = AlgoritmosRecursivos.calcularPromedioRecursivo(notasEjemplo, notasEjemplo.length - 1);
        System.out.printf("\nPromedio recursivo = %.2f\n", promedioRec);

        int cantidadMedicina = AlgoritmosRecursivos.contarEstudiantesPorCarreraRec(uni.getEstudiantes(), "Medicina", 0);
        System.out.printf("\nCantidad en Medicina (recursivo): %d\n", cantidadMedicina);

        Estudiante encontrado = AlgoritmosRecursivos.buscarEstudiantePorDocumentoRec(uni.getEstudiantes(), "DNI203", 0);
        System.out.println("\nBusqueda recursiva por documento DNI203:");
        System.out.println(encontrado != null ? encontrado : "No encontrado");

        System.out.println("\n---- Estudiantes antes de ordenar ----");
        imprimirEstudiantes(uni.getEstudiantes());
        AlgoritmosOrdenamiento.bubbleSortPorApellido(uni.getEstudiantes());
        System.out.println("\n---- Estudiantes despues de ordenar por apellido (ASC) ----");
        imprimirEstudiantes(uni.getEstudiantes());

        Estudiante resBusqueda = AlgoritmosOrdenamiento.busquedaBinariaPorApellido(uni.getEstudiantes(), "Lopez");
        System.out.println("\nBusqueda binaria por apellido 'Lopez':");
        System.out.println(resBusqueda != null ? resBusqueda : "No encontrado");

        System.out.println("\n---- Ordenar por promedio (DESC) ----");
        ArrayList<Estudiante> copia = new ArrayList<>(uni.getEstudiantes());
        Collections.sort(copia, Comparator.comparingDouble(Estudiante::getPromedio).reversed());
        imprimirEstudiantes(copia);

        System.out.println("\n---- Fin de la ejecucion ----");
    }

    private static void imprimirEstudiantes(ArrayList<Estudiante> lista) {
        for (Estudiante e : lista) {
            System.out.println(e.simpleString());
        }
    }
}
