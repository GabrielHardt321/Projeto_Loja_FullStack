package br.com.loja.main;
import br.com.loja.dao.FuncionarioDAO;
import br.com.loja.model.Funcionario;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        String nome;
        String telefone;

        for(int i = 0; i <= 2; i++){
            System.out.println("Insira o nome do Funcionario: " );
            nome = cin.nextLine();

            System.out.println("Insira telefone do Funcionario: ");
            telefone = cin.nextLine();

            //Criando o funcionario
            Funcionario f = new Funcionario();
            f.setNome(nome);
            f.setTelefone(telefone);

            //Executando o cadastro
            FuncionarioDAO dao = new FuncionarioDAO();
            dao.cadastrar(f);
        }


        System.out.println("Teste finalizado. verifique o MySQL");
    }
}
