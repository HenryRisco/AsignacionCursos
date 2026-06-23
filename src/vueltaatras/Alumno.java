package vueltaatras;

/**
 * Clase que representa un alumno
 * 
 * id Identificador único del alumno
 * 
 * @author Henry Risco
 * @version 1.0
 * 
 */
public class Alumno {

    private int id;

    /**
     * Construye un nuevo alumno con los datos especificados
     * 
     * @param id
     */
    public Alumno(int id) {
        this.id = id;
    }

    /**
     * Devuelve el identificador de alumno
     * 
     *@return id
     */
    public int getId() {
        return id;
    }

    /**
     * Construye un nuevo alumno con los datos especificados
     *  
     */
    @Override
    public String toString() {
        return "Alumno " + id;
    }
}
