public class Universidad {
    private String nombre;
    private String direccion;
    private Estudiantes[] estudiantes;

    public Universidad(){

    }
    public Universidad(String nombre, String direccion, Estudiantes[] estudiantes){
        this.nombre= nombre;
        this.direccion =direccion;
        this.estudiantes =estudiantes;
    }
    //set|get nombre

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //set|get direccion

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    //set|get Estudiantes

    public Estudiantes[] getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(Estudiantes[] estudiantes) {
        this.estudiantes = estudiantes;
    }
}
