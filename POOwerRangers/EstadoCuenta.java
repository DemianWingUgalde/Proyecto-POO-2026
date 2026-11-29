import java.time.LocalDate;
import java.util.ArrayList;

public final class EstadoCuenta
{
    private String encabezado;
    private LocalDate fechaCorte;
    
    private ArrayList<Cargo> misCargos = new ArrayList<>();
    
    public EstadoCuenta(String encabezado, LocalDate fechaCorte){
        this.encabezado = encabezado;
        this.fechaCorte = fechaCorte;
    }
    
    public void agregarCargo(Cargo cargo){
        misCargos.add(cargo);
    }
    
    public double calcularTotalAdeudado(){
        return 0; //TODO
    }
    
    public String toString(){
        String texto = "";
        return texto; //TODO
    }
}