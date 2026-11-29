import java.time.LocalDate;
import java.util.ArrayList;

public class ContenedorRefrigerado extends Contenedor{
    public static final String PREFIJO = "REF-";
    private static int cantidadContenedoresRefrigerados;
    private double temperaturaConsigna;
    
    public ContenedorRefrigerado(String numero, int tamanoPies, double pesoBrutoKg, String naviera, String descripcion, LocalDate fechaIngreso, double temperaturaConsigna){
        super(generarCodigo(),numero, tamanoPies, pesoBrutoKg, naviera, descripcion, fechaIngreso);
        this.temperaturaConsigna = temperaturaConsigna;
    }
    
    private static String generarCodigo(){
        cantidadContenedoresRefrigerados ++;
        return PREFIJO + cantidadContenedoresRefrigerados;
    }
    
    public String obtenerTipo(){
        return "Contenedor Refrigerado";
    }
    
    protected String obtenerDatosEspecificos(){
        return "Temperatura Consigna: " + temperaturaConsigna;
    }
    
    protected double calcularCobroDiario(double amacenajeDelDia){
        return 1; //TODO
    }
    
    protected ArrayList<String> obtenerEncabezadosEspecificos(){
        return null; //TODO
    }
    
    protected ArrayList<Double> obtenerMontosEspecificos(double almacenajeDelDia){
        return null; //TODO
    }
} 