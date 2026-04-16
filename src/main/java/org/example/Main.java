package org.example;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args){
        Recado meuRecado = new Recado("Khalyl", "OLA, EU CONSEGUI");
        RecadoDAO dao = new RecadoDAO();

        try {
            dao.enviarRecado(meuRecado);
            System.out.println("Recado enviaado com sucesso!");
        }catch (Exception e){
            System.err.println("Erro ao enviar o recado");
            e.printStackTrace();
        }
    }
}