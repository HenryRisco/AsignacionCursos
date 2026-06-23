package vueltaatras;
/**
 * Clase que representa un curso.
 * 
 * id Identificador único del Curso.
 * aula Un aula asignada.
 * profesor Un profesor responsable.
 * grupo Un grupo de alumnos asociado.
 * 
 * El curso puede crearse únicamente con su identificador, y posteriormente
 * se le pueden asignar el aula, el profesor y el grupo de alumnos mediante
 * los métodos correspondientes.
 * 
 * @author Henry Risco
 * @version 1.0
 * 
 */
public class Curso {
	private int id;
    private Aula aula;
    private Profesor profesor;
    private GrupoAlumnos grupoAlumnos;

    /**
     * Construye un curso con el identificador especificado.
     */
    public Curso(int id) {
        this.id = id;
    }

    /**
     * Devuelve el identificador del curso.
     */
    public int getId() {
        return id;
    }

    /**
     * Devuelve el aula asignada al curso.
     */
    public Aula getAula() {
        return aula;
    }

    /**
     * Asigna un aula al curso.
     */
    public void setAula(Aula aula) {
        this.aula = aula;
    }

    /**
     * Devuelve el profesor asignado al curso.
     */
    public Profesor getProfesor() {
        return profesor;
    }

    /**
     * Asigna un profesor al curso.
     */
    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }  
    
    /**
     * Devuelve el grupo de alumnos asociado al curso.
     */
    public GrupoAlumnos getGrupoAlumnos() { 
    	return grupoAlumnos; 
    } 
    
    /**
     * Asigna un grupo de alumnos al curso.
     */
    public void setGrupoAlumnos(GrupoAlumnos grupoAlumnos) { 
    	this.grupoAlumnos = grupoAlumnos; 
    }
}
