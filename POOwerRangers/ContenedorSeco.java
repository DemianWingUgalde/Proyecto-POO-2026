import java.util.ArrayList;

public class ContenedorSeco extends Contenedor
{
    public static final String PREFIJO = "SEC-";
    private static int cantidadContenedoresSecos;
    private int cantidadBultos;
    
    public ContenedorSeco(String numero, int tamanoPies, double pesoBrutoKg, String naviera, String descripcion, LocalDate fechaIngreso, int cantidadBultos){
        super(generarCodigo(), numero, tamanoPies, pesoBrutoKg, naviera, descripcion, fechaIngreso);
    }
    
    private static String generarCodigo(){
        cantidadContenedoresSecos ++;
        return PREFIJO + cantidadContenedoresSecos; //REVISAR
    }
    
    public String obtenerTipo(){
        return "Contenedor Seco";
    }
    
    protected String obtenerDatosEspecificos(){
        return ""; //TODO
    }
    
    protected double calcularCobroDiario(double almacenajeDelDia){
        return 0; //TODO
    }
    
    protected ArrayList<String> obtenerEncabezadosEspecificos(){
        return null; //TODO
    }
    
    protected ArrayList<Double> obtenerMontosEspecificos(double almacenajeDelDia){
        return null; //TODO
    }
}