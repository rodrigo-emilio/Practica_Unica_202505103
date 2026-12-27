/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

// [UBICACION-USUARIO] Representa a un usuario del sistema
public class Usuario {

    private String identificador;
    private String nombre;
    private String apellido;
    private String nombreUsuario;
    private String rol;
    private String contrasena;

    // [UBICACION-USUARIO] Arreglo primitivo de bibliografia asociada
    private Bibliografia[] bibliografiaPersonal;
    private int cantidadAsociada;

    public Usuario(String identificador, String nombre, String apellido, String nombreUsuario,
                   String rol, String contrasena) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.apellido = apellido;
        this.nombreUsuario = nombreUsuario;
        this.rol = rol;
        this.contrasena = contrasena;
        this.bibliografiaPersonal = new Bibliografia[50];
        this.cantidadAsociada = 0;
    }

    public String getIdentificador() { return identificador; }
    public void setIdentificador(String identificador) { this.identificador = identificador; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public Bibliografia[] getBibliografiaPersonal() { return bibliografiaPersonal; }
    public int getCantidadAsociada() { return cantidadAsociada; }

    public boolean agregarBibliografia(Bibliografia elemento) {
        if (elemento == null || cantidadAsociada >= bibliografiaPersonal.length) {
            return false;
        }
        bibliografiaPersonal[cantidadAsociada] = elemento;
        cantidadAsociada++;
        return true;
    }

    public boolean eliminarBibliografia(String autorBuscado, String tituloBuscado) {
        for (int indice = 0; indice < cantidadAsociada; indice++) {
            Bibliografia elementoActual = bibliografiaPersonal[indice];
            if (elementoActual != null
                    && elementoActual.getAutor().equalsIgnoreCase(autorBuscado)
                    && elementoActual.getTitulo().equalsIgnoreCase(tituloBuscado)) {
                for (int desplazamiento = indice; desplazamiento < cantidadAsociada - 1; desplazamiento++) {
                    bibliografiaPersonal[desplazamiento] = bibliografiaPersonal[desplazamiento + 1];
                }
                bibliografiaPersonal[cantidadAsociada - 1] = null;
                cantidadAsociada--;
                return true;
            }
        }
        return false;
    }

 public Bibliografia[] getBibliografiasPrestadas() {
    return bibliografiaPersonal;
}
}