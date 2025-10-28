import java.util.ArrayList;
import java.util.Scanner;
public class Materias {
    Scanner scan = new Scanner(System.in);
    ArrayList<Materias> listaMaterias;
    private String nombre;
    private String codigo;
    private int credito;
    private double calificaciones;

    public Materias(){

    }
    public Materias(String nombre, String codigo, int credito, double calificaciones){
        this.nombre= nombre;
        this.codigo = codigo;
        this.credito= credito;
        this.calificaciones= calificaciones;
    }
    //set|get nombre

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //set|get codigo

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    //set|get creditos

    public int getCredito() {
        return credito;
    }

    public void setCredito(int credito) {
        this.credito = credito;
    }
    //set|get calificaciones

    public double getCalificaciones() {
        return calificaciones;
    }

    public void setCalificaciones(double calificaciones) {
        this.calificaciones = calificaciones;
    }


//Agregar Materias
    public Materias agregarMaterias(){
        String nomMateria;
        String codigo;
        int credito;
        double calificacion;
        //nombre
        do {
            System.out.println("Ingrese el nombre de la materia");
            nomMateria=scan.nextLine();
            if (nomMateria==null && nomMateria.trim().isEmpty()){
                System.out.println("Error valor Incorrecto");
            }
        }while (nomMateria==null || nomMateria.trim().isEmpty());

        //codigo
        do {
            System.out.println("Ingrese el codigo de la materia");
            codigo=scan.nextLine();
            if (codigo==null && codigo.trim().isEmpty()){
                System.out.println("Error valor Incorrecto");
            }
        }while (codigo==null && codigo.trim().isEmpty());

        //credito
        do {
            System.out.println("Ingrese el credito de la materia");
            while (!scan.hasNext()){
                System.out.println("Error Ingrese un valor valido");
                scan.next();
            }
            credito=scan.nextInt();
        }while (credito>=0);

        //calificacion
        do {
            System.out.println("Ingrese la calificacion");
            while (!scan.hasNext()){
                System.out.println("Error Ingrese un valor valido");
                scan.next();
            }
            calificacion= scan.nextDouble();
        }while (calificacion>0 || calificacion<=10);


        return new Materias(nomMateria,codigo,credito,calificacion);
    }
    //Editar Materia
    public void editarMateria(){
        System.out.println("Error, Funcion aun no implementada");
        return;
    }
    //Eliminar a una Materia
    public void eliminarMateria(){
        System.out.println("Error, Funcion aun no implementada");
        return;
    }
}
