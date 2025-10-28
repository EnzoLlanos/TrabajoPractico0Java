import java.util.ArrayList;
import java.util.Scanner;

public class Estudiantes {
    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;
    private double promedio;
    private ArrayList<Materias>materias;
    Scanner scan = new Scanner(System.in);

    //contructor sin parametros
    public Estudiantes(){
    }

    //constructor con parametros
    public Estudiantes(String nombre, String apellido, int edad, String carrera, double promedio, ArrayList<Materias> materias){
        this.nombre= nombre;
        this.apellido= apellido;
        this.edad= edad;
        this.carrera= carrera;
        this.promedio= promedio;
        this.materias= new ArrayList<>(materias);
    }
    //set|get nombre
    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre!=null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        }else{
            System.out.println("❌ El nombre no puede estar vacío.");
        }
    }
    //set|get apellido
    public String getApellido(){
        return apellido;
    }

    public void setApellido(String apellido) {
        if(apellido != null && !apellido.trim().isEmpty()) {
            this.apellido = apellido;
        }else{
            System.out.println("❌ El apellido no puede estar vacío.");
        }
    }
    //set|get edad
    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if(edad>0){
            this.edad = edad;
        }else{
            System.out.println("❌ La edad no puede ser menor a 0");
        }

    }
    //set|get carrera
    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    //set|get promedio
    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        if (promedio>0 && promedio<10){
            this.promedio = promedio;
        }else System.out.println("❌ Error el promedio debe estar entre 0 y 10");
    }
    //set|get Materias

    public ArrayList<Materias> getMaterias() {
        return materias;
    }

    public void setMaterias(ArrayList<Materias> materias) {
        this.materias = materias;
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
        promedio=calcularPromedio(notas);
        Materias nuevaMateria = agregarMaterias();
        materias.add(nuevaMateria);
        return new Estudiantes(nombre,apellido,edad,carrera,promedio, materias);
    }
//Calcular Promedio
    public double calcularPromedio(ArrayList<Integer>notas){
    double promedio;
    int suma = 0;
    for(int num : notas){
        suma+=num;
    }
    promedio= (double) suma/ notas.size();
    return promedio;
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
//Editar Estudiante
    public void editarEstudiante(){
        System.out.println("Error, Funcion aun no implementada");
        return;
    }
//Eliminar a un Estudiante
    public void eliminarEstudiante(){
        System.out.println("Error, Funcion aun no implementada");
        return;
    }
}
