/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

// [UBICACION-BIBLIOGRAFIA] Clase padre para herencia de bibliografia[cite: 5, 19]
public class Bibliografia {

    private String tipoBibliografia;
    private String autor;
    private String titulo;
    private int numeroEdicion;
    private String[] palabrasClave;
    private String descripcion;
    private String[] temasPrincipales;
    private int copiasExistentes;
    private int copiasDisponibles;

    public Bibliografia(String tipoBibliografia, String autor, String titulo, int numeroEdicion,
                        String[] palabrasClave, String descripcion, String[] temasPrincipales,
                        int copiasExistentes, int copiasDisponibles) {
        this.tipoBibliografia = tipoBibliografia;
        this.autor = autor;
        this.titulo = titulo;
        this.numeroEdicion = numeroEdicion;
        this.palabrasClave = palabrasClave;
        this.descripcion = descripcion;
        this.temasPrincipales = temasPrincipales;
        this.copiasExistentes = copiasExistentes;
        this.copiasDisponibles = copiasDisponibles;
    }

    public String getTipoBibliografia() { return tipoBibliografia; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public int getNumeroEdicion() { return numeroEdicion; }
    public void setNumeroEdicion(int numeroEdicion) { this.numeroEdicion = numeroEdicion; }

    public String[] getPalabrasClave() { return palabrasClave; }
    public void setPalabrasClave(String[] palabrasClave) { this.palabrasClave = palabrasClave; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String[] getTemasPrincipales() { return temasPrincipales; }
    public void setTemasPrincipales(String[] temasPrincipales) { this.temasPrincipales = temasPrincipales; }

    public int getCopiasExistentes() { return copiasExistentes; }
    public void setCopiasExistentes(int copiasExistentes) { this.copiasExistentes = copiasExistentes; }

    public int getCopiasDisponibles() { return copiasDisponibles; }
    public void setCopiasDisponibles(int copiasDisponibles) { this.copiasDisponibles = copiasDisponibles; }

    public String getFrecuenciaActual() { return ""; }
    public int getNumeroEjemplares() { return 0; }
    public String getAreaAcademica() { return ""; }
}