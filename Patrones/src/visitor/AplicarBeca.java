package visitor;

public class AplicarBeca implements Visitor {

    @Override
    public void visitar(AlumnoRegular a) {
        double descuento = a.getCuota() * 0.1; // 10% de descuento
        a.setCuota(a.getCuota() - descuento);
        System.out.println("Alumno regular: " + a.getNombre() + " - Cuota con descuento: " + a.getCuota());
    }

    @Override
    public void visitar(AlumnoBecado a) {
        double descuento = a.getCuota() * 0.5; // 50% de descuento
        a.setCuota(a.getCuota() - descuento);
        System.out.println("Alumno becado: " + a.getNombre() + " - Cuota con descuento: " + a.getCuota());
    }
}
