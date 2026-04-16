package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RecadoDAO {
    public void enviarRecado(Recado recado) {
        String sql = "INSERT INTO recados (nome, mensagem) VALUES (?, ?)";

        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, recado.getNome());     // Substitui o 1º '?' pelo nome
            stmt.setString(2, recado.getMensagem()); // Substitui o 2º '?' pela mensagem

            stmt.execute();
            System.out.println("✅ Recado enviado!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
