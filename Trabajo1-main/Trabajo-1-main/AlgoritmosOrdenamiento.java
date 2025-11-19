import java.util.ArrayList;

public class AlgoritmosOrdenamiento {
    public static void bubbleSortPorApellido(ArrayList<Estudiante> lista) {
        int n = lista.size();
        if (n <= 1) return;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                String a = lista.get(j).getApellido();
                String b = lista.get(j + 1).getApellido();
                if (a.compareToIgnoreCase(b) > 0) {
                    Estudiante tmp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, tmp);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    public static Estudiante busquedaBinariaPorApellido(ArrayList<Estudiante> lista, String apellido) {
        int low = 0;
        int high = lista.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = lista.get(mid).getApellido().compareToIgnoreCase(apellido);
            if (cmp == 0) return lista.get(mid);
            else if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return null;
    }
}
