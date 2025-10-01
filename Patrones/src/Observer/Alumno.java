package Observer;

public class Alumno implements Obs{
    private String nombre;

    public Alumno(String nombre){
        this.nombre = nombre;
    }


    @Override
    public void upDate(int horario) {
        System.out.println("El alumno: "+nombre+" sabe que el horario nuevo es: "+horario);
    }
}
