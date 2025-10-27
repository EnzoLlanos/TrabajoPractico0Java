import java.util.ArrayList;
import java.util.Scanner;

public class Carrera {
    private String nombre;
    private Materias[] materias;
    private Estudiantes[] estudiantes;
    Scanner scan = new Scanner(System.in);
    public Carrera(){

    }
    public Carrera(String nombre, Materias[] materias, Estudiantes[] estudiantes){
        this.nombre= nombre;
        this.materias= materias;
        this.estudiantes =estudiantes;
    }
    //set|get nombre
    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //set|get materias

    public Materias[] getMaterias() {
        return materias;
    }

    public void setMaterias(Materias[] materias) {
        this.materias = materias;
    }

    //set|get estudiantes

    public Estudiantes[] getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(Estudiantes[] estudiantes) {
        this.estudiantes = estudiantes;
    }
    //new estudiante
    public Estudiantes crearEstudiante(){
        int bandera=0;
        String nombre, apellido, carrera;
        double promedio;
        int edad;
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
        promedio=calcularPromedio(notas);

        return new Estudiantes(nombre,apellido,edad,carrera,promedio);
    }
    public double calcularPromedio(ArrayList<Integer>notas){
        double promedio;
        int suma = 0;
        for(int num : notas){
            suma+=num;
        }
        promedio= (double) suma/ notas.size();
        return promedio;
    }
}

