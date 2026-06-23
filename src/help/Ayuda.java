package help;

/**
 * Clase que representa los diferentes mensajes de ayuda
 * que nos muestra el programa.
 *
 * @author Henry Risco
 * @version 1.0
 * 
 */
public class Ayuda {
	/**
     * Muestra la ayuda del programa.
     */
    public static void mostrarAyuda() {
        System.out.println("SINTAXIS: AsignacionCursos [-t] [-h] [fichero entrada] [fichero salida]");
        System.out.println("-t\tTraza cada paso");
        System.out.println("-h\tMuestra esta ayuda");
        System.out.println("[fichero entrada]\tValor de n");
        System.out.println("[fichero salida]\tLista de curso y profesor asignado");
        System.out.println("---------------------------------------------------------------------------------------");
        System.out.println("SINTAXIS: java -jar AsignacionCursos.jar [-t] [-h] [fichero entrada] [fichero salida]");
        System.out.println("-t\tTraza cada paso");
        System.out.println("-h\tMuestra esta ayuda");
        System.out.println("[fichero entrada]\tValor de n");
        System.out.println("[fichero salida]\tLista de curso y profesor asignado");
        System.out.println("---------------------------------------------------------------------------------------");
        System.out.println("SINTAXIS: java AsignacionCursos");
        System.out.println("En cuyo caso pedirá los valores de n por teclado");
        System.out.println("Para finalizar el programa nos preguntará si queremos salir del programa (s/n)");
    }
}
