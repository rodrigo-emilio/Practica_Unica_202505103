/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

// [UBICACION-BIBLIOGRAFIA] Subclase Libro[cite: 4, 19]
public class Libro extends Bibliografia {

    public Libro(String autor, String titulo, int numeroEdicion, String[] palabrasClave,
                 String descripcion, String[] temasPrincipales, int copiasExistentes,
                 int copiasDisponibles) {
        super("libro", autor, titulo, numeroEdicion, palabrasClave, descripcion,
              temasPrincipales, copiasExistentes, copiasDisponibles); //[cite: 4, 12]
    }
}