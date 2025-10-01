package strategy;

import java.util.List;

public class PromedioSimple implements CalculoNota {
    @Override
    public double calcular(List<Integer> notas) {
        if (notas == null || notas.isEmpty()) return 0;
        double suma = 0;
        for (int n : notas) {
            suma += n;
        }
        return suma / notas.size();
    }
}
