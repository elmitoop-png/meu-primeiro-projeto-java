package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    public Connection getConnection() {
        try {
            // Substitua 'biblioteca' pelo nome do banco que você criou no MySQL
            // Substitua 'root' e 'suasenha' pelos seus dados do MySQL
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mural", "root", "root");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco de dados: ", e);
        }
    }
}