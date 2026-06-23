package vueltaatras;

import java.io.File;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import help.Ayuda;
import traza.Traza;
/**
 * Clase principal encargada de gestionar la generación de datos, la ejecución del
 * algoritmo de asignación de cursos a aulas y profesores, y la interacción con el usuario
 * tanto en modo consola como mediante ficheros de entrada y salida.
 *
 * <p>La clase coordina los siguientes procesos:</p>
 *
 * <ul>
 *   <li>Lectura de parámetros desde consola o desde fichero.</li>
 *   <li>Generación aleatoria de cursos, grupos de alumnos, aulas y profesores.</li>
 *   <li>Mezcla aleatoria de los datos para evitar asignaciones deterministas.</li>
 *   <li>Ejecución del algoritmo de asignación mediante {@link Asignar}.</li>
 *   <li>Asignación independiente de aulas y profesores mediante
 *       {@link AsignarAulaCurso} y {@link AsignarProfesorCurso}.</li>
 *   <li>Salida de resultados por consola o mediante fichero.</li>
 *   <li>Modo interactivo con validación de entrada y opción de repetir la ejecución.</li>
 * </ul>
 *
 * <p>La clase también incluye utilidades auxiliares para generar datos aleatorios,
 * validar la entrada del usuario y mezclar colecciones.</p>
 *
 * <p>El programa puede ejecutarse en dos modos:</p>
 *
 * <ul>
 *   <li><b>Modo interactivo</b>: si no se proporcionan argumentos, se solicita al usuario
 *       el número de cursos y se ejecuta el proceso completo.</li>
 *   <li><b>Modo fichero</b>: si se proporcionan nombres de fichero, se lee el valor de N
 *       desde el fichero de entrada y se escribe la salida en el fichero indicado.</li>
 * </ul>
 *
 * @author Henry
 * @version 2.0
 */
public class AsignacionCursos {

	private static String ficheroEntrada;
	private static String ficheroSalida;
	private static int n;
		
	/**
	 * Escribe en un fichero la asignación completa de cursos a aulas y profesores.
	 */ 
    private static void imprimirAsignacionFichero(Curso[] cursos, PrintWriter pw) { 
    	for (Curso c : cursos) { 
    		pw.println( "Curso " + c.getId() + 
    				" -> Aula " + c.getAula().getTipo() + 
    				" (capacidad " + c.getAula().getCapacidad() + ")" + 
    				" -> Profesor " + c.getProfesor().getId() ); 
    		} 
    	}
	
    /**
     * Genera un grupo de alumnos con tamaño aleatorio entre 20 y {@code maxAlumnos}.
     *
     * <p>Cada alumno recibe un identificador incremental comenzando en 1.</p>
     *
     * @param maxAlumnos capacidad máxima del grupo
     * @return un objeto {@link GrupoAlumnos} con alumnos generados aleatoriamente
     */

    private static GrupoAlumnos generarGrupoAleatorio(int maxAlumnos) {
        Random r = new Random();
        int cantidad = 20 + r.nextInt(maxAlumnos - 19); 
        GrupoAlumnos grupo = new GrupoAlumnos(maxAlumnos);
        for (int i = 1; i <= cantidad; i++) {
            grupo.agregarAlumno(new Alumno(i));
        }
        return grupo;
    }
	
	/**
     * Genera un conjunto de cursos numerados secuencialmente desde 1 hasta n,
     * asignando a cada uno un grupo de alumnos generado aleatoriamente.
     */
    private static Curso[] generarCursos(int n) { 
    	Curso[] cursos = new Curso[n]; 
    	for (int i = 0; i < n; i++) { 
    		cursos[i] = new Curso(i + 1); 
    		cursos[i].setGrupoAlumnos(generarGrupoAleatorio(50)); 
    		} 
    	return cursos; 
    } 
    
