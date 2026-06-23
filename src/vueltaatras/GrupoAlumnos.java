package vueltaatras;

import java.util.ArrayList;
import java.util.List;

/**
 * Representación un grupo de alumnos dentro del sistema de asignación.
 *
 * El grupo permite agregar alumnos siempre que no se supere el límite
 * establecido. Si se intenta añadir un alumno cuando el grupo ya está lleno,
 * se muestra un mensaje de error y la operación no se realiza.
 *
 * @author Henry Risco
 * @version 1.0
 */
public class GrupoAlumnos {

    private List<Alumno> alumnos;
    private int maxAlumnos;

    /**
     * Construye un grupo de alumnos con un límite máximo especificado.
     */
    public GrupoAlumnos(int maxAlumnos) {
    	this.maxAlumnos = maxAlumnos; 
    	this.alumnos = new ArrayList<>();
    }

    /**
     * Intenta agregar un alumno al grupo.
     *
     * Si el grupo ya alcanzó el número máximo permitido de alumnos,
     * se muestra un mensaje de error y no se añade el alumno.
     * 
     * @param alumno Alumno que se desea agregar al grupo.
     * @return true si el alumno se añadió correctamente;
     *         false si el grupo ya está lleno.
     *         
     */
    public boolean agregarAlumno(Alumno alumno) { 
    	if (alumnos.size() >= maxAlumnos) { 
    		System.out.println("ERROR: El grupo ya tiene el máximo permitido de " + maxAlumnos + " alumnos."); 
    		return false; 
    		} 
    	alumnos.add(alumno); 
    	return true; 
    }
    
    /**
     * Devuelve la cantidad actual de alumnos en el grupo.
     * 
     * @return Número de alumnos actualmente en el grupo
     */
    public int getCantidad() { 
    	return alumnos.size(); 
    } 
    
    /**
     * Devuelve el número máximo permitido de alumnos en el grupo.
     *
     * @return Límite máximo de alumnos.
     */
    public int getMaxAlumnos() { 
    	return maxAlumnos; 
   	} 
    
    /**
     * Devuelve la lista completa de alumnos del grupo.
     *
     * @return Lista de alumnos del grupo.
     */
    public List<Alumno> getAlumnos() { 
    	return alumnos; 
    }
}
