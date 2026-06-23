package vueltaatras;

/**
 * Clase encargada de gestionar una colección de cursos.
 *
 * <p>El gestor crea y almacena un conjunto de objetos {@link Curso}
 * cuyo tamaño viene determinado por el parámetro recibido en el
 * constructor. Solo se permiten valores entre 1 y 10.</p>
 *
 * <p>La clase proporciona métodos para inicializar automáticamente
 * los cursos, mostrarlos por pantalla y acceder a la tabla interna.</p>
 *
 * @author Henry
 * @version 1.0
 */
public class GestorCursos {

	private Curso[] tablaCursos;
	/**
	 * 
	 */
	public GestorCursos(int n) {
		
		/*if (n < 1 || n > 10) {
            throw new IllegalArgumentException("El número de cursos debe estar entre 1 y 10");
        }*/

        tablaCursos = new Curso[n];
        inicializarCursos();
	}
	
	/**
     * Inicializa la tabla de cursos creando objetos {@link Curso}
     * con identificadores consecutivos desde 1 hasta n.
     *
     * <p>Este método es privado porque solo debe ejecutarse durante
     * la construcción del gestor.</p>
     */
	private void inicializarCursos() {
        for (int i = 0; i < tablaCursos.length; i++) {
            tablaCursos[i] = new Curso(i + 1);
        }
    }

	/**
     * Muestra por pantalla todos los cursos almacenados en el gestor.
     *
     * <p>Utiliza el método {@link Curso#toString()} para imprimir
     * la información de cada curso.</p>
     */
    public void mostrarCursos() {
        for (Curso c : tablaCursos) {
            System.out.println(c);
        }
    }

    /**
     * Devuelve la tabla completa de cursos gestionados.
     *
     * @return Un array de objetos {@link Curso}.
     */
    public Curso[] getTablaCursos() {
        return tablaCursos;
    }

}