    /**
     * Genera un conjunto de aulas, una por cada curso recibido.
     *
     * La capacidad de cada aula se ajusta exactamente al tamaño del grupo de alumnos
     * del curso correspondiente, garantizando que cada aula pueda albergar a su grupo.
     */
    private static Aula[] generarAulas(Curso[] cursos) { 
    	Aula[] aulas = new Aula[cursos.length]; 
    	for (int i = 0; i < cursos.length; i++) { 
    		int capacidad = cursos[i].getGrupoAlumnos().getCantidad(); 
    		String tipo; 
    		if (capacidad <= 20) tipo = "A"; 
    		else if (capacidad <= 30) tipo = "B"; 
    		else tipo = "C"; 
    		
    		aulas[i] = new Aula(i + 1, capacidad, tipo); 
    	}
    	return aulas; 
    } 
    
    /**
     * Genera un conjunto de profesores numerados secuencialmente desde 1 hasta {@code n}.
     *
     * Cada profesor creado recibe un identificador único basado en su posición.
     */
    private static Profesor[] generarProfesores(int n) { 
    	Profesor[] profesores = new Profesor[n]; 
    	for (int i = 0; i < n; i++) { 
    		profesores[i] = new Profesor(i + 1); 
    		} 
    	return profesores; 
    } 
    
    /**
     * Mezcla aleatoriamente los elementos de un array utilizando la clase
     * {@link java.util.Collections}. Este método permite desordenar cursos,
     * aulas o profesores para evitar asignaciones deterministas.
     */
    private static <T> void mezclar(T[] array) { 
    	List<T> lista = Arrays.asList(array); 
    	Collections.shuffle(lista); 
    	lista.toArray(array); 
    } 
    
	/**
	 * Solicita al usuario un número entero dentro de un rango específico, permitiendo
	 * un número limitado de intentos. El método valida que la entrada sea numérica y
	 * que se encuentre dentro del intervalo definido por {@code min} y {@code max}.
	 *
	 * Si el usuario introduce un valor no válido (fuera de rango o no numérico),
	 * se muestra un mensaje de error y se vuelve a solicitar la entrada. Tras superar
	 * el número máximo de intentos permitidos, el método lanza una excepción
	 * {@link IllegalStateException} indicando que el proceso debe finalizar.
	 * 
	 */
    @SuppressWarnings("resource")
    public static int pedirNumeroN(int min, int max, int maxIntentos) {
        Scanner sc = new Scanner(System.in);
        int intentos = 0;

        while (intentos < maxIntentos) {
            System.out.print("Introduce un número entre " + min + " y " + max + ": ");
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n >= min && n <= max) {
                    return n;
                } else {
                    System.out.println("Error: el número debe estar entre " + min + " y " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: debes introducir un número entero.");
            }
            intentos++;
        }

        throw new IllegalStateException("Demasiados intentos fallidos. El programa terminará.");
    }
	
