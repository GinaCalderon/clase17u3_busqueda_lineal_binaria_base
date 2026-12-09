import java.util.Locale;

public class MedidorTiempos {

    // TODO 4a: Generar un arreglo de números pares ordenados.
    public int[] generarArregloOrdenado(int tamanio) {
        int[] datos = new int[tamanio];

        for (int i = 0; i < tamanio; i++) {
            datos[i] = i * 2;
        }

        return datos;
    }

    // TODO 4b: Ejecutar los tres algoritmos y mostrar sus resultados.
    public void ejecutarComparativa(
            int tamanio,
            int objetivo,
            BusquedaLineal lineal,
            BusquedaBinariaIterativa binIter,
            BusquedaBinariaRecursiva binRec) {

        int[] datos = generarArregloOrdenado(tamanio);

        System.out.println(
                "Comparativa para n=" + tamanio + ", objetivo=" + objetivo);

        imprimirResultado(
                "  Lineal          ",
                lineal.buscar(datos, objetivo));

        imprimirResultado(
                "  Binaria Iter.   ",
                binIter.buscar(datos, objetivo));

        imprimirResultado(
                "  Binaria Rec.    ",
                binRec.buscar(datos, objetivo));
    }

    public static void imprimirResultado(
            String nombre, ResultadoBusqueda res) {

        System.out.println(
                nombre
                        + " | indice=" + res.getIndice()
                        + " | comparaciones=" + res.getComparaciones()
                        + " | tiempo=" + String.format(
                                Locale.US, "%.4f ms", res.getTiempoMilis()));
    }
}
