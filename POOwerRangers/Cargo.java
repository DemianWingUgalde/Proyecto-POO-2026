import java.time.LocalDate;

public interface Cargo
{
    String obtenerDescripcion(LocalDate fechaCorte);
    
    double calcularMonto(LocalDate fechaCorte);
    
    boolean aplicaA(LocalDate fechaCorte);
}