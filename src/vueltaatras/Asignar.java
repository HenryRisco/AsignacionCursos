package vueltaatras;

/**
 * Clase encargada de gestionar la asignación completa de cursos a aulas y profesores
 * mediante un algoritmo de vuelta atrás (backtracking).
 *
 * <p>El proceso de asignación se divide en dos fases independientes:</p>
 *
 * <ul>
 *   <li><b>Asignación de aulas</b>: cada curso debe recibir un aula cuya capacidad
 *       sea suficiente y ninguna aula puede asignarse a más de un curso.</li>
 *
 *   <li><b>Asignación de profesores</b>: cada curso debe recibir un profesor distinto
 *       y ningún profesor puede impartir más de un curso.</li>
 * </ul>
 *
 * @author Henry Risco
 * @version 2.0
 */
public class Asignar {

    private final Aula[] aulas;
    private final Profesor[] profesores;
    private final Curso[] cursos;
    private final boolean traza;
    
    private AsignarAulaCurso asignadorAulas;
    private AsignarProfesorCurso asignadorProfesores;

    private boolean solucionAulas;
    private boolean solucionProfesores;

    /**
     * Constructor principal.
     *
     * @param aulas       array de aulas disponibles
     * @param profesores  array de profesores disponibles
     * @param cursos      array de cursos que deben recibir aula y profesor
     * @param traza       si es true, muestra información de depuración
     */
    public Asignar(Aula[] aulas, Profesor[] profesores, Curso[] cursos, boolean traza) {
        this.aulas = aulas;
        this.profesores = profesores;
        this.cursos = cursos;
        this.traza = traza;
    }
        
    /**
     * Ejecuta el proceso completo de asignación de aulas y profesores.
     *
     * <p>El método realiza dos fases consecutivas:</p>
     */
    public boolean resolver() {

    	//System.out.println("\n=== INICIANDO ASIGNACIÓN DE AULAS ===");
        asignadorAulas = new AsignarAulaCurso(aulas, cursos, traza);
        solucionAulas = asignadorAulas.resolver();
        
        if (solucionAulas) {
            asignadorAulas.aplicarAsignacion();
            //System.out.println("Asignación de aulas completada");
        } else {
            System.out.println("No se pudo asignar todas las aulas");
            return false;
        }
        
        //System.out.println("\n=== INICIANDO ASIGNACIÓN DE PROFESORES ===");
        asignadorProfesores = new AsignarProfesorCurso(profesores, cursos, traza);
        solucionProfesores = asignadorProfesores.resolver();
        
        if (solucionProfesores) {
            asignadorProfesores.aplicarAsignacion();
            //System.out.println("Asignación de profesores completada");
        } else {
            //System.out.println("No se pudo asignar todos los profesores");
            return false;
        }
        
        return true;
    }

    /**
     * Ejecuta únicamente la fase de asignación de profesores.
     *
     * <p>Este método es útil cuando las aulas ya han sido asignadas previamente
     * o cuando se desea comprobar si existe una asignación válida de profesores
     * sin repetir el proceso completo.</p>
     */
    public boolean resolverSoloProfesores() {
        asignadorProfesores = new AsignarProfesorCurso(profesores, cursos, traza);
        solucionProfesores = asignadorProfesores.resolver();
        if (solucionProfesores) {
            asignadorProfesores.aplicarAsignacion();
        }
        return solucionProfesores;
    }
    
    /**
     * Indica si la fase de asignación de aulas encontró una solución válida.
     */
    public boolean haySolucionAulas() {
        return solucionAulas;
    }
    
    /**
     * Indica si la fase de asignación de profesores encontró una solución válida.
     */
    public boolean haySolucionProfesores() {
        return solucionProfesores;
    }
    
    /**
     * Muestra por consola el resultado final de la asignación.
     *
     * <p>El método distingue entre tres situaciones:</p>
     *
     * <ul>
     *   <li>Asignación completa (aulas y profesores).</li>
     *   <li>Solo aulas asignadas.</li>
     *   <li>Solo profesores asignados.</li>
     *   <li>Ninguna asignación válida.</li>
     * </ul>
     *
     * <p>En caso de solución completa, se muestra para cada curso:
     * su aula asignada, su capacidad y el profesor correspondiente.</p>
     */
    public void mostrarResultados() {
        System.out.println("\n=== RESULTADO FINAL ===");
        if (solucionAulas && solucionProfesores) {
            for (Curso c : cursos) {
                System.out.println("Curso " + c.getId() + 
                                 " -> Aula " + c.getAula().getTipo() + 
                                 " (cap. " + c.getAula().getCapacidad() + ")" +
                                 " -> Profesor " + c.getProfesor().getId());
            }
        } else if (solucionAulas) {
            System.out.println("Solo se logró asignar aulas:");
            for (Curso c : cursos) {
                if (c.getAula() != null) {
                    System.out.println("Curso " + c.getId() + " -> Aula " + c.getAula().getTipo());
                } else {
                    System.out.println("Curso " + c.getId() + " -> SIN AULA");
                }
            }
        } else if (solucionProfesores) {
            System.out.println("Solo se logró asignar profesores:");
            for (Curso c : cursos) {
                if (c.getProfesor() != null) {
                    System.out.println("Curso " + c.getId() + " -> Profesor " + c.getProfesor().getId());
                } else {
                    System.out.println("Curso " + c.getId() + " -> SIN PROFESOR");
                }
            }
        } else {
            System.out.println("No se logró ninguna asignación");
        }
    }
    
}
