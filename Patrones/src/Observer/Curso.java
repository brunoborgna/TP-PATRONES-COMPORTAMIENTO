package Observer;

import java.util.ArrayList;
import java.util.List;

public class Curso implements Subjet{
    private List<Obs> alumnos = new ArrayList<>();
    private int horario;


    @Override
    public void addObs(Obs o) {
        alumnos.add(o);
    }

    @Override
    public void removeObs(Obs o) {
        alumnos.remove(o);
    }

    public void setHorario (int horario){
        this.horario = horario;
        notificar();
    }

    @Override
    public void notificar() {
        for (Obs o: alumnos){
            o.upDate(horario);
        }
    }
}
