public class Personaje {
    private String nom;
    private int dinero;

    public Personaje(String nom, int dinero) {
        this.nom = nom;
        this.dinero = dinero;
    }

    public void mostrarInfo() {
        System.out.println(nom + " tiene " + dinero + "$.");
    }

    public static void main(String[] args) {
        Personaje jugador = new Personaje("Franklin", 500);
        jugador.mostrarInfo();
        jugador.ganarDinero();
    }

    public void ganarDinero(){
        dinero+=250;
        System.out.println(nom+ " gana 250$!");
    }
}

