package vueltaatras;

import java.util.ArrayList;
import java.util.List;

/**
 /**
 * Clase encargada de realizar la asignación de aulas a cursos mediante
 * un algoritmo de vuelta atrás (backtracking).
 *
 * <p>El objetivo es asignar a cada curso un aula cuya capacidad sea suficiente
 * para el número de alumnos del grupo asociado. Además, cada aula solo puede
 * ser utilizada una vez.</p>
 * 
 * @author Henry Risco
 * @version 2.0
 */
public class AsignarAulaCurso {
    
    // Atributos
    private final Aula[] aulas;
    private final Curso[] cursos;
    private final boolean traza;
    private final boolean[] aulaUsada;
    private List<Integer>[] aulasValidasPorCurso;
    private int[] asignacionAulas;
    
    /**
     * Constructor principal.
     * @param aulas Array de aulas disponibles
     * @param cursos Array de cursos a asignar
     * @param traza Indica si se muestra información de depuración
     */
    @SuppressWarnings("unchecked")
    public AsignarAulaCurso(Aula[] aulas, Curso[] cursos, boolean traza) {
        this.aulas = aulas;
        this.cursos = cursos;
        this.traza = traza;
        this.aulaUsada = new boolean[aulas.length];
        this.asignacionAulas = new int[cursos.length];
        this.aulasValidasPorCurso = new List[cursos.length];
        
        // Inicializar las listas
        for (int i = 0; i < cursos.length; i++) {
            aulasValidasPorCurso[i] = new ArrayList<>();
        }
    }
    
    /**
     * Precalcula qué aulas son válidas para cada curso según su capacidad.
     * 
     * Una aula es válida si su capacidad >= número de alumnos del curso.
     * 
     * * <p>Este paso reduce significativamente el número de combinaciones que el
     * algoritmo de backtracking debe explorar.</p>
     */
    private void precalcularAulasValidas() {
        for (int i = 0; i < cursos.length; i++) {
            int alumnosNecesarios = cursos[i].getGrupoAlumnos().getCantidad();
            
            for (int j = 0; j < aulas.length; j++) {
                if (aulas[j].getCapacidad() >= alumnosNecesarios) {
                    aulasValidasPorCurso[i].add(j);
                    
                    if (traza) {
                        System.out.println("Curso " + cursos[i].getId() + 
                                         " puede usar aula " + aulas[j].getId() +
                                         " (capacidad: " + aulas[j].getCapacidad() + 
                                         " ≥ " + alumnosNecesarios + ")");
                    }
                }
            }
        }
    }
    
    /**
     * Método principal que resuelve la asignación de aulas a cursos.
     * @return true si se encontró una solución, false en caso contrario
     */
    public boolean resolver() {
        // Precalcular aulas válidas
        precalcularAulasValidas();
        
        // Inicializar asignaciones
        for (int i = 0; i < cursos.length; i++) {
            asignacionAulas[i] = -1;
        }
        
        // Iniciar backtracking
        return backtracking(0);
    }
    
    /**
     * Algoritmo recursivo de vuelta atrás que intenta asignar un aula válida
     * al curso indicado por el índice.
     *
     * <p>Para cada curso se prueban todas las aulas válidas que aún no hayan sido
     * utilizadas. Si una asignación parcial no conduce a una solución completa,
     * se deshace (backtracking) y se prueba otra opción.</p>
     * 
     * @param indiceCurso Índice del curso actual a asignar
     * @return true si se encontró solución desde este punto
     */
    private boolean backtracking(int indiceCurso) {
        // Caso base: todos los cursos asignados
        if (indiceCurso >= cursos.length) {
            return true;
        }
        
        Curso cursoActual = cursos[indiceCurso];
        
        if (traza) {
            System.out.println("Asignando curso " + cursoActual.getId() + 
                             " (alumnos: " + cursoActual.getGrupoAlumnos().getCantidad() + ")");
        }
        
        // Probar cada aula válida para este curso
        for (int indiceAula : aulasValidasPorCurso[indiceCurso]) {
            // Verificar si el aula ya está usada
            if (!aulaUsada[indiceAula]) {
                // Asignar aula
                aulaUsada[indiceAula] = true;
                asignacionAulas[indiceCurso] = indiceAula;
                
                if (traza) {
                    System.out.println("  Curso " + cursoActual.getId() + 
                                     " -> Aula " + aulas[indiceAula].getId());
                }
                
                // Llamada recursiva
                if (backtracking(indiceCurso + 1)) {
                    return true;
                }
                
                // Backtracking: deshacer asignación
                if (traza) {
                    System.out.println("  Deshaciendo asignación del curso " + cursoActual.getId());
                }
                aulaUsada[indiceAula] = false;
                asignacionAulas[indiceCurso] = -1;
            }
        }
        
        return false; // No se encontró aula válida para este curso
    }
    
    /**
     * Obtiene la asignación de aulas para cada curso.
     * 
     * @return Array con el índice del aula asignada (-1 si no asignado)
     */
    public int[] getAsignacion() {
        return asignacionAulas;
    }
    
    /**
     * Aplica la asignación a los objetos Curso.
     */
    public void aplicarAsignacion() {
        for (int i = 0; i < cursos.length; i++) {
            if (asignacionAulas[i] != -1) {
                cursos[i].setAula(aulas[asignacionAulas[i]]);
            }
        }
    }
    
    public boolean haySolucion() {
        for (int i = 0; i < asignacionAulas.length; i++) {
            if (asignacionAulas[i] == -1) return false;
        }
        return true;
    }
    
    /**
     * Muestra la asignación por consola.
     */
    public void mostrarAsignacion() {
        System.out.println("\n=== ASIGNACIÓN DE AULAS ===");
        for (int i = 0; i < cursos.length; i++) {
            if (asignacionAulas[i] != -1) {
                System.out.println("Curso " + cursos[i].getId() + 
                                 " (grupo de " + cursos[i].getGrupoAlumnos().getCantidad() + " alumnos)" +
                                 " -> Aula " + aulas[asignacionAulas[i]].getId() +
                                 " (tipo " + aulas[asignacionAulas[i]].getTipo() + 
                                 ", capacidad " + aulas[asignacionAulas[i]].getCapacidad() + ")");
            } else {
                System.out.println("Curso " + cursos[i].getId() + " -> SIN AULA ASIGNADA");
            }
        }
    }
}