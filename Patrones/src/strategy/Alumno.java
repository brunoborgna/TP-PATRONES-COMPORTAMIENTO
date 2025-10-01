package strategy;

import java.util.List;

public class Alumno {
    private String nombre;
    private List<Integer> notas;
    private CalculoNota estrategia;

    public Alumno(String nombre, List<Integer> notas) {
        this.nombre = nombre;
        this.notas = notas;
    }

    public void setEstrategia(CalculoNota estrategia) {
        this.estrategia = estrategia;
    }

    public void mostrarNotaFinal() {
        if (estrategia == null) {
            System.out.println("No se configuró estrategia de cálculo.");
            return;
        }
        double notaFinal = estrategia.calcular(notas);
        System.out.println("Alumno: " + nombre + " - Nota Final: " + notaFinal);
    }
}
