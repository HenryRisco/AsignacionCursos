package vueltaatras;
/**
 * Clase que representa un profesor.
 *
 * id Identificador único del profesor.
 * 
 * @author Henry Risco
 * @version 1.0
 * 
 */
public class Profesor {

    private int id;
    
    /**
     * Construye un nuevo profesor con los datos especificados.
     */
    public Profesor(int id) {
        this.id = id;
    }

    /**
     * Devuelve el identificador del profesor.
     * 
     * @return id
     * 
     */
    public int getId() {
        return id;
    }

    /**
     * Modifica el identificador del profesor.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Devuelve una representación textual del profesor.
     */
    @Override
    public String toString() {
        return "Profesor{" + "id=" + id +'}';
    }
}
