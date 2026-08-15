import java.util.Scanner;

public class Principal{

    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);
        Usuario usuarioActivo = null;
        int opcion = 0;

        do{
            System.out.println("Menu");
            System.out.println("1. Nuevo usuario");
            System.out.println("2. Registrar nueva calificación");
            System.out.println("3. Consultar calificaciones");
            System.out.println("4. Consultar una película");
            System.out.println("5. Modificar calificación");
            System.out.println("6. Mostrar promedio");
            System.out.println("7. Mostrar mejor y peor calificación");
            System.out.println("8. Consultar espacios disponibles");
            System.out.println("9. Salir");
            System.out.print("Elija una opción: ");
            opcion = teclado.nextInt();

            switch(opcion){

                case 1:
                    teclado.nextLine();

                    System.out.print("Nombre: ");

                    String nombre = teclado.nextLine();
                    System.out.print("Nombre de usuario: ");
                    String nombreUsuario = teclado.nextLine();
                    System.out.print("Edad: ");
                    int edad = teclado.nextInt();

                    usuarioActivo = new Usuario(nombre, nombreUsuario, edad);
                    System.out.println("Usuario creado con éxito.");
                    break;



                case 2:
                    if(usuarioActivo == null){
                        System.out.println("Primero debe crear un usuario.");
                        break;
                    }

                    int posLibre = usuarioActivo.determinarPosicionDisponible();
                    if(posLibre == -1){
                        System.out.println("No hay espacio disponible. Ya se registraron 10 películas.");
                        break;
                    }

                    teclado.nextLine();
                    System.out.print("Nombre de la película: ");
                    String nombrePelicula = teclado.nextLine();
                    System.out.print("Calificación (1-10): ");
                    int calif = teclado.nextInt();

                    if(usuarioActivo.validarPelicula(posLibre, calif)){
                        usuarioActivo.llenarPelicula(posLibre, nombrePelicula, calif);
                        System.out.println("Película registrada con éxito en la posición " + posLibre + ".");
                    } else {
                        System.out.println("Calificación inválida. Debe estar entre 1 y 10.");
                    }


                    break;


                    
                case 3:
                    if(usuarioActivo == null){
                        System.out.println("Primero debe crear un usuario.");
                        break;


                    }


                    System.out.println(usuarioActivo.consultarCalificacion());
                    break;

                case 4:


                    if(usuarioActivo == null){
                        System.out.println("Primero debe crear un usuario.");
                        break;

                    }


                    System.out.print("Número de película a consultar: ");
                    int posConsulta = teclado.nextInt();
                    System.out.println(usuarioActivo.buscarPeliculaCalificacion(posConsulta));
                    break;


                case 5:


                    if(usuarioActivo == null){
                        System.out.println("Primero debe crear un usuario.");
                        break;
                    }


                    System.out.print("Número de película a modificar: ");
                    int posModif = teclado.nextInt();
                    System.out.print("Nueva calificación (1-10): ");
                    int nuevaCalif=teclado.nextInt();



                    if(usuarioActivo.validarModificacionCalificacion(nuevaCalif, posModif)){
                        usuarioActivo.modificarPeliculaCalificacion(posModif, nuevaCalif);
                        System.out.println("Calificación modificada con éxito.");
                    } else 
                        

                        {
                        System.out.println("No se pudo modificar: posición inválida, no registrada, o calificación fuera de rango.");
                    }
                    break;



                case 6:
                    if(usuarioActivo == null){
                        System.out.println("Primero debe crear un usuario.");
                        break;
                    }


                    System.out.printf("El promedio de calificaciones es: %.2f%n", usuarioActivo.calcularPromedio());
                    break;


                case 7:
                    if(usuarioActivo == null){
                        System.out.println("Primero debe crear un usuario.");
                        break;
                    }

                    System.out.println(usuarioActivo.determinarCalificacionAlta());
                    System.out.println(usuarioActivo.determinarCalificacionBaja());
                    break;

                case 8:


                    if(usuarioActivo == null){
                        System.out.println("Primero debe crear un usuario.");
                        break;
                    }


                    int libres = usuarioActivo.determinarPosicionDisponible();


                    int usadas;
                    if(libres == -1){
                        usadas = 10;
                    } else {
                        usadas = libres - 1;
                    }

                    int disponibles = 10 - usadas;
                    System.out.println("Películas calificadas: " + usadas);
                    System.out.println("Posiciones disponibles: " + disponibles);
                    break;

                case 9:
                    System.out.println("Saliendo del programa.");
                    break;


                default:
                    System.out.println("Opción inválida.");

            
            }

        }
        while(opcion != 9);

    }
}
