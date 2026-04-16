package Ejercicio1;
public class Herramienta{
    public String codigo;
    public  String nombre;
    public String tipo;
    public float precioPorDia;

    // public Herramienta(String codigo, String nombre, String tipo, float precioPorDia){
    //     this.codigo = codigo;
    //     this.nombre = nombre;
    //     this.tipo = tipo;
    //     this.precioPorDia = precioPorDia;
    // }

    public float precio1(){
        return precioPorDia;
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