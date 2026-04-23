package br.com.loja.model;

public class Funcionario {
    private int idFuncionario; // Igual o funcionario do banco de dados
    private String nome;
    private String telefone;

    // Getters e Setters (O VS Code gera automático: Alt+Insert ou botão direito)
    public int getIdFuncionario() {return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) {this.idFuncionario = idFuncionario;}
    public String getNome() {return nome; }
    public void setNome(String nome) {this.nome = nome;}
    public String getTelefone() {return telefone;}
    public void setTelefone(String telefone) {this.telefone = telefone; }
}
