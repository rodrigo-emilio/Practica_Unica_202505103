/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import modelo.Bibliografia;
import modelo.Usuario;

// [UBICACION-SISTEMA] Arreglos primitivos y precarga de administrador[cite: 6, 18, 19, 20]
public class SistemaBiblioteca {

    private Usuario[] usuariosRegistrados;
    private int cantidadUsuarios;

    private Bibliografia[] bibliografiasRegistradas;
    private int cantidadBibliografias;

    private Usuario usuarioEnSesion;

    public SistemaBiblioteca() {
        this.usuariosRegistrados = new Usuario[50]; //[cite: 18, 19]
        this.cantidadUsuarios = 0;

        this.bibliografiasRegistradas = new Bibliografia[200]; //[cite: 18, 19]
        this.cantidadBibliografias = 0;

        precargarAdministrador();
    }

    private void precargarAdministrador() {
        Usuario administrador = new Usuario("admin", "admin", "", "admin", "admin", "admin"); //[cite: 6]
        usuariosRegistrados[cantidadUsuarios] = administrador;
        cantidadUsuarios++;
    }

    public Usuario[] getUsuariosRegistrados() { return usuariosRegistrados; }
    public int getCantidadUsuarios() { return cantidadUsuarios; }

    public Bibliografia[] getBibliografiasRegistradas() { return bibliografiasRegistradas; }
    public int getCantidadBibliografias() { return cantidadBibliografias; }

    public Usuario getUsuarioEnSesion() { return usuarioEnSesion; }
    public void setUsuarioEnSesion(Usuario usuarioEnSesion) { this.usuarioEnSesion = usuarioEnSesion; }

    public boolean existeUsuarioPorIdentificador(String identificadorBuscado) {
        for (int indice = 0; indice < cantidadUsuarios; indice++) {
            Usuario usuarioActual = usuariosRegistrados[indice];
            if (usuarioActual != null && usuarioActual.getIdentificador().equals(identificadorBuscado)) {
                return true;
            }
        }
        return false;
    }

    public Usuario buscarUsuarioPorIdentificador(String identificadorBuscado) {
        for (int indice = 0; indice < cantidadUsuarios; indice++) {
            Usuario usuarioActual = usuariosRegistrados[indice];
            if (usuarioActual != null && usuarioActual.getIdentificador().equals(identificadorBuscado)) {
                return usuarioActual;
            }
        }
        return null;
    }

    public Usuario validarIngreso(String identificadorOusuario, String contrasenaIngresada) {
        for (int indice = 0; indice < cantidadUsuarios; indice++) {
            Usuario usuarioActual = usuariosRegistrados[indice];
            if (usuarioActual != null
                    && (usuarioActual.getIdentificador().equals(identificadorOusuario)
                    || usuarioActual.getNombreUsuario().equals(identificadorOusuario))) {
                if (usuarioActual.getContrasena().equals(contrasenaIngresada)) {
                    return usuarioActual;
                }
                return null;
            }
        }
        return null;
    }

    public boolean registrarUsuario(Usuario nuevoUsuario) {
        if (nuevoUsuario == null
                || cantidadUsuarios >= usuariosRegistrados.length
                || existeUsuarioPorIdentificador(nuevoUsuario.getIdentificador())) {
            return false;
        }
        usuariosRegistrados[cantidadUsuarios] = nuevoUsuario;
        cantidadUsuarios++;
        return true;
    }

    public boolean eliminarUsuarioPorIdentificador(String identificadorBuscado) {
        if ("admin".equals(identificadorBuscado)) {
            return false;
        }
        for (int indice = 0; indice < cantidadUsuarios; indice++) {
            Usuario usuarioActual = usuariosRegistrados[indice];
            if (usuarioActual != null && usuarioActual.getIdentificador().equals(identificadorBuscado)) {
                for (int desplazamiento = indice; desplazamiento < cantidadUsuarios - 1; desplazamiento++) {
                    usuariosRegistrados[desplazamiento] = usuariosRegistrados[desplazamiento + 1];
                }
                usuariosRegistrados[cantidadUsuarios - 1] = null;
                cantidadUsuarios--;
                return true;
            }
        }
        return false;
    }

    public boolean registrarBibliografia(Bibliografia nuevaBibliografia) {
        if (nuevaBibliografia == null || cantidadBibliografias >= bibliografiasRegistradas.length) {
            return false;
        }
        bibliografiasRegistradas[cantidadBibliografias] = nuevaBibliografia;
        cantidadBibliografias++;
        return true;
    }
}