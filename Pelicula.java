public class Pelicula{

    private String nombre;
    private int calificacion;

    public Pelicula(){
        nombre="";
        calificacion=0;


    }

    public Pelicula(String nombre, int calificacion){

        this.nombre = nombre;
        this.calificacion = calificacion;


    }

    public void setNombre(String newnombre){
        this.nombre = newnombre;

    }

    public String getNombre(){

        return nombre;
    }

    public void setCalificacion(int newcalificacion){
        this.calificacion = newcalificacion;
    }

    public int getCalificacion(){
        return calificacion;
    }


    public String toString(){

        String cadena = "Nombre de la película: " + this.nombre + ", Calificación: " + this.calificacion;
        return cadena;
    }
}