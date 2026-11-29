
public enum EstadoContenedor
{
    EN_PATIO("EN patio"),
    DESPACHADO("DESPACHADO");
    private String nombre;
    
    private EstadoContenedor(String nombre){
        this.nombre = nombre;
    }
    
    public String toString(){
        return ""; //TODO
    }
}