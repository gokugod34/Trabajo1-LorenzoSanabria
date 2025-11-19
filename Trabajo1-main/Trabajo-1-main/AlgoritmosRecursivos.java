import java.util.ArrayList;

public class AlgoritmosRecursivos {
    public static double calcularPromedioRecursivo(double[] notas, int indice) {
        if (notas == null || notas.length == 0) return 0.0;
        if (indice == 0) return notas[0] / notas.length;
        return (notas[indice] / notas.length) + calcularPromedioRecursivo(notas, indice - 1);
    }

    public static int contarEstudiantesPorCarreraRec(ArrayList<Estudiante> estudiantes, String carrera, int indice) {
        if (estudiantes == null || estudiantes.size() == 0) return 0;
        if (indice >= estudiantes.size()) return 0;
        int esEsta = estudiantes.get(indice).getCarrera().equalsIgnoreCase(carrera) ? 1 : 0;
        return esEsta + contarEstudiantesPorCarreraRec(estudiantes, carrera, indice + 1);
    }

    public static Estudiante buscarEstudiantePorDocumentoRec(ArrayList<Estudiante> estudiantes, String documento, int indice) {
        if (estudiantes == null || estudiantes.size() == 0) return null;
        if (indice >= estudiantes.size()) return null;
        if (estudiantes.get(indice).getDocumento().equalsIgnoreCase(documento)) return estudiantes.get(indice);
        return buscarEstudiantePorDocumentoRec(estudiantes, documento, indice + 1);
    }
}
