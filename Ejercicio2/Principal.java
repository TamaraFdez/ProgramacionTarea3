package Ejercicio2;
public class Principal {
    public static void main(String[] args) {
        Herramienta H1 = new Herramienta();
        H1.modificarValores("Codigo1","herramienta 1","TIPO 1", 43.3f);
        System.out.println("El precio de "+ H1.verNombre() + " por dia es : "+ H1.precio1() +", 3 días son: " + H1.precioDias(3) + " Y finalmente el precio para 7 días es : " + H1.precioDias(7));
        Herramienta H2 = new Herramienta();
        H2.modificarValores("Codigo2", "herramienta 2","TIPO 2",20.35f);
        System.out.println("El precio de "+ H2.verNombre() + " por dia es : "+ H2.precio1() +", 3 días son: " + H2.precioDias(3) + " Y finalmente el precio para 7 días es : " + H2.precioDias(7));

    }

    
}

