import java.util.ArrayList;
import java.util.Scanner;

public class GestorMediateca {

    private static ArrayList<ItemBiblioteca> catalogo = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;
        do {
            System.out.println("MENU");
            System.out.println("1. Mostrar catalogo");
            System.out.println("2. Añadir nuevo item");
            System.out.println("3. Modificar titulo");
            System.out.println("4. Prestar item");
            System.out.println("5. Devolver item");
            System.out.println("6. Salir");
            System.out.print("Elija una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    mostrarCatalogo();
                    break;
                case 2:
                    anadirNuevoItem();
                    break;
                case 3:
                    modificarTitulo();
                    break;
                case 4:
                    prestarItem();
                    break;
                case 5:
                    devolverItem();
                    break;
                case 6:
                    System.out.println("Salir");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        } while (opcion != 6);
    }

    // mostrar catalogo
    private static void mostrarCatalogo() {
        if (catalogo.isEmpty()) {
            System.out.println("Lista vacia");
        } else {
            for (ItemBiblioteca item : catalogo) {
                System.out.println(item.toString());
            }
        }
    }

    // añadir nuevo item
    private static void anadirNuevoItem() {
        System.out.println("Tipo de material que se va a registrar:");
        System.out.println("1. Libro");
        System.out.println("2. Revista");
        System.out.println("3. DVD");
        System.out.print("Elige una opcion: ");

        int numero = sc.nextInt();
        sc.nextLine();

        System.out.print("Ingrese el ID: ");
        String id = sc.nextLine();

        System.out.print("Ingrese el titulo: ");
        String titulo = sc.nextLine();

        switch (numero) {
            case 1:
                System.out.print("Autor: ");
                String autor = sc.nextLine();
                catalogo.add(new Libro(id, titulo, autor));
                System.out.println("Libro añadido");
                break;

            case 2:
                System.out.print("Numero de edicion: ");
                int edicion = sc.nextInt();
                sc.nextLine();
                catalogo.add(new Revista(id, titulo, edicion));
                System.out.println("Revista añadida");
                break;

            case 3:
                System.out.print("Director: ");
                String director = sc.nextLine();
                catalogo.add(new Dvd(id, titulo, director));
                System.out.println("DVD añadido");
                break;

            default:
                System.out.println("Opcion no valida");
        }
    }

    private static void modificarTitulo() {
        System.out.println("Metodo modificarTitulo pendiente");
    }

    private static void prestarItem() {
        System.out.println("Metodo prestarItem pendiente");
    }

    private static void devolverItem() {
        System.out.println("Metodo devolverItem pendiente");
    }
}