package org.example.app_com_interface;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class HelloController {
    @FXML
    TextField txtUsuario;
    @FXML
    PasswordField txtSenha;
    @FXML
    Button btnLogin;
    @FXML
    Label labelLogin;


        @FXML
        protected void onButtonLoginClick() throws IOException {
            LoginDAO usuario = new LoginDAO();

            String usuarioDigitado = txtUsuario.getText();
            String senhaDigitada = txtSenha.getText();

            boolean autenticado = usuario.autenticar(usuarioDigitado, senhaDigitada);
            if (autenticado == true) {
                labelLogin.setText("usuario ou senha incorretos");
            }
            else {
                labelLogin.setText("usuario ou senha incorretos");
            }
        }
         @FXML
        protected void irparaTelacadastro() throws IOException {
             // chama o metodo da aplication para trocar a cena
        HelloApplication.trocadorDeTelas("Cadastro.fxml");
        }
}
