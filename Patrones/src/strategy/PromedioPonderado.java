package strategy;

import java.util.List;

public class PromedioPonderado implements CalculoNota {
    @Override
    public double calcular(List<Integer> notas) {
        if (notas == null || notas.isEmpty()) return 0;

        // Ejemplo: se consideran pesos fijos para las primeras 3 notas
        double[] pesos = {0.2, 0.3, 0.5};
        double suma = 0;

        for (int i = 0; i < notas.size() && i < pesos.length; i++) {
            suma += notas.get(i) * pesos[i];
        }
        return suma;
    }
}
