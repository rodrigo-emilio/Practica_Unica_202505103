/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

// [UBICACION-BIBLIOGRAFIA] Subclase Tesis[cite: 5, 19]
public class Tesis extends Bibliografia {

    private String areaAcademica;

    public Tesis(String autor, String titulo, int numeroEdicion, String[] palabrasClave,
                 String descripcion, String[] temasPrincipales, String areaAcademica,
                 int copiasExistentes, int copiasDisponibles) {
        super("tesis", autor, titulo, numeroEdicion, palabrasClave, descripcion,
              temasPrincipales, copiasExistentes, copiasDisponibles); //[cite: 5, 12]
        this.areaAcademica = areaAcademica;
    }

    @Override
    public String getAreaAcademica() { return areaAcademica; }
    public void setAreaAcademica(String areaAcademica) { this.areaAcademica = areaAcademica; }
}
