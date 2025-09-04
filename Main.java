import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Registro de Carro ");
        System.out.print("Ingrese la marca del carro: ");
        String marcaCarro = sc.nextLine();
        System.out.print("Ingrese el modelo del carro: ");
        String modeloCarro = sc.nextLine();
        System.out.print("Ingrese el número de puertas del carro: ");
        int puertas = sc.nextInt();
        sc.nextLine(); 

        Carro carro = new Carro(marcaCarro, modeloCarro, puertas);

        System.out.println("\n=== Registro de Moto ===");
        System.out.print("Ingrese la marca de la moto: ");
        String marcaMoto = sc.nextLine();
        System.out.print("Ingrese el modelo de la moto: ");
        String modeloMoto = sc.nextLine();
        System.out.print("Ingrese el cilindraje de la moto (cc): ");
        int cilindraje = sc.nextInt();

        Moto moto = new Moto(marcaMoto, modeloMoto, cilindraje);

        System.out.println("\n Información del Carro ");
        carro.mostrarInfo();

        System.out.println("\n Información de la Moto ");
        moto.mostrarInfo();

        sc.close();
    }
}
