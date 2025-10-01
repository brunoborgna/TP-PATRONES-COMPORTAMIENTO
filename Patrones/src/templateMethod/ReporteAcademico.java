package templateMethod;

public abstract class ReporteAcademico {

    // Template Method
    public final void generarReporte() {
        imprimirEncabezado();
        imprimirContenido();
        imprimirPie();
    }

    protected void imprimirEncabezado() {
        System.out.println("=== Reporte Académico ===");
    }

    protected abstract void imprimirContenido();

    protected void imprimirPie() {
        System.out.println("=== Fin del reporte ===");
    }
}
