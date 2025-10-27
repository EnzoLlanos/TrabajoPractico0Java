public class Estudiantes {
    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;
    private double promedio;
    //private Materias materia[];

    //contructor sin parametros
    public Estudiantes(){
    }
    //constructor con parametros
    public Estudiantes(String nombre, String apellido, int edad, String carrera, double promedio){
        this.nombre= nombre;
        this.apellido= apellido;
        this.edad= edad;
        this.carrera= carrera;
        this.promedio= promedio;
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
        }else{
            System.out.println("❌ Error el promedio debe estar entre 0 y 10");
        }

    }
}
