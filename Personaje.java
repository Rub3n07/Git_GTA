import java.util.Scanner;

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

 public void ganarDinero () {
    //Añade una línea para modificar la variable
    dinero += 250;
    // Añade una línea para escribir la frase final
    System.out.println(nom + " gana 250$ !");
}

public void cambiarNombre() {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Introduce el nuevo nombre: ");
    String nuevoNombre = scanner.nextLine();

    System.out.println("El nombre del personaje " + nom + " ahora es " + nuevoNombre);
    this.nom = nuevoNombre;
}

 public static void main(String[] args) {
 Personaje jugador = new Personaje("Franklin", 500);
 jugador.mostrarInfo();
 jugador.ganarDinero();
 jugador.cambiarNombre();
 }
}