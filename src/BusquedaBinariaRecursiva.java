public class BusquedaBinariaRecursiva {

    // TODO 3: Implementar búsqueda binaria recursiva.
    public ResultadoBusqueda buscar(int[] datos, int objetivo) {

        long inicioTiempo = System.nanoTime();

        int[] contador = { 0 };

        int posicion = buscarRecursivo(
                datos, objetivo, 0, datos.length - 1, contador);

        long tiempoTotal = System.nanoTime() - inicioTiempo;

        return new ResultadoBusqueda(
                posicion, contador[0], tiempoTotal);
    }

    private int buscarRecursivo(
            int[] datos, int objetivo,
            int inicio, int fin, int[] contador) {

        // Caso base: elemento no encontrado.
        if (inicio > fin) {
            return -1;
        }

        int medio = inicio + (fin - inicio) / 2;

        // Contar comparaciones.
        contador[0]++;

        if (datos[medio] == objetivo) {
            return medio;
        }

        if (objetivo < datos[medio]) {
            return buscarRecursivo(
                    datos, objetivo, inicio, medio - 1, contador);
        }

        return buscarRecursivo(
                datos, objetivo, medio + 1, fin, contador);
    }
}
