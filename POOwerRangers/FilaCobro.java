import java.time.LocalDate;
import java.util.ArrayList;

public final class FilaCobro
{
    private int dia;
    private LocalDate fecha;
    private String tramo;
    private double almacenaje;
    private ArrayList<Double> montosEspecificos;
    private double acumulado;
    
    FilaCobro(int dia, LocalDate fecha, String tramo, double almacenaje, ArrayList<Double> montosEspecificos, double acumulado){
        this.dia = dia;
        this.fecha = fecha;
        this.tramo = tramo;
        this.almacenaje = almacenaje;
        this.montosEspecificos = montosEspecificos;
        this.acumulado = acumulado;
    }
    
    double getAcumulado(){
        return acumulado;
    }
    
    public String toString(){
        return ""; //TODO
    }
}