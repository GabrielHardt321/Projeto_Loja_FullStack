package br.com.loja.factory;

import java.sql.Connection; // Classe do java para conexão
import java.sql.DriverManager; // Gerenciador de drivers (usa o seu .jar)
import java.sql.SQLException; // Para tratar erros do banco

public class ConnectionFactory {

    // 1. Caminho do banco (localhost é o seu PC, 3306 é a porta padrão)
    private static final String URL = "jdbc:mysql://localhost:3306/lojasystema";
 
    // 2. Usuário do seu MySQL(geralmente é root)
    private static final String USER = "root";

    // 3. A SENHA que você definiu quando instalou o MySQL
    private static final String PASS = "";

    public static Connection conectar() throws Exception{
        // Isso avisa ao Java para usar aquele arquivo .jar que você baixou
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Tenta estabelecer a conexão e  a devolve pronta para uso
        return DriverManager.getConnection(URL, USER, PASS);
    }
}