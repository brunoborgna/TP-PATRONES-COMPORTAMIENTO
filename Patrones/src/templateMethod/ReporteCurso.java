package templateMethod;

public class ReporteCurso extends ReporteAcademico {

    @Override
    protected void imprimirContenido() {
        System.out.println("Contenido: Reporte de desempeño por curso.");
        System.out.println("Curso: Programación Avanzada - Promedio general: 8.5");
    }
}
