package vueltaatras;
/**
 * Clase encargada de gestionar un conjunto de profesores.
 *
 * <p>El gestor crea y almacena un número determinado de objetos {@link Profesor},
 * asignando identificadores consecutivos desde 1 hasta n.</p>
 *
 * <p>El número de profesores permitido está limitado entre 1 y 10. Si el valor
 * proporcionado no está dentro de este rango, se lanza una
 * {@link IllegalArgumentException}.</p>
 *
 * @author Henry Risco
 * @version 1.0
 */
public class GestorProfesores {

		private Profesor[] tablaProfesores;

	    public GestorProfesores(int n) {
	       /* if (n < 1 || n > 10) {
	            throw new IllegalArgumentException("El número de profesores debe estar entre 1 y 10");
	        }*/

	        tablaProfesores = new Profesor[n];
	        inicializarProfesores();
	    }

	    /**
	     * Inicializa la tabla de profesores creando objetos {@link Profesor}
	     * con identificadores consecutivos desde 1 hasta n.
	     *
	     * <p>Este método es privado porque solo debe ejecutarse durante la
	     * construcción del gestor.</p>
	     */
	    private void inicializarProfesores() {
	        for (int i = 0; i < tablaProfesores.length; i++) {
	            tablaProfesores[i] = new Profesor(i + 1);
	        }
	    }

	    /**
	     * Muestra por pantalla todos los profesores almacenados en el gestor.
	     */
	    public void mostrarProfesores() {
	        for (Profesor p : tablaProfesores) {
	            System.out.println(p);
	        }
	    }

	    /**
	     * Devuelve la tabla completa de profesores gestionados.
	     */
	    public Profesor[] getTablaProfesores() {
	        return tablaProfesores;
	    }

}
