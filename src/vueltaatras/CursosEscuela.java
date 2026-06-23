package vueltaatras;

/**
 * Clase que implementa el algoritmo de vuelta atrás para realizar
 * la asignación de cursos a aulas y profesores en una escuela.
 *
 * El algoritmo intenta construir una solución válida asignando, para cada curso,
 * un aula con capacidad suficiente y un profesor cuya especialidad sea compatible.
 * La búsqueda se realiza de forma exhaustiva siguiendo el esquema clásico de
 * backtracking: probar, avanzar, retroceder y deshacer asignaciones.
 *
 * La clase mantiene estructuras auxiliares para controlar qué aulas y profesores
 * han sido utilizados, así como un vector {@code escuela} que representa la solución
 * parcial o completa en cada nivel de la búsqueda.
 *
 * El proceso finaliza cuando:
 * 
 * Se encuentra una asignación válida para todos los cursos (éxito).
 * Se agotan todas las combinaciones posibles sin encontrar solución (fracaso).
 * 
 *
 * En caso de éxito, la solución se muestra por consola mediante
 * {@link #presentarSolucion()}. En caso contrario, se informa al usuario de que no
 * existe ninguna asignación válida.
 * 
 * @author Henry Risco
 * @version 1.0
 */
public class CursosEscuela {

    private int n;                       // número de cursos
    private Curso[] escuela;             // solución parcial
    private boolean[] asigAula;          // aulas ya usadas
    private boolean[] asigProf;          // profesores ya usados
    private boolean exito;               // indica si se encontró solución

    private Aula[] aulas;
    private Profesor[] profesores;
    private Curso[] cursos;

    /**
     * Construye una instancia de {@code CursosEscuela} inicializando todas las
     * estructuras necesarias para ejecutar el algoritmo de vuelta atrás.
     *
     * El constructor recibe los vectores de aulas, profesores y cursos que
     * formarán parte del proceso de asignación. A partir de ellos, se inicializan:
     *
     * {@code n}: número total de cursos.
     * {@code escuela}: vector que almacenará la solución parcial o final.
     * {@code asigAula}: marca qué aulas han sido utilizadas.
     * {@code asigProf}: marca qué profesores han sido utilizados.
     * {@code exito}: indicador de si se ha encontrado una solución válida.
     *
     * @param aulas       Array de aulas disponibles para asignar.
     * @param profesores  Array de profesores disponibles para asignar.
     * @param cursos      Array de cursos que deben ser asignados.
     */
    public CursosEscuela(Aula[] aulas, Profesor[] profesores, Curso[] cursos) {
        this.aulas = aulas;
        this.profesores = profesores;
        this.cursos = cursos;

        this.n = cursos.length;
        this.escuela = new Curso[n];
        this.asigAula = new boolean[n];
        this.asigProf = new boolean[n];
        this.exito = false;
    }

    /**
     * Función principal que inicia la búsqueda.
     */
    public void resolver() {
        Escuela(0);
        if (!exito) {
            System.out.println("No existe ninguna asignación válida.");
        }
    }

    /**
     * Implementación EXACTA del algoritmo de vuelta atrás del enunciado.
     */
    private void Escuela(int k) {

        int aula = 0;

        while (aula < n && !exito) {

            if (!asigAula[aula] && valida(aulas[aula], cursos[k])) {

                int prof = 0;

                while (prof < n && !exito) {

                    if (!asigProf[prof] && especialidad(profesores[prof], cursos[k])) {

                        // Asignar
                        escuela[k] = new Curso(cursos[k].getId());
                        escuela[k].setAula(aulas[aula]);
                        escuela[k].setProfesor(profesores[prof]);
                        escuela[k].setGrupoAlumnos(cursos[k].getGrupoAlumnos());

                        asigAula[aula] = true;
                        asigProf[prof] = true;

                        if (k == n - 1) {
                            presentarSolucion();
                            exito = true;
                        } else {
                            Escuela(k + 1);
                        }

                        // Deshacer asignación
                        asigAula[aula] = false;
                        asigProf[prof] = false;
                    }

                    prof++;
                }
            }

            aula++;
        }
    }

    /**
     * Comprueba si el aula tiene capacidad suficiente para el curso.
     */
    private boolean valida(Aula aula, Curso curso) {
        return aula.getCapacidad() >= curso.getGrupoAlumnos().getCantidad();
    }

    /**
     * Comprueba si el profesor está especializado en el curso.
     * Aquí puedes definir tu propia lógica.
     */
    private boolean especialidad(Profesor profesor, Curso curso) {
        return profesor.getId() % 2 == curso.getId() % 2;
    }

    /**
     * Muestra la solución completa.
     */
    private void presentarSolucion() {
        System.out.println("SOLUCIÓN ENCONTRADA:");
        for (int i = 0; i < n; i++) {
            System.out.println(
                "Curso " + escuela[i].getId() +
                " → Aula " + escuela[i].getAula().getId() +
                " (capacidad " + escuela[i].getAula().getCapacidad() + ")" +
                " | Profesor: " + escuela[i].getProfesor()
            );
        }
    }
}

