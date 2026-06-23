package vueltaatras;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de realizar la asignación de profesores a cursos mediante backtracking.
 * 
 * <p>El objetivo es asignar a cada curso un profesor distinto, garantizando
 * que ningún profesor imparta más de un curso. En esta versión básica del
 * algoritmo, todos los profesores son válidos para todos los cursos, aunque
 * el diseño permite incorporar restricciones adicionales (especialidades,
 * compatibilidad, disponibilidad, etc.).</p>
 * 
 * @author Henry Risco
 * @version 2.0
 */
public class AsignarProfesorCurso {
    
    // Atributos
    private final Profesor[] profesores;
    private final Curso[] cursos;
    private final boolean traza;
    private final boolean[] profesorUsado;
    private List<Integer>[] profesoresValidosPorCurso;
    private int[] asignacionProfesores;
    
    /**
     * Constructor principal.
     * @param profesores Array de profesores disponibles
     * @param cursos Array de cursos a asignar
     * @param traza Indica si se muestra información de depuración
     */
    @SuppressWarnings("unchecked")
    public AsignarProfesorCurso(Profesor[] profesores, Curso[] cursos, boolean traza) {
        this.profesores = profesores;
        this.cursos = cursos;
        this.traza = traza;
        this.profesorUsado = new boolean[profesores.length];
        this.asignacionProfesores = new int[cursos.length];
        this.profesoresValidosPorCurso = new List[cursos.length];
        
        // Inicializar las listas
        for (int i = 0; i < cursos.length; i++) {
            profesoresValidosPorCurso[i] = new ArrayList<>();
        }
    }
    
    /**
     * Precalcula qué profesores son válidos para cada curso.
     * En esta versión básica, todos los profesores son válidos para todos los cursos.
     * Puedes modificar este método si hay restricciones específicas (ej: especialidad del profesor).
     */
    private void precalcularProfesoresValidos() {
        for (int i = 0; i < cursos.length; i++) {
            for (int j = 0; j < profesores.length; j++) {
                profesoresValidosPorCurso[i].add(j);
                
                if (traza) {
                    System.out.println("Curso " + cursos[i].getId() + 
                                     " puede ser asignado al profesor " + profesores[j].getId());
                }
            }
        }
    }
    
    /**
     * Método principal que resuelve la asignación de profesores a cursos.
     * @return true si se encontró una solución, false en caso contrario
     */
    public boolean resolver() {
        // Precalcular profesores válidos
        precalcularProfesoresValidos();
        
        // Inicializar asignaciones
        for (int i = 0; i < cursos.length; i++) {
        	asignacionProfesores[i] = -1;
        }
        
        // Iniciar backtracking
        return backtracking(0);
    }
    
    /**
     * Algoritmo de backtracking para asignar profesores a cursos.
     * 
     * <p>Para cada curso se prueban todos los profesores válidos que aún no hayan
     * sido utilizados. Si una asignación parcial no conduce a una solución completa,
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
            System.out.println("Asignando profesor al curso " + cursoActual.getId());
        }
        
        // Probar cada profesor válido para este curso
        for (int indiceProfesor : profesoresValidosPorCurso[indiceCurso]) {
            // Verificar si el profesor ya está asignado a otro curso
            if (!profesorUsado[indiceProfesor]) {
                // Asignar profesor
                profesorUsado[indiceProfesor] = true;
                asignacionProfesores[indiceCurso] = indiceProfesor;
                
                if (traza) {
                    System.out.println("  Curso " + cursoActual.getId() + 
                                     " -> Profesor " + profesores[indiceProfesor].getId());
                }
                
                // Llamada recursiva para el siguiente curso
                if (backtracking(indiceCurso + 1)) {
                    return true;
                }
                
                // Backtracking: deshacer asignación
                if (traza) {
                    System.out.println("Deshaciendo asignación del profesor para curso " + cursoActual.getId());
                }
                profesorUsado[indiceProfesor] = false;
                asignacionProfesores[indiceCurso] = -1;
            }
        }
        
        return false; // No se encontró profesor válido para este curso
    }
    
    /**
     * Obtiene la asignación de profesores para cada curso.
     * 
     * @return Array con el índice del profesor asignado (-1 si no asignado)
     */
    public int[] getAsignacion() {
        return asignacionProfesores;
    }
    
    /**
     * Aplica la asignación a los objetos Curso.
     */
    public void aplicarAsignacion() {
        for (int i = 0; i < cursos.length; i++) {
            if (asignacionProfesores[i] != -1) {
                cursos[i].setProfesor(profesores[asignacionProfesores[i]]);
            }
        }
    }
    
    /**
     * Indica si existe una solución completa para la asignación de profesores.
     */
    public boolean haySolucion() {
        for (int i = 0; i < asignacionProfesores.length; i++) {
            if (asignacionProfesores[i] == -1) return false;
        }
        return true;
    }
    
    /**
     * Muestra la asignación por consola.
     */
    public void mostrarAsignacion() {
        System.out.println("\n=== ASIGNACIÓN DE PROFESORES ===");
        for (int i = 0; i < cursos.length; i++) {
            if (asignacionProfesores[i] != -1) {
                System.out.println("Curso " + cursos[i].getId() + 
                                 " -> Profesor " + profesores[asignacionProfesores[i]].getId());
            } else {
                System.out.println("Curso " + cursos[i].getId() + " -> SIN PROFESOR ASIGNADO");
            }
        }
    }
}