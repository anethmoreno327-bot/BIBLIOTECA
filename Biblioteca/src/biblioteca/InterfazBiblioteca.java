/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;
import java.util.Scanner;
/**
 *
 * @author aneth
 */
public class InterfazBiblioteca {

    private Controlador controlador = new Controlador();
    private Scanner sc = new Scanner(System.in);

    public void menu() {
        int opcion;

        do {
            System.out.println("\n--- BIBLIOTECA ---");
            System.out.println("1. Agregar libro");
            System.out.println("2. Buscar libro");
            System.out.println("3. Eliminar libro");
            System.out.println("4. Listar libros");
            System.out.println("5. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // 🔥 importante

            switch (opcion) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    controlador.agregar(titulo, autor);
                    break;

                case 2:
                    System.out.print("Título a buscar: ");
                    controlador.buscar(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Título a eliminar: ");
                    controlador.eliminar(sc.nextLine());
                    break;

                case 4:
                    controlador.listar();
                    break;
            }

        } while (opcion != 5);
    }
}