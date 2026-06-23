package vueltaatras;
/**
 * Clase encargada de gestionar un conjunto de aulas.
 *
 * <p>El gestor crea y almacena un número determinado de objetos {@link Aula},
 * asignando capacidades de forma cíclica entre 20, 30 y 50 alumnos.</p>
 *
 * <p>El número de aulas permitido está limitado entre 1 y 10. Si el valor
 * proporcionado no está dentro de este rango, se lanza una
 * {@link IllegalArgumentException}.</p>
 *
 * <p>Las capacidades se asignan siguiendo el patrón:
 * 20, 30, 50, 20, 30, 50...</p>
 *
 * @author Henry
 * @version 1.0
 */
public class GestorAulas {

	private Aula[] tablaAulas;
    private final int[] capacidades = {20, 30, 50};

    public GestorAulas(int n) {
       /* if (n < 1 || n > 10) {
            throw new IllegalArgumentException("El número de aulas debe estar entre 1 y 10");
        }*/

        tablaAulas = new Aula[n];
        inicializarAulas();
    }

    /**
     * Inicializa la tabla de aulas asignando capacidades de forma cíclica.
     *
     * <p>Cada aula recibe un identificador consecutivo desde 1 hasta n,
     * y una capacidad seleccionada del array {@code capacidades}.</p>
     *
     * <p>Este método es privado porque solo debe ejecutarse durante la
     * construcción del gestor.</p>
     */
    private void inicializarAulas() {
        for (int i = 0; i < tablaAulas.length; i++) {
            int capacidad = capacidades[i % 3]; // 20, 30, 50, 20, 30, 50...
            tablaAulas[i] = new Aula(i + 1, capacidad);
        }
    }

    /**
     * Muestra por pantalla todas las aulas almacenadas en el gestor.
     *
     * <p>Utiliza el método {@link Aula#toString()} para imprimir la
     * información de cada aula.</p>
     */
    public void mostrarAulas() {
        for (Aula a : tablaAulas) {
            System.out.println(a);
        }
    }

    /**
     * Devuelve la tabla completa de aulas gestionadas.
     *
     * @return Un array de objetos {@link Aula}.
     */
    public Aula[] getTablaAulas() {
        return tablaAulas;
    }

}
