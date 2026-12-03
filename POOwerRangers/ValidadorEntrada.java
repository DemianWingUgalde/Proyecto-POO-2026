import java.time.LocalDate;

public class ValidadorEntrada
{
   public static final String PATRON_CORREO = "^[^@\s]+@[^@\s]+\\.[^@\s]+$"; // Hay que verificar si ese es el patrón. los \ son delicados
   public static final String PATRON_TELEFONO = "^\\d{8}$";
   public static final String PATRON_NUMERO_CONTENEDOR = "^[A-Z]{3}U\\d{7}$";
   public static final String PATRON_NUMERO_ONU = "^\\d{4}$";
   public static final double PESO_MAXIMO_20_PIES = 30480;
   public static final double PESO_MAXIMO_40_PIES = 32500;
   public static final double TEMPERATURA_MINIMA = -30;
   public static final double TEMPERATURA_MAXIMA = 30;
   public static final int CLASE_IMO_MINIMA = 1;
   public static final int CLASE_IMO_MAXIMA = 9;
   
   private ValidadorEntrada(){
   }
   
   public static String validarTextoObligatorio(String valor, String campo){
       return ""; //TODO
   }
   
   public static String validarCorreo(String valor){
       return ""; //TODO
   }
   
   public static String validarTelefono(String valor){
       return "";//TODO
   }
   
   public static String validarNumeroContenedor(String valor){
       return ""; //TODO
   }
   
   public static int validarTamano(String valor){
       return 0; //TODO
   }
   
   public static double validarPesoBruto(String valor, int tamanoPies){
       return 0; //TODO
   }
   
   public static LocalDate validarFecha(String valor, String campo){
       return null; //TODO
   }
   
   public static int validarCantidadBultos(String valor){
       return 0; //TODO
   }
   
   public static double validarTemperaturaConsigna(String valor){
       return 0; //TODO
   }
   
   public static int validarClaseImo(String valor){
       return 0; //TODO
   }
   
   public static String validarNumeroOnu(String valor){
       return ""; //TODO
   }
   
   public static TipoInspeccion validarTipoInspeccion(String valor){
       return null; //TODO
   }
   
   public static ResultadoInspeccion validarResultadoInspeccion(String valor){
       return null; //TODO
   }
   
   private static int convertirEntero(String valor, String campo){
       return 0; //TODO
   }
   
   private static double convertirDecimal(String valor, String campo){
       return 0; //TODO
   }
   
   private static void validarRango(double valor, double min, double max, String campo){
       //TODO
   }
   
   private static boolean cumplePatron(String valor, String patron){
       return true; //TODO
   }
}