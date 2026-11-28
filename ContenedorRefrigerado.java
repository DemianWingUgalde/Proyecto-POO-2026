import java.time.LocalDate;
import java.util.ArrayList;

public class ContenedorRefrigerado extends Contenedor{
    //Atributos esperan cambios del UML
    private static int cantidadContenedoresRefrigerados;
    private double temperaturaConsigna;
    
    public ContenedorRefrigerado(String numero, int tamanoPies, double pesoBrutoKg, String naviera, String descripcion, LocalDate fechaIngreso, double temperaturaConsigna){
        super(generarCodigo(),numero, tamanoPies, pesoBrutoKg, naviera, descripcion, fechaIngreso);
        this.temperaturaConsigna = temperaturaConsigna;
        cantidadContenedoresRefrigerados ++;
    }
    
    private static String generarCodigo(){
        return ""; //TODO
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
        ArrayList<Double> obj = new ArrayList<>();
        return obj; //TODO
    }
} 