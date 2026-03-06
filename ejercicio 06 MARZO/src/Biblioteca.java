/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author APRENDIZ SENA
 */
import java.util.ArrayList;

public class Biblioteca {
    String nombre;
    ArrayList<Libro> coleccionLibros;
    ArrayList<Revista> coleccionRevistas;
    public Biblioteca(String nombre) {
        this.nombre = nombre;
        coleccionLibros = new ArrayList<>();
        coleccionRevistas = new ArrayList<>();
    }
    void añadirLibro(Libro libro) {
        coleccionLibros.add(libro);
    }
    void añadirRevista(Revista revista) {
        coleccionRevistas.add(revista);
    }
    void listarLibros() {
        for (int i = 0; i < coleccionLibros.size(); i++) {
            coleccionLibros.get(i).imprimir();
        }
    }
    void listarRevistas() {
        for (int i = 0; i < coleccionRevistas.size(); i++) {
            coleccionRevistas.get(i).imprimir();
        }
    }
}