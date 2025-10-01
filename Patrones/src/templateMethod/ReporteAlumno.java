package templateMethod;

public class ReporteAlumno extends ReporteAcademico {

    @Override
    protected void imprimirContenido() {
        System.out.println("Contenido: Reporte de desempeño por alumno.");
        System.out.println("Alumno: Juan Pérez - Nota final: 9");
    }
}
