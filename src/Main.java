import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static Estudiantes estudiantes=new Estudiantes();
    public static Scanner scan = new Scanner(System.in);
    public static Materias materias= new Materias();
    public static Carrera carrera= new Carrera();
    public static ArrayList<Materias> listaMaterias = new ArrayList<>();
    public static ArrayList<Estudiantes> listaEstudiantes = new ArrayList<>();
    public static ArrayList<Carrera> listaCarreras = new ArrayList<>();

//main
    public static void main(String[] args) {
    int op;
    String nombreUniversidad;

    do {
        System.out.println("Hola, ingese el nombre de su universidad para acceder a su sistema");
        nombreUniversidad= scan.nextLine();
    }while (nombreUniversidad == null || nombreUniversidad.isBlank());
    do {
        System.out.println("Bienvenido al Sitema de la universidad "+nombreUniversidad);
        System.out.println("Que desea hacer?");
        System.out.println("[1] Para acceder al menu de estudiantes");
        System.out.println("[2] Para acceder al menu de materias");
        System.out.println("[3] Para acceder al menu de carrera");
        System.out.println("[0] Para salir \n");
        op=scan.nextInt();
        switch (op){
            case 1:
                menuEstudiante();
                break;
            case 2:
                menuMaterias();
                break;
            case 3:
                menuCarrera();
                break;
            default:
                System.out.println("Esta saliendo del programa, Adios");
                return;
        }
    }while (op!=0);
    }

//Menu Estudiantes
    public static void menuEstudiante(){
        int menuEst;


        do {
            System.out.println("[1] Agregar un Nuevo Estudiante");
            System.out.println("[2] Editar un Estudiante");
            System.out.println("[3] Eliminar un Estudiante");
            System.out.println("[0] volver \n");
            menuEst= scan.nextInt();
            switch (menuEst){
                case 1:
                    listaEstudiantes.add(estudiantes.crearEstudiante());
                    break;
                case 2:
                    estudiantes.editarEstudiante();
                    break;
                case 3:
                    estudiantes.eliminarEstudiante();
                    break;
                default:
                    System.out.println("Esta volviedo al menu principal");
                    return;
            }
        }while (menuEst ==1 || menuEst ==2 || menuEst ==3);
        return;
    }

//Menu Materias
    public static void menuMaterias(){
        int menuMat;
        do {
            System.out.println("[1] Agregar una Nueva Materia");
            System.out.println("[2] Editar una Materia");
            System.out.println("[3] Eliminar una Materia");
            System.out.println("[0] volver \n");
            menuMat = scan.nextInt();
            switch (menuMat){
                case 1:
                    /*materias.agregarMaterias();*/
                    listaMaterias.add(materias.agregarMaterias());
                    break;
                case 2:
                    materias.editarMateria();
                    break;
                case 3:
                    materias.eliminarMateria();
                    break;
                default:
                    System.out.println("Esta volviedo al menu principal");
                    return;
            }
        }while (menuMat ==1 || menuMat ==2 || menuMat ==3);
        return;
    }

//Menu Carrera
    public static void menuCarrera(){
        int menuCar;
        do {
            System.out.println("[1] Agregar una Carrera");
            System.out.println("[2] Editar una Carrea");
            System.out.println("[3] Eliminar una Carrera");
            System.out.println("[0] volver \n");
            menuCar= scan.nextInt();
            switch (menuCar){
                case 1:
                    listaCarreras.add(carrera.crearCarrera());
                    break;
                case 2:
                    carrera.editarCarrera();
                    break;
                case 3:
                    carrera.eliminarCarrera();
                    break;
                default:
                    System.out.println("Esta volviedo al menu principal");
                    return;

            }
        }while (menuCar ==1 || menuCar ==2 || menuCar ==3);
    }
}