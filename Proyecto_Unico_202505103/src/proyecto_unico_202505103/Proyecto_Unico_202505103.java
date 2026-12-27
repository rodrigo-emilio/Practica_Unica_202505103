/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto_unico_202505103;

import interfaz.VentanaPrincipal;
import javax.swing.SwingUtilities;
import logica.SistemaBiblioteca;

// [UBICACION-ARRANQUE] Punto de entrada en NetBeans[cite: 18, 25, 30]
public class Proyecto_Unico_202505103 {

    public static void main(String[] argumentos) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                SistemaBiblioteca sistemaBiblioteca = new SistemaBiblioteca();
                VentanaPrincipal ventanaPrincipal = new VentanaPrincipal(sistemaBiblioteca);
                ventanaPrincipal.setVisible(true);
            } // fin de run
        }); // fin de invokeLater
    } // fin de main
} // fin de clase