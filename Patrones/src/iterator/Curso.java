package iterator;

import java.util.ArrayList;
import java.util.List;

public class Curso {
    private List<Alumno> alumnos = new ArrayList<>();

    // 🔧 antes: void agregarAlumnos(Alumno a)
    public void agregarAlumnos(Alumno a) {
        this.alumnos.add(a);
    }

    public AlumnoIterator iterator() {
        return new CursoIterador(this.alumnos);
    }

    private static class CursoIterador implements AlumnoIterator {
        private List<Alumno> alumnos;
        private int posicion = 0;

        public CursoIterador(List<Alumno> alumnos) {
            this.alumnos = alumnos;
        }

        public Alumno next() {
            return this.alumnos.get(this.posicion++);
        }

        public boolean hasNext() {
            return this.posicion < this.alumnos.size();
        }
    }
}
