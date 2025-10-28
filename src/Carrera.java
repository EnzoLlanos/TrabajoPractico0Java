import java.util.ArrayList;
import java.util.Scanner;

public class Carrera {
    private String nombre;
    private ArrayList<Materias> materias;
    private ArrayList<Estudiantes> estudiantes;
    Scanner scan = new Scanner(System.in);
    public static Materias materias1= new Materias();
    public Carrera(){

    }
    public Carrera(String nombre, ArrayList<Materias> materias, ArrayList<Estudiantes> estudiantes){
        this.nombre= nombre;
        this.estudiantes= new ArrayList<>(estudiantes);
        this.materias=new ArrayList<>(materias);

    }
    //set|get nombre
    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //set|get materias

    public ArrayList<Materias> getMaterias() {
        return materias;
    }

    public void setMaterias(ArrayList<Materias> materias) {
        this.materias = materias;
    }

    //set|get estudiantes


    public ArrayList<Estudiantes> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(ArrayList<Estudiantes> estudiantes) {
        this.estudiantes = estudiantes;
    }

    //Crear Carrera
public Carrera crearCarrera(){
        int bandera =0;
        int cantMaterias;
        String nombre;

        //Nombre
        do {
            if (bandera==1){
                System.out.println("Error, valor no valido");
            }
            System.out.println("Ingrese el nombre de la carrera");
            nombre=scan.nextLine();
        }while (nombre == null || nombre.isBlank());

        do {
            System.out.println("Ingrese la cantidad de masterias de la carrera");
            cantMaterias= scan.nextInt();
        }while (cantMaterias==0);
        //Materias
        for (int i =0; i<cantMaterias; i++){
            materias.add(materias1.agregarMaterias());
        }
        return new Carrera();
}
    //Editar Carrera
    public void editarCarrera(){
        System.out.println("Error, Funcion aun no implementada");
        return;
    }
    //Eliminar a una Carrera
    public void eliminarCarrera(){
        System.out.println("Error, Funcion aun no implementada");
        return;
    }
//New Estudiante
    public Estudiantes crearEstudiante(){
        int bandera=0;
        String nombre, apellido, carrera;
        double promedio;
        int edad;
        ArrayList<Materias>materias=new ArrayList<>();
        //nombre
        do{
            if (bandera==1){
                System.out.println("Error, valor no valido");
            }
            System.out.println("Ingrese el nombre de alumno");
            nombre= scan.nextLine();
            bandera=1;
        }while (nombre == null || nombre.trim().isEmpty());

        //apellido
        do {
            if (bandera==0){
                System.out.println("Error, valor no valido");
            }
            System.out.println("Ingrese el apellido del alumno");
            apellido= scan.nextLine();
            bandera=0;
        }while (apellido == null || apellido.trim().isEmpty());

        //edad
        do {
            if (bandera==1){
                System.out.println("Error, valor no valido");
            }
            System.out.println("Ingrese la edad del alumno");
            edad= scan.nextInt();
            bandera=1;
        }while (edad>0);

        //carrera
        do {
            if (bandera==0){
                System.out.println("Error, valor no valido");
            }
            System.out.println("Ingrese la carrera a la que pertenece el alumno");
            carrera= scan.nextLine();
            bandera=0;
        }while (carrera == null || carrera.trim().isEmpty());

        ArrayList<Integer> notas=new ArrayList<>();
        int num, salir=0;
        do {
            System.out.println("Ingrese las nota, ingrese 0 para no ingresar mas numeros");
            num=scan.nextInt();
            if (num>0 && num<=10){
                notas.add(num);
            }else{
                salir=1;
            }
        }while (salir==0);
        Estudiantes estudiante= new Estudiantes();
        promedio= estudiante.calcularPromedio(notas);
        Materias nuevaMateria = estudiante.agregarMaterias();
        materias.add(nuevaMateria);

        return new Estudiantes(nombre,apellido,edad,carrera,promedio, materias);
    }

}

