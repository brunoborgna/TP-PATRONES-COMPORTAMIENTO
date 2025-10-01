package strategy;

import java.util.List;

public class ExamenExtra implements CalculoNota {
    private int notaExtra;

    public ExamenExtra(int notaExtra) {
        this.notaExtra = notaExtra;
    }

    @Override
    public double calcular(List<Integer> notas) {
        if (notas == null || notas.isEmpty()) return notaExtra;
        double suma = 0;
        for (int n : notas) {
            suma += n;
        }
        return (suma + notaExtra) / (notas.size() + 1);
    }
}
