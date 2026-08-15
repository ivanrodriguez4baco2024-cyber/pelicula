public class Usuario{

    private String nombre;
    private String nombreusuario;
    private int edad;
    private Pelicula[] peliculas;


    public Usuario(){

        nombre="";
        nombreusuario="";
        edad=0;
        peliculas= new Pelicula[10];

    }

    public Usuario(String nombre, String nombreusuario, int edad){

        this.nombre=nombre;
        this.nombreusuario=nombreusuario;
        this.edad=edad;
        this.peliculas=new Pelicula[10];
    }


    public void llenarPelicula(int posicion, String nombre, int calificacion){
        peliculas[posicion-1]= new Pelicula(nombre, calificacion);

    }

    public void setNombre(String nombre){

        this.nombre= nombre;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombreUsuario(String nombreusuario){

        this.nombreusuario = nombreusuario;

    }

    public String getNombreUsuario(){
        return nombreusuario;
    }

    public void setEdad(int edad){
        this.edad = edad;

    }

    public int getEdad(){
        return edad;
    }


    public String toString(){
        String cadena = "Usuario: " + this.nombre + ", Nombre de usuario: " + this.nombreusuario + ", Edad: " + this.edad;
        return cadena;
    }
    

    public boolean validarPelicula(int posicion, int calificacion){
        if(posicion < 1 || posicion > peliculas.length){
            return false;
        }
        if(peliculas[posicion-1] != null){
            return false;
        }
        if(calificacion > 10 || calificacion < 1){
            return false;
        }
        return true;
    }

    public String consultarCalificacion(){

        String resultado = "";
        int i = 0;

            while(i < peliculas.length && peliculas[i] != null){
                resultado += (i+1) + ". " + peliculas[i].toString() + "\n";
                 i++;
                }
            if(resultado.isEmpty()){
                resultado = "No hay películas registrada.";
                }
            return resultado;
    }

    public String buscarPeliculaCalificacion(int posicion){
        if(posicion < 1 || posicion > peliculas.length){
            return "Posición inválida.";
    }

        if(peliculas[posicion-1] == null){
            return "Esa posición todavía no tiene una película registrada.";
    }

        return peliculas[posicion-1].toString();
    }

    

    public float calcularPromedio(){


        float suma=0;
        int i=0;

        while(i<peliculas.length && peliculas[i]!= null){

            suma= suma + peliculas[i].getCalificacion();
            i++;


        }
        return suma/i;
    }

   public void modificarPeliculaCalificacion(int posicion, int califica){

    if(validarModificacionCalificacion(califica, posicion)){

        peliculas[posicion-1].setCalificacion(califica);
    }
}

public boolean validarModificacionCalificacion(int calificacion, int posicion){

    if(posicion < 1 || posicion > peliculas.length){

        return false;

    }

    if(peliculas[posicion-1] == null){
        return false;

    }

    if(calificacion < 1 || calificacion > 10){
        return false;

    }
    return true;
}

public String determinarCalificacionAlta(){
 
    int mayor = 0;
    int i = 1;
    while(i < peliculas.length && peliculas[i] != null){
        if(peliculas[i].getCalificacion() > peliculas[mayor].getCalificacion()){
            mayor = i;
        }

        i++;
    }
    
    return "La calificación más alta es de "+peliculas[mayor].getNombre()+"con "+peliculas[mayor].getCalificacion()+" puntos.";

}

public String determinarCalificacionBaja(){
 
    int menor = 0;
    int i = 1;
    while(i < peliculas.length && peliculas[i] != null){
        if(peliculas[i].getCalificacion() < peliculas[menor].getCalificacion()){
            menor = i;
        }

        i++;
    }
    
    return "La calificación más baja es de "+peliculas[menor].getNombre()+"con "+peliculas[menor].getCalificacion()+" puntos.";

}

public int determinarPosicionDisponible(){
    int i = 0;
    while(i < peliculas.length && peliculas[i] != null){
        i++;
    }
    if(i == peliculas.length){
        return -1;
    }
    return i + 1;
}


}




