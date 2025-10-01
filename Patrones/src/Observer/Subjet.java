package Observer;

public interface Subjet {
    void addObs (Obs o);
    void removeObs (Obs o);
    void notificar ();
}
