package vueltaatras;

public class AulaCurso {

	private int n;                       // número de cursos
    private Curso[] escuela;             // solución parcial
    private boolean[] asigAula;          // aulas ya usadas
//    private boolean[] asigCurso;          // profesores ya usados
    private boolean exito;               // indica si se encontró solución

    private Aula[] aulas;
    private Curso[] cursos;
    
	public AulaCurso(Aula[] aulas, Curso[] cursos) {
		this.aulas = aulas;
        this.cursos = cursos;

        this.n = cursos.length;
        this.escuela = new Curso[n];
        this.asigAula = new boolean[n];
        this.exito = false;
	}
	
	public void resolver() {
        Escuela(0);
        if (!exito) {
            System.out.println("No existe ninguna asignación válida.");
        }
    }

	private void Escuela(int k) {

	    int aula = 0;

	    while (aula < n && !exito) {

	        if (!asigAula[aula] && valida(aulas[aula], cursos[k])) {

	            // Asignar
	            escuela[k] = new Curso(cursos[k].getId());
	            escuela[k].setAula(aulas[aula]);
	            escuela[k].setGrupoAlumnos(cursos[k].getGrupoAlumnos());

	            asigAula[aula] = true;

	            if (k == n - 1) {
	                presentarSolucion();
	                exito = true;
	            } else {
	                Escuela(k + 1);
	            }

	            // Deshacer asignación
	            asigAula[aula] = false;
	        }

	        aula++;   // ← AHORA SÍ está dentro del while
	    }
	}

	
	private boolean valida(Aula aula, Curso curso) {
        return aula.getCapacidad() >= curso.getGrupoAlumnos().getCantidad();
    }
	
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
