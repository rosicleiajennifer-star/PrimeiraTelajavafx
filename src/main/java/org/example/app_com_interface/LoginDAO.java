package org.example.app_com_interface;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDAO {

    public boolean autenticar(String nomeDigitado, String senhaDigitada) {
        String sql = "SELECT senha FROM usuarios WHERE nome= ?";

        try (
                Connection conn = Databaseconfig.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, nomeDigitado);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String senhaDoBanco = rs.getString("senha");
                    if(senhaDigitada.equals(senhaDoBanco))
                        return true; //senha correta
                    else {
                        return false;//senha incorreta
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao autenticar usuário", e);
        }

        return false; // usuário não encontrado
    }


    / Senha que o usuário digitou no login
    String senhaDigitada = "minhaSenha123";

    // 'senhaDoBanco' é o hash que você recuperou do banco de dados
    String senhaDoBanco = "$2a$10$7...exemplo...hash";

if (BCrypt.checkpw(senhaDigitada, senhaDoBanco)) {
        System.out.println("Senha correta! Acesso permitido.");
    } else {
        System.out.println("Senha incorreta.");
    }










}
