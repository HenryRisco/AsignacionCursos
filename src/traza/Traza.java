package traza;

public class Traza {
	/**
     * Muestra la traza del programa.
     */
    public static void mostrarTraza() {
        System.out.println("-------------------------------------Traza del algoritmo de Vuelta Atrás-------------------------------------");
        System.out.println("                                                                                                             ");
        System.out.println("Secuencia:  	Acción (instrucción):        					                                   Valor de: ");
        System.out.println("  1	        n=0                                    				                                   valores n ");
        System.out.println("	        Inicio de la iteraciones			                                                             ");
        System.out.println("  2	    Escribir( “Introduzca un número entero entre 1<=n<=10”)		                                      0 ?");
        System.out.println("  3	    Leer(n)										   	                                                  0 8");
        System.out.println("  4	    (comprobar si 1<=n<=20)							    		                                      0 8");
        System.out.println("  5		(comprobar si n > 0)							    		                                      0 8");
        System.out.println("  6	    Crea un conjunto de aulas cuya capacidad coincide con el número de cursos, aulas y profesores       ");
        System.out.println("  7     Mezcla aleatoriamente las aulas y los profesores para evitar asignaciones deterministas.             ");
        System.out.println("  8	    Invoca al algoritmo de asignación mediante la clase Asignar.                                         ");
        System.out.println("  9	    Muestra por pantalla la asignación completa o un indicador de que no existe solución.                ");
        
    }
}
