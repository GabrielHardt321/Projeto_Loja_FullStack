package br.com.loja.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import br.com.loja.factory.ConnectionFactory;
import br.com.loja.model.Funcionario;

public class FuncionarioDAO {
    public void cadastrar(Funcionario funcionario) {
        // SQL exatamente como a tabela no mySQL
        String sql = "INSERT INTO funcionario (nome, telefone) VALUES (?, ?)";

        try (Connection conn = ConnectionFactory.conectar();
        PreparedStatement pstm = conn.prepareStatement(sql)) {

            pstm.setString(1, funcionario.getNome());
            pstm.setString(2, funcionario.getTelefone());

            pstm.execute();
            System.out.println("Funcionario " + funcionario.getNome() + " cadastrado!");
        } catch (Exception e) {
            System.out.println("Erro no banco: " + e.getMessage());
        }
    }
}
