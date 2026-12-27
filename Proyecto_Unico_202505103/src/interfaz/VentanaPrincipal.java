/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaz;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import logica.SistemaBiblioteca;
import modelo.Usuario;

// [UBICACION-PRINCIPAL] Pantalla principal con Login, Logout, Biblioteca, Admin, Bibliografía, About y noticias
public class VentanaPrincipal extends JFrame {

    private SistemaBiblioteca sistemaBiblioteca;

    private JPanel barraSuperior;
    private JButton botonBiblioteca;
    private JButton botonPanelAdmin;
    private JButton botonBibliografia;
    private JButton botonIngreso;
    private JButton botonCerrarSesion;
    private JButton botonAcercaDe;
    private JLabel etiquetaEstadoUsuario;

    public VentanaPrincipal(SistemaBiblioteca sistemaBiblioteca) {
        this.sistemaBiblioteca = sistemaBiblioteca;
        configurarVentana();
        inicializarComponentes();
        actualizarEstadoSesion();
    }

    private void configurarVentana() {
        setTitle("IPC1_Proyecto1");
        setSize(860, 560);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(Color.WHITE);
    }

    private void inicializarComponentes() {
        Color azulInstitucional = new Color(66, 128, 196);

        barraSuperior = new JPanel();
        barraSuperior.setLayout(null);
        barraSuperior.setBackground(azulInstitucional);
        barraSuperior.setBounds(0, 0, 860, 62);
        add(barraSuperior);

        etiquetaEstadoUsuario = new JLabel("Sesión: Invitado");
        etiquetaEstadoUsuario.setForeground(Color.WHITE);
        etiquetaEstadoUsuario.setFont(new Font("Arial", Font.BOLD, 13));
        etiquetaEstadoUsuario.setBounds(20, 18, 250, 26);
        barraSuperior.add(etiquetaEstadoUsuario);

        botonBiblioteca = new JButton("Biblioteca");
        botonBiblioteca.setBounds(280, 14, 96, 34);
        barraSuperior.add(botonBiblioteca);

        botonPanelAdmin = new JButton("Admin");
        botonPanelAdmin.setBounds(384, 14, 80, 34);
        barraSuperior.add(botonPanelAdmin);

        botonBibliografia = new JButton("Bibliografía");
        botonBibliografia.setBounds(472, 14, 108, 34);
        barraSuperior.add(botonBibliografia);

        botonIngreso = new JButton("Login");
        botonIngreso.setBounds(588, 14, 86, 34);
        barraSuperior.add(botonIngreso);

        botonCerrarSesion = new JButton("Logout");
        botonCerrarSesion.setBounds(682, 14, 90, 34);
        barraSuperior.add(botonCerrarSesion);

        JLabel etiquetaLogo = new JLabel();
        etiquetaLogo.setBounds(30, 82, 140, 140);
        cargarImagenEscalada(etiquetaLogo, "/imagen/logo_usac.png", "USAC");
        add(etiquetaLogo);

        JLabel etiquetaUniversidad = new JLabel("USAC");
        etiquetaUniversidad.setFont(new Font("Arial", Font.BOLD, 44));
        etiquetaUniversidad.setForeground(new Color(12, 46, 86));
        etiquetaUniversidad.setBounds(185, 88, 300, 52);
        add(etiquetaUniversidad);

        JLabel etiquetaSubtitulo = new JLabel("TRICENTENARIA - Universidad de San Carlos de Guatemala");
        etiquetaSubtitulo.setFont(new Font("Arial", Font.BOLD, 15));
        etiquetaSubtitulo.setForeground(new Color(12, 46, 86));
        etiquetaSubtitulo.setBounds(188, 142, 480, 25);
        add(etiquetaSubtitulo);

        JPanel panelNoticias = new JPanel();
        panelNoticias.setLayout(null);
        panelNoticias.setBackground(azulInstitucional);
        panelNoticias.setBounds(0, 240, 860, 215);
        add(panelNoticias);

        JLabel etiquetaImagenFeria = new JLabel();
        etiquetaImagenFeria.setBounds(22, 18, 435, 178);
        cargarImagenEscalada(etiquetaImagenFeria, "/imagen/feria_libros.png", "Feria de Libros");
        panelNoticias.add(etiquetaImagenFeria);

        JLabel tituloNoticias = new JLabel("NOTICIAS:");
        tituloNoticias.setForeground(Color.WHITE);
        tituloNoticias.setFont(new Font("Arial", Font.BOLD, 20));
        tituloNoticias.setBounds(482, 22, 320, 30);
        panelNoticias.add(tituloNoticias);

        JLabel lineaUno = new JLabel("Ven a nuestra 7ma feria de libros.");
        lineaUno.setForeground(Color.WHITE);
        lineaUno.setFont(new Font("Arial", Font.PLAIN, 18));
        lineaUno.setBounds(482, 66, 350, 28);
        panelNoticias.add(lineaUno);

        JLabel lineaDos = new JLabel("Lunes-Viernes: 8:00 - 5:00 pm");
        lineaDos.setForeground(Color.WHITE);
        lineaDos.setFont(new Font("Arial", Font.PLAIN, 18));
        lineaDos.setBounds(482, 106, 350, 28);
        panelNoticias.add(lineaDos);

        JLabel lineaTres = new JLabel("No te quedes sin el tuyo!!!!");
        lineaTres.setForeground(Color.WHITE);
        lineaTres.setFont(new Font("Arial", Font.PLAIN, 18));
        lineaTres.setBounds(482, 150, 350, 28);
        panelNoticias.add(lineaTres);
        
        botonAcercaDe = new JButton("About");
        botonAcercaDe.setBounds(30, 474, 115, 36);
        add(botonAcercaDe);

        botonBiblioteca.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                VentanaBibliotecaUsuario dialogoBiblio = new VentanaBibliotecaUsuario(
                        VentanaPrincipal.this, sistemaBiblioteca);
                dialogoBiblio.setVisible(true);
            }
        });

        botonPanelAdmin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                VentanaAdministrador dialogoAdmin = new VentanaAdministrador(
                        VentanaPrincipal.this, sistemaBiblioteca);
                dialogoAdmin.setVisible(true);
            }
        });

        botonBibliografia.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                VentanaBibliografia dialogoBibliografia = new VentanaBibliografia(
                        VentanaPrincipal.this, sistemaBiblioteca);
                dialogoBibliografia.setVisible(true);
            }
        });

        botonIngreso.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                VentanaIngreso dialogoIngreso = new VentanaIngreso(
                        VentanaPrincipal.this, sistemaBiblioteca);
                dialogoIngreso.setVisible(true);
                actualizarEstadoSesion();
            }
        });

        botonCerrarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                cerrarSesionActual();
            }
        });

        botonAcercaDe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                mostrarAcercaDe();
            }
        });
    }

    private void cargarImagenEscalada(JLabel destino, String rutaRecurso, String textoRespaldo) {
        URL ubicacion = getClass().getResource(rutaRecurso);
        if (ubicacion != null) {
            ImageIcon iconoOriginal = new ImageIcon(ubicacion);
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(
                    destino.getWidth(), destino.getHeight(), Image.SCALE_SMOOTH);
            destino.setIcon(new ImageIcon(imagenEscalada));
        } else {
            destino.setHorizontalAlignment(SwingConstants.CENTER);
            destino.setOpaque(true);
            destino.setBackground(new Color(235, 240, 248));
            destino.setText(textoRespaldo);
        }
    }

    public void actualizarEstadoSesion() {
        Usuario usuarioActual = sistemaBiblioteca.getUsuarioEnSesion();
        if (usuarioActual == null) {
            etiquetaEstadoUsuario.setText("Sesión: Invitado");
            botonBiblioteca.setVisible(false);
            botonPanelAdmin.setVisible(false);
            botonBibliografia.setVisible(false);
            botonIngreso.setEnabled(true);
            botonCerrarSesion.setEnabled(false);
        } else {
            etiquetaEstadoUsuario.setText(
                    "Sesión: " + usuarioActual.getNombre() + " (" + usuarioActual.getRol() + ")"
            );
            boolean esAdmin = "admin".equalsIgnoreCase(usuarioActual.getRol());
            botonBiblioteca.setVisible(true);
            botonPanelAdmin.setVisible(esAdmin);
            botonBibliografia.setVisible(esAdmin);
            botonIngreso.setEnabled(false);
            botonCerrarSesion.setEnabled(true);
        }
    }

    private void cerrarSesionActual() {
        sistemaBiblioteca.setUsuarioEnSesion(null);
        actualizarEstadoSesion();
        JOptionPane.showMessageDialog(
                this,
                "Se cerró la sesión correctamente.",
                "Logout",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void mostrarAcercaDe() {
        String mensaje = "Sistema de Biblioteca - USAC\n"
                + "Curso: IPC1 (Sección A) - Escuela de Vacaciones Diciembre 2026\n"
                + "Catedrático: Ing. Neftali De Jesús Calderón Méndez\n"
                + "Tutor Académico: Williams Bramlley Constanza Oscal";
        JOptionPane.showMessageDialog(this, mensaje, "About", JOptionPane.INFORMATION_MESSAGE);
    }
}