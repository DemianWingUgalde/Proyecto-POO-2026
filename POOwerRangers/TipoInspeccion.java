
public enum TipoInspeccion
{
    DOCUMENTAL("documental",25),
    FISICA("física",120.00),
    ESCANER("con escáner", 60.00);
    private String nombre;
    private double costo;
    
    private TipoInspeccion(String nombre, double costo){
        this.nombre = nombre;
        this.costo = costo;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public double getCosto(){
        return costo;
    }
}