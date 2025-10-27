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
}
