/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import javax.swing.*;
import LogicaNegocioNombre.Persona_Nom_Ced;
import vistaNombre.LoginView;

/**
 * Controlador que gestiona el inicio de sesión.
 * Autor: Daniel Sequeda
 */
public class logincontroler {

    private LoginView loginView;

    public logincontroler(LoginView loginView) {
        this.loginView = loginView;

        
        this.loginView.addLoginListener(e -> validarAcceso());
    }

    private void validarAcceso() {
        String usuario = loginView.getUsuario();
        String pass = loginView.getPassword();

        if (usuario.equals("admin") && pass.equals("admin")) {
            JOptionPane.showMessageDialog(null, "Acceso correcto");
            
            Persona_Nom_Ced persona = new Persona_Nom_Ced(
                    "Daniel", "Sequeda", 123456789, 25, "Masculino", "daniel@goku.com");

            JOptionPane.showMessageDialog(null,
                    "Información del usuario:\n\n" + persona.mostrarInformacion());

            loginView.setVisible(false);
        } else {
            JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
        }
    }
}



