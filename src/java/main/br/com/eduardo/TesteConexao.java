package br.com.eduardo;

import java.sql.Connection;
import br.com.eduardo.dao.jdbc.ConnectionFactory;

public class TesteConexao {
    public static void main(String[] args) {
        try {
            Connection conn = ConnectionFactory.getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("Conexão estabelecida com sucesso!");
            } else {
                System.out.println("Falha na conexão.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}