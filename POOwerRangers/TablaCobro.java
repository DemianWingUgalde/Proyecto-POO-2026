import java.util.ArrayList;
import java.time.LocalDate;

public final class TablaCobro
{
    private ArrayList<String> encabezados;
    private ArrayList<FilaCobro> misFilas = new ArrayList<>();
    
    TablaCobro(ArrayList<String> encabezadosEspecificos){
        encabezados = encabezadosEspecificos;
    }
    
    void agregarFila(int dia, LocalDate fecha, String tramo, double almacenaje, ArrayList<Double> montosEspecificos, double acumulado){
        misFilas.add(new FilaCobro(dia, fecha, tramo, almacenaje, montosEspecificos, acumulado));
    }
    
    public double calcularTotal(){
        return 0; //TODO
    }
    
    public String toString(){
        return ""; //TODO
    }
}