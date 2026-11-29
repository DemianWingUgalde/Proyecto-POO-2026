public final class TarifaAlmacenaje
{
    public static final int ULTIMO_DIA_LIBRE = 3;
    public static final int ULTIMO_DIA_TRAMO_1 = 10;
    public static final double TARIFA_TRAMO_1_20_PIES = 15.00;
    public static final double TARIFA_TRAMO_2_20_PIES = 30.00;
    public static final double FACTOR_40_PIES = 2.0;
    
    private TarifaAlmacenaje(){
    }
    
    double calcularTarifaDiaria(int dia, int tamanoPies){
        return 0; //TODO
    }
    
    String obtenerNombreTramo(int dia){
        return ""; //TODO
    }
}