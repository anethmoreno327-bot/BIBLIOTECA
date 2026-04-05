/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

/**
 *
 * @author aneth
 */
public class Controlador {

    private BibliotecaDAO biblioteca;

    public Controlador() {
        biblioteca = new BibliotecaDAO();
    }

    public void agregar(String titulo, String autor) {
        biblioteca.agregarLibro(titulo, autor);
    }

    public void eliminar(String titulo) {
        biblioteca.eliminarLibro(titulo);
    }

    public void buscar(String titulo) {
        biblioteca.buscarLibro(titulo);
    }

    public void listar() {
        biblioteca.listarLibros();
    }
}