/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

// [UBICACION-BIBLIOGRAFIA] Subclase Revista[cite: 4, 5, 19]
public class Revista extends Bibliografia {

    private String frecuenciaActual;
    private int numeroEjemplares;

    public Revista(String autor, String titulo, int numeroEdicion, String[] palabrasClave,
                   String descripcion, String[] temasPrincipales, String frecuenciaActual,
                   int numeroEjemplares, int copiasExistentes, int copiasDisponibles) {
        super("revista", autor, titulo, numeroEdicion, palabrasClave, descripcion,
              temasPrincipales, copiasExistentes, copiasDisponibles); //[cite: 4, 5, 12]
        this.frecuenciaActual = frecuenciaActual;
        this.numeroEjemplares = numeroEjemplares;
    }

    @Override
    public String getFrecuenciaActual() { return frecuenciaActual; }
    public void setFrecuenciaActual(String frecuenciaActual) { this.frecuenciaActual = frecuenciaActual; }

    @Override
    public int getNumeroEjemplares() { return numeroEjemplares; }
    public void setNumeroEjemplares(int numeroEjemplares) { this.numeroEjemplares = numeroEjemplares; }
}