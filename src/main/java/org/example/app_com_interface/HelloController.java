package org.example.app_com_interface;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import javax.swing.*;
import java.awt.*;

public class HelloController {
    @FXML
    TextField txtUsuario;
    @FXML
    passwordField txtSenha;
    @FXML
    Button btnLogin;
    @FXML
    Label labelLogin;


    @FXML
    protected void onButtonLoginClick(){
        loginDao usuario = new LoginDAO(){

         String usuarioDigitado = txtUsuario.getText();
         String senhaDigitada = txtSenha.getText();

         boolean autenticado = usuario.autenticar(usuarioDigitado,senhaDigitada);

         if (autenticado == true){
         labelLogin.setText("usuario ou senha incorretos");
         }

         else {
             labelLogin.setText("usuario ou senha incorretos");
            }
        }
    }




}
