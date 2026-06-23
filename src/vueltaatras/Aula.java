package vueltaatras;

/**
 * Representa un aula disponible para impartir cursos.
 *
 * Cada aula tiene:
 * 
 * Un identificador único.
 * Un tipo (A, B o C).
 * Una capacidad máxima de alumnos.
 *
 * La capacidad se utiliza para validar si un curso puede impartirse
 * en un aula determinada.
 *
 * @author Henry Risco
 * @version 1.0
 */
public class Aula {

    /** Identificador único del aula */
    private int id;

    /** Capacidad máxima de alumnos */
    private int capacidad;
    
    /** Tipo de aula (A, B o C) */
    private String tipo;

    

    /**
     * Constructor principal.
     *
     * @param id         identificador del aula
     * @param tipo       tipo de aula (A, B o C)
     * @param capacidad  número máximo de alumnos permitidos
     */
    public Aula(int id, int capacidad, String tipo) {
        this.id = id;
        this.capacidad = capacidad;
        this.tipo = tipo;
    }

    public Aula(int id, int capacidad) {
    	this.id = id;
        this.capacidad = capacidad;
	}

	/**
     * Obtiene el identificador del aula.
     *
     * @return id del aula
     */
    public int getId() {
        return id;
    }

    /**
     * Obtiene la capacidad máxima del aula.
     *
     * @return capacidad del aula
     */
    public int getCapacidad() {
        return capacidad;
    }
    
    /**
     * Obtiene el tipo del aula.
     *
     * @return tipo del aula (A, B o C)
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Devuelve una representación textual del aula, incluyendo su id
     * y su identificador textual.
     *
     * @return Cadena con la información del curso.
     */
    @Override
    public String toString() {
        return "Aula{id=" + id + "', capacidad=" + capacidad + "}";
    }
    
    
}
