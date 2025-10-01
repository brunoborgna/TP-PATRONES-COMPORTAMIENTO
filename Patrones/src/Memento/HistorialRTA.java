package Memento;

import java.util.Stack;

public class HistorialRTA {
    private Stack<Memento> historial = new Stack<>();
    public void guardar (Memento m){
        historial.push(m);
    }
    public Memento deshacer (){
        if(!historial.isEmpty()){
            return historial.pop();
        }
        return null;
    }
}
