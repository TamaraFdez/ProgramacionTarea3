package Ejercicio2;
public class Herramienta{
    private String codigo;
    private  String nombre;
    private String tipo;
    private float precioPorDia;
    public void modificarValores(String codigop, String nombrep, String tipop, float precioPorDiap){
        this.codigo = codigop;
        this.nombre = nombrep;
        this.tipo = tipop;
        this.precioPorDia = precioPorDiap;
    }
    // public Herramienta(String codigop, String nombrep, String tipop, float precioPorDiap){
    //     this.codigo = codigop;
    //     this.nombre = nombrep;
    //     this.tipo = tipop;
    //     this.precioPorDia = precioPorDiap;
    // }
    public String verCodigo(){
        return this.codigo;
    }
    public void cambiarCodigo(String codigop){
        this.codigo = codigop;
    }
    public String verNombre(){
        return this.nombre;
    }
    public void cambiarNombre(String nombrep){
        this.nombre = nombrep;
    }
    public String verTipo(){
        return this.tipo;
    }
    public void cambiarTipo(String tipop){
        this.tipo = tipop;
    }

    public float precio1(){
        return precioPorDia;
    }
    public void cambiarPrecioPorDia(float preciop){
        this.precioPorDia = preciop;
    }
    
    public float precioDias(int dias){
        float total= precioPorDia*dias;
      
        if(dias >= 2 && dias <=6){
            return total - (float)0.10*total;
        }
       
       if(dias >6){
        return total - (float)0.30*total;
       }
        return total;
    }
}