    /**
     * Ejecuta el modo interactivo del programa, permitiendo al usuario generar y resolver
     * una asignación de cursos a aulas y profesores mediante entrada por consola.
     *
     * El método realiza las siguientes operaciones:
     * 
     * Solicita al usuario un número de cursos mediante {@link #pedirNumeroN(int, int, int)}.
     * Genera un conjunto de cursos, cada uno con un grupo de alumnos aleatorio.
     * Crea un conjunto de aulas cuya capacidad coincide con el número de alumnos
     * de cada curso.
     * Mezcla aleatoriamente las aulas y los profesores para evitar asignaciones deterministas.
     * Invoca al algoritmo de asignación mediante la clase {@link Asignar}.
     * Muestra por pantalla la asignación completa o un indicador de que no existe solución.
     *
     * Si el usuario supera el número máximo de intentos al introducir el valor de N,
     * el método finaliza mostrando el mensaje de error correspondiente.
     *
     * Este método no devuelve ningún valor; su propósito es gestionar la interacción
     * completa con el usuario y mostrar los resultados por consola.
     */
    @SuppressWarnings("unused")
	public static void opcionInteractiva() {

        try {
            n = pedirNumeroN(1, 10, 3);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
            return;
        }
        // Generar datos
        Curso[] cursos = generarCursos(n);
        Aula[] aulas = generarAulas(cursos);
        Profesor[] profesores = generarProfesores(n);
        
        mezclar(cursos); 
        mezclar(aulas); 
        mezclar(profesores);
                    
        Asignar asignacion = new Asignar(aulas, profesores, cursos, false);
        boolean solucion = asignacion.resolver();
        
     // ===== 1. ASIGNAR AULAS =====
        AsignarAulaCurso asignarAulaCurso = new AsignarAulaCurso(aulas, cursos, false);
        boolean solucionAulas = asignarAulaCurso.resolver();
        int[] asignacionAulas = null;
        
        if (solucionAulas) {
            asignarAulaCurso.aplicarAsignacion();
            asignacionAulas = asignarAulaCurso.getAsignacion();
            //System.out.println("Asignación de aulas completada");
        } else {
            System.out.println("No se pudo asignar todas las aulas");
        }

        // ===== 2. ASIGNAR PROFESORES =====
        AsignarProfesorCurso asignarProfesorCurso = new AsignarProfesorCurso(profesores, cursos, false);
        boolean solucionProfesores = asignarProfesorCurso.resolver();
        int[] asignacionProfesores = null;
        
        if (solucionProfesores) {
            asignarProfesorCurso.aplicarAsignacion();
            asignacionProfesores = asignarProfesorCurso.getAsignacion();
            //System.out.println("Asignación de profesores completada");
        } else {
            System.out.println("No se pudo asignar todos los profesores");
        }

        // ===== 3. ASIGNACIÓN COMPLETA (opcional) =====
        Asignar asignacionCompleta = new Asignar(aulas, profesores, cursos, false);
        boolean solucionCompleta = asignacionCompleta.resolver();

     // Salida por consola
        if (!solucion) {
            System.out.println("0");
        } else {
       	 // Mostrar asignación de aulas
            System.out.println("\n--- ASIGNACIÓN DE AULAS ---");
            if (solucionAulas) {
                for (Curso c : cursos) {
                    System.out.println("Curso " + c.getId() + " -> Aula " + c.getAula().getTipo());
                }
            } else {
                System.out.println("No hay solución para las aulas");
            }
            
            // Mostrar asignación de profesores
            System.out.println("\n--- ASIGNACIÓN DE PROFESORES ---");
            if (solucionProfesores) {
                for (Curso c : cursos) {
                    System.out.println("Curso " + c.getId() + " -> Profesor " + c.getProfesor().getId());
                }
            } else {
                System.out.println("No hay solución para los profesores");
            }
            
            // Mostrar asignación completa
            System.out.println("\n--- ASIGNACIÓN COMPLETA ---");
            if (solucionCompleta) {
                for (Curso c : cursos) {
                    System.out.println("Curso " + c.getId() + " -> Aula " + c.getAula().getTipo() + 
                                     " -> Profesor " + c.getProfesor().getId());
                }
            } else {
                System.out.println("No hay solución completa");
            } 
        }
      
     try (// ===== MENÚ PARA REPETIR O SALIR =====
		Scanner sc = new Scanner(System.in)) {
			int intentos = 0;
			String opcion = "";
			while (intentos < 3) {
				System.out.print("\n¿Deseas ejecutar otra vez? (s/n): ");
			    opcion = sc.nextLine().trim().toLowerCase();
			    
			    if (opcion.equals("s") || opcion.equals("n")) {
			        break; // entrada válida
			    }

			    System.out.println("Entrada no válida. Debes escribir 's' o 'n'.");
			    intentos++;
			}
			
			if (!opcion.equals("s")) {
			    System.out.println("Programa finalizado.");
			} else {
				opcionInteractiva();
			}
		}
        
    }
    
