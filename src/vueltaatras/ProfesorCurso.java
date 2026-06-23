package vueltaatras;
/**
 * Clase que implementa un algoritmo de asignación de profesores a cursos
 * mediante la técnica de vuelta atrás (backtracking). El objetivo es encontrar
 * una asignación válida en la que cada curso reciba un profesor adecuado y
 * ningún profesor sea asignado más de una vez.
 *
 * <p>La clase recibe un conjunto de profesores y cursos, y trata de construir
 * una solución completa asignando profesores a cursos de forma recursiva.
 * Si se encuentra una solución válida, se muestra por pantalla; en caso
 * contrario, se informa de que no existe ninguna asignación posible.</p>
 */
public class ProfesorCurso {

	private int n;                       // número de cursos
    private Curso[] escuela;             // solución parcial
    private boolean[] asigProfe;          // aulas ya usadas
    private boolean exito;               // indica si se encontró solución

    private Profesor[] profesores;
    private Curso[] cursos;
    
    /**
     * Construye un objeto encargado de resolver la asignación de profesores
     * a cursos mediante vuelta atrás.
     */
    public ProfesorCurso(Profesor[] profesores, Curso[] cursos) {
		this.profesores = profesores;
        this.cursos = cursos;

        this.n = cursos.length;
        this.escuela = new Curso[n];
        this.asigProfe = new boolean[n];
        //this.asigProf = new boolean[n];
        this.exito = false;
	}
	
    /**
     * Inicia el proceso de búsqueda de una asignación válida de profesores
     * a cursos. Si se encuentra una solución, se muestra por pantalla; si no,
     * se informa de que no existe ninguna asignación posible.
     */
	public void resolver() {
        Escuela(0);
        if (!exito) {
            System.out.println("No existe ninguna asignación válida.");
        }
    }

	/**
     * Aplica el algoritmo de vuelta atrás (backtracking) para asignar profesores
     * a los cursos de forma que cada curso reciba un profesor válido y ningún
     * profesor sea asignado más de una vez.
     */
	private void Escuela(int k) {
	    int profesor = 0;

	    while (profesor < n && !exito) {

	        if (!asigProfe[profesor] && valida(profesores[profesor], cursos[k])) {

	            // Asignar
	            escuela[k] = new Curso(cursos[k].getId());
	            escuela[k].setProfesor(profesores[profesor]);
	            escuela[k].setGrupoAlumnos(cursos[k].getGrupoAlumnos());

	            //asigCurso[k] = true;      // si aula depende de k
	            asigProfe[profesor] = true;

	            if (k == n - 1) {
	                presentarSolucion();
	                exito = true;
	            } else {
	                Escuela(k + 1);
	            }

	            // Deshacer asignación
	            //asigCurso[k] = false;
	            asigProfe[profesor] = false;
	        }

	        profesor++;
	    }
	}

	/**
     * Comprueba si un profesor es válido para impartir un curso concreto.
     * En este caso, la validación se basa en que el identificador del profesor
     * sea mayor o igual que la cantidad de alumnos del curso.
     */
	private boolean valida(Profesor profesor, Curso curso) {
        return profesor.getId() >= curso.getGrupoAlumnos().getCantidad();
    }
	
	/**
     * Muestra por pantalla la solución encontrada por el algoritmo de
     * vuelta atrás. Para cada curso asignado, se imprime su identificador,
     * el aula correspondiente, su capacidad y el profesor asignado.
     */
	private void presentarSolucion() {
        System.out.println("SOLUCIÓN ENCONTRADA:");
        for (int i = 0; i < n; i++) {
            System.out.println(
                "Curso " + escuela[i].getId() +
                " → Aula " + escuela[i].getAula().getId() +
                " (capacidad " + escuela[i].getAula().getCapacidad() + ")" +
                " | Profesor: " + escuela[i].getProfesor()
            );
        }
    }

}
