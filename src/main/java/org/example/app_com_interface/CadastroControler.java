package org.example.app_com_interface;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.*;

import java.io.IOException;

public class CadastroControler {
        @FXML
        TextField campoUsuario;
        @FXML
        TextField campoMatricula;
        @FXML
        PasswordField campoSenha;
        @FXML
        PasswordField campoConfirmarSenha;
        @FXML
        Button btnVoltar;
        @FXML
        Button btnCriarConta;

        // Metodo chamado ao clicar no botao "VOLTAR"  no cadastre fxml
        @FXML
        protected void onvoltarClick() throws IOException {
                // ao clicar no botao, volto para a tela de login
                HelloApplication.trocadorDeTelas("hello-view.fxml");
        }

        @FXML
        public void oncadastrarClick(){

          // 1 le os valores digitados nos campos da tela
          // getText ()   retorna o conteudo atual do campo como string
          String usuario = campoUsuario.getText();
          String senha = campoSenha.getText();
          String confirmarSenha = campoConfirmarSenha.getText();

          // 2. validacao basica: verifica se algum campo esta vazio
                // isblank() retorna true se a string ftor vazia ou so estiver espacos
                if (usuario.isBlank() || senha.isBlank() || confirmarSenha.isBlank()){
                        // exibe uma janela de aviso para o usuario
                        Alert alerta = new Alert(Alert.AlertType.WARNING);
                        alerta.setTitle("campos obrigatorios");
                        alerta.setHeaderText(null);
                        alerta.setContentText("por favor, preencha  todos os campos antes de continuar ");
                        alerta.showAndWait();
                        // interrompe o metodo- nao é enviado para o banco de dados

                        return;
                }
        //verificar se senha e confirmar senha estao corretos
                if (senha == confirmarSenha){
                        Alert alerta = new Alert(Alert.AlertType.WARNING);
                        alerta.setTitle("senhas nao conferem");
                        alerta.setHeaderText(null);
                        alerta.setContentText("as senhas nao conferem, digite a senha novamente ");
                        alerta.showAndWait();

                }

                // 3 . cria uma instancia do cadastro
        }
    }
