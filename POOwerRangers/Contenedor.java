import java.util.ArrayList;
import java.time.LocalDate;

public abstract class Contenedor implements Comparable, Cargo
{
    private String codigo;
    private String numeroContenedor;
    private int tamanoPies;
    private double pesoBrutoKg;
    private String naviera;
    private String descripcionMercancia;
    private LocalDate fechaIngreso;
    private EstadoContenedor estado;
    private LocalDate fechaDespacho;
    
    private Consignatario miConsignatario;
    private ArrayList<Inspeccion> misInspecciones = new ArrayList();
    
    protected Contenedor(String codigo, String numero, int tamanoPies, double pesoBrutoKg, String naviera, String descripcion, LocalDate fechaIngreso){
        this.codigo = codigo;
        numeroContenedor = numero;
        this.tamanoPies = tamanoPies;
        this.pesoBrutoKg = pesoBrutoKg;
        this.naviera = naviera;
        this.descripcionMercancia = descripcion;
        this.fechaIngreso = fechaIngreso;
    }
    
    public String getCodigo(){
        return codigo;
    }
    
    public boolean tieneNumero(String numero){
        return true; //TODO
    }
    
    public boolean estaEnPatio(){
        return true; //TODO
    }
    
    public boolean tieneConsignatario(){
        return miConsignatario != null;
    }
    
    void asignarConsignatario(Consignatario consignatario){
        miConsignatario = consignatario;
    }
    
    void quitarConsignatario(){
        miConsignatario = null;
    }
    
    public void registrarInspeccion(TipoInspeccion tipo, LocalDate fecha, ResultadoInspeccion resultado, String observaciones){
        misInspecciones.add(new Inspeccion(codigo, tipo, fecha, resultado, observaciones));
    }
    
    private String mostrarDatosInspeccion(TipoInspeccion tipo, LocalDate fecha, ResultadoInspeccion resultado, String observaciones){
        String texto = "Informacion de la nueva Inspeccion\n";
        texto += "Codigo: " + codigo + "\n";
        texto += "Número del contenedor: " + numeroContenedor + "\n";
        texto += "Tipo inspeccion: " + tipo.getNombre()+ "\n";
        texto += "Fecha de inspeccion" + "\n"; //En espera
        texto += "Resultado: " + "\n"; //EN espera
        texto += "Observaciones: " + "\n"; // En espera
        texto += "Costo de la inspección: " + tipo.getCosto() + "\n";
        return texto;
    }
    
    public final void despachar(LocalDate fechaDespacho){
        this.fechaDespacho = fechaDespacho;
    }
    
    private ArrayList<String> verificarReglasDespacho(LocalDate fechaDespacho){
        return new ArrayList<String>();// TODO
    }
    
    private Inspeccion obtenerInspeccionMasReciente(){
        Inspeccion reciente = null;
        for (Inspeccion inspeccion : misInspecciones){
            //TODO
        }
        return reciente;
    }
    
    protected boolean tieneInspeccionFisicaConforme(){
        return true; //TODO
    }
    
    protected String verificaRequisitoEspecificoDespacho(){
        return ""; //TODO
    }
    
    public final int calcularDiasPermanencia(LocalDate fechaCorte){
        return 0; //TODO
    }
    
    public final TablaCobro generarTablaCobro(LocalDate fechaCorte){
        return null; //TODO
    }
    
    public final double calcularMonto(LocalDate fechaCorte){
        return 0; //TODO
    }
    
    public final String obtenerDescripcion(LocalDate fechaCorte){
        return ""; //TODO
    }
    
    public final boolean aplicaA(LocalDate fechaCorte){
        return true; //TODO
    }
    
    public ArrayList<Cargo> obtenerCargos(){
        return null; //TODO
    }
    
    public String generarReporteTablaCobro(LocalDate fechaCorte){
        return ""; //TODO
    }
    
    public String generalInformacionDetallada(LocalDate fechaCorte){
        return ""; //TODO
    }
    
    public String generalResumen(){
        return ""; //TODO
    }
    
    public String generarComprobanteAsignacion(){
        return ""; //TODO
    }
    
    public String generarComprobanteDespacho(){
        return ""; //TODO
    }
    
    public boolean menorQue(Comparable obj){
        Contenedor otro = (Contenedor) obj;
        return true; //TODO
    }
    
    public String toString(){
        String texto = "Codigo: " + codigo + "\n";
        texto = "Número contenedor: " + numeroContenedor;
        texto = "Tamaño pies: " + tamanoPies; 
        texto = "Peso bruto: " + pesoBrutoKg + "kg\n";
        texto = "Naviera: " + naviera;
        texto = "Descripcion: " + descripcionMercancia;
        texto = "Fecha ingreso: " + fechaIngreso;
        if(miConsignatario == null) texto = "Sin consignatario\n";
        if (misInspecciones.isEmpty()) texto = "Sin inspecciones\n";
        return texto;
    }
    
    public abstract String obtenerTipo();
    
    protected abstract String obtenerDatosEspecificos();
    
    protected abstract double calcularCobroDiario(double amacenajeDelDia);
    
    protected abstract ArrayList<String> obtenerEncabezadosEspecificos();
    
    protected abstract ArrayList<Double> obtenerMontosEspecificos(double almacenajeDelDia);
}