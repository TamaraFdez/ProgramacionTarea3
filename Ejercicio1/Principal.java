package Ejercicio1;
public class Principal {
    public static void main(String[] args) {
        Herramienta H1 = new Herramienta();
        H1.codigo = "Codigo1";
        H1.nombre = "herramienta 1";
        H1.tipo = "TIPO 1";
        H1.precioPorDia = 43.3f;
        System.out.println("El precio de "+ H1.nombre + " por dia es : "+ H1.precio1() +", 3 días son: " + H1.precioDias(3) + " Y finalmente el precio para 7 días es : " + H1.precioDias(7));
        Herramienta H2 = new Herramienta();
        H2.codigo = "Codigo2";
        H2.nombre = "herramienta 2";
        H2.tipo = "TIPO 2";
        H2.precioPorDia = 20.35f;
        System.out.println("El precio de "+ H2.nombre + " por dia es : "+ H2.precio1() +", 3 días son: " + H2.precioDias(3) + " Y finalmente el precio para 7 días es : " + H2.precioDias(7));

    }

    
}

