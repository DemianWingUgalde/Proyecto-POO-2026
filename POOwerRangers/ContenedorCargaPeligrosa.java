import java.util.ArrayList;
import java.time.LocalDate;

public class ContenedorCargaPeligrosa extends Contenedor
{
    public static final String PREFIJO = "PEL-";
    public static final double PORCENTAJE_RECARGO = 0.50;
    private static int cantidadContenedoresPeligrosos;
    private int claseImo;
    private String numeroOnu;
    
    public ContenedorCargaPeligrosa(String numero, int tamanoPies, double pesoBrutoKg, String naviera, String descripcion, LocalDate fechaIngreso, int claseImo, String numeroOnu){
        super(generarCodigo(), numero, tamanoPies, pesoBrutoKg,naviera, descripcion, fechaIngreso);
        this.claseImo = claseImo;
        this.numeroOnu = numeroOnu;
    }
    
    private static String generarCodigo(){
        cantidadContenedoresPeligrosos ++;
        return PREFIJO + cantidadContenedoresPeligrosos;
    }
    
    public String obtenerTipo(){
        return "Contendor Carga Peligrosa";
    }
    
    protected String obtenerDatosEspecificos(){
        String texto = super.toString();
        texto += "Clase IMO: " + claseImo;
        texto += "Número ONU: " + numeroOnu;
        return texto;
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
    
    protected String verificarRequisitoEspecificoDespacho(){
        return ""; //TODO
    }
}