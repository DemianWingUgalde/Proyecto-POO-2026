import java.util.ArrayList;
import java.time.LocalDate;

public class Consignatario
{
    private static final String PREFIJO = "CON";
    private static int cantidadConsignatarios;
    private String codigo;
    private String identificacion;
    private String nombre;
    private String correo;
    private String telefono;
    
    private ArrayList<Contenedor> misContenedores = new ArrayList<>();
    
    public Consignatario(String identificacion, String nombre, String correo, String telefono){
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        cantidadConsignatarios ++; 
    }
    
    public String getCodigo(){
        return codigo;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public boolean tieneIdentificacion(String identificacion){
        return true; // TODO
    }
    
    void asignarContenedor(Contenedor contenedor)
    {
        misContenedores.add(contenedor);
    }
    
    void liberarContenedores()
    {
        misContenedores.clear();
    }
    
    boolean tieneContenedoresDespachados(){
        return true; // TODO
    }
    
    public int contarContenedores(){
        int cantContenedores = 0;
        for (Contenedor contenedor : misContenedores){
            cantContenedores ++;
        }
        return cantContenedores;
    }
    
    public String listarContenedores(){
        String texto = "Lista de contenedores\n\n";
        for (Contenedor contenedor : misContenedores){
            texto += contenedor.toString() + "\n";
        }
        return texto;
    }
    
    public String generarEstadoCuenta(LocalDate fechaCorte){
        return ""; //TODO
    }
    
    public String obtenerReferencia(){
        return ""; //TODO
    }
    
    public boolean menorQue(Comparable obj){
        return true; //TODO
    }
    
    public String toString(){
        String texto = ""; // TODO
        return texto;
    }
}