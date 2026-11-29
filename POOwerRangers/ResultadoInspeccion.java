
public enum ResultadoInspeccion
{
    CONFORME("Conforme"),
    NO_CONFORME("No conforme");
    private String nombre;
    
    private ResultadoInspeccion(String nombre){
        this.nombre = nombre;
    }
    
    public String toString(){
        String texto = ""; //TODO
        return texto;
    }
}