    /**
     * Método principal del programa.
     *
     * <p>Si no se proporcionan argumentos, se ejecuta el modo interactivo.</p>
     */
    public static void main(String[] args) {

    	// Si no hay argumentos entonces modo interactivo
        if (args.length == 0) {
            opcionInteractiva();
            return;
        }
    	// Procesar argumentos
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-t")) {
                Traza.mostrarTraza();
                return;
            } else if (args[i].equals("-h")) {
                Ayuda.mostrarAyuda();
                return;
            } else if (ficheroEntrada == null) {
                ficheroEntrada = args[i];
            } else if (ficheroSalida == null) {
                ficheroSalida = args[i];
            } else {
                System.err.println("Demasiados argumentos.");
                return;
            }
        }
                
        // Leer N desde fichero
        int n = 1;
        if (ficheroEntrada != null) {
            try {
                File file = new File("src/ficherosentrada", ficheroEntrada);
                try (Scanner sc = new Scanner(file)) {
                    n = sc.nextInt();
                    System.out.println("El valor de n es: " + n);
                    if (n <= 0 || n > 10) {
                    	throw new Exception("El valor de n debe ser mayor que 0 y menor o igual a 10. Valor leído: " + n);
                    }
                }
            } catch (Exception e) {
                System.err.println("Error leyendo fichero de entrada: " + e.getMessage());
                return;
            }
        
         
            
            // Generar datos
            Curso[] cursos = generarCursos(n);
            Aula[] aulas = generarAulas(cursos);
            Profesor[] profesores = generarProfesores(n);
            
            mezclar(cursos); 
            mezclar(aulas); 
            mezclar(profesores);
                        
            Asignar asignacion = new Asignar(aulas, profesores, cursos, false);
            boolean solucion = asignacion.resolver();
            
         // ===== 1. ASIGNAR AULAS =====
            AsignarAulaCurso asignarAulaCurso = new AsignarAulaCurso(aulas, cursos, false);
            boolean solucionAulas = asignarAulaCurso.resolver();
            int[] asignacionAulas = null;
            
            if (solucionAulas) {
                asignarAulaCurso.aplicarAsignacion();
                asignacionAulas = asignarAulaCurso.getAsignacion();
                //System.out.println("Asignación de aulas completada");
            } else {
                System.out.println("No se pudo asignar todas las aulas");
            }

            // ===== 2. ASIGNAR PROFESORES =====
            AsignarProfesorCurso asignarProfesorCurso = new AsignarProfesorCurso(profesores, cursos, false);
            boolean solucionProfesores = asignarProfesorCurso.resolver();
            int[] asignacionProfesores = null;
            
            if (solucionProfesores) {
                asignarProfesorCurso.aplicarAsignacion();
                asignacionProfesores = asignarProfesorCurso.getAsignacion();
                //System.out.println("Asignación de profesores completada");
            } else {
                System.out.println("No se pudo asignar todos los profesores");
            }

            // ===== 3. ASIGNACIÓN COMPLETA (opcional) =====
            Asignar asignacionCompleta = new Asignar(aulas, profesores, cursos, false);
            boolean solucionCompleta = asignacionCompleta.resolver();

            //System.out.println(">>> ENTRANDO EN OPCION INTERACTIVA");

            // Salida por pantalla o por fichero
         
          if (ficheroSalida == null || ficheroSalida.isBlank()) {
        	 
        	 // Salida por consola
             if (!solucion) {
                 System.out.println("0");
             } else {
            	 // Mostrar asignación de aulas
                 System.out.println("\n--- ASIGNACIÓN DE AULAS ---");
                 if (solucionAulas) {
                     for (Curso c : cursos) {
                         System.out.println("Curso " + c.getId() + " -> Aula " + c.getAula().getTipo());
                     }
                 } else {
                     System.out.println("No hay solución para las aulas");
                 }
                 
                 // Mostrar asignación de profesores
                 System.out.println("\n--- ASIGNACIÓN DE PROFESORES ---");
                 if (solucionProfesores) {
                     for (Curso c : cursos) {
                         System.out.println("Curso " + c.getId() + " -> Profesor " + c.getProfesor().getId());
                     }
                 } else {
                     System.out.println("No hay solución para los profesores");
                 }
                 
                 // Mostrar asignación completa
                 System.out.println("\n--- ASIGNACIÓN COMPLETA ---");
                 if (solucionCompleta) {
                     for (Curso c : cursos) {
                         System.out.println("Curso " + c.getId() + " -> Aula " + c.getAula().getTipo() + 
                                          " -> Profesor " + c.getProfesor().getId());
                     }
                 } else {
                     System.out.println("No hay solución completa");
                 } 
             }

         } else {

             // Salida por fichero
             File out = new File("src/ficherossalida", ficheroSalida);

             try (PrintWriter pw = new PrintWriter(out)) {

                 if (!solucion) {
                     pw.println("0");
                 } else {
                     imprimirAsignacionFichero(cursos, pw);
                 }

             } catch (Exception e) {
                 System.err.println("Error escribiendo fichero de salida: " + e.getMessage());
             }
         }
        }

    }
}
