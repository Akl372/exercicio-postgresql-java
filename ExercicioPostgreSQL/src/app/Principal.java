package app;

import java.util.List;
import java.util.Scanner;

import dao.PessoaDAO;
import model.Pessoa;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PessoaDAO dao = new PessoaDAO();

        int op;

        do {

            System.out.println("1 - Listar");
            System.out.println("2 - Inserir");
            System.out.println("3 - Excluir");
            System.out.println("4 - Atualizar");
            System.out.println("0 - Sair");

            op = sc.nextInt();

            if (op == 1) {

                List<Pessoa> lista = dao.listar();

                for (Pessoa p : lista) {
                    System.out.println(p.getId() + " - " + p.getNome() + " - " + p.getIdade());
                }

            }

            if (op == 2) {

                sc.nextLine();

                System.out.println("Nome:");
                String nome = sc.nextLine();

                System.out.println("Idade:");
                int idade = sc.nextInt();

                Pessoa p = new Pessoa(nome, idade);
                dao.inserir(p);

            }

            if (op == 3) {

                System.out.println("ID para excluir:");
                int id = sc.nextInt();

                dao.excluir(id);

            }

            if (op == 4) {

                System.out.println("ID:");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.println("Novo nome:");
                String nome = sc.nextLine();

                System.out.println("Nova idade:");
                int idade = sc.nextInt();

                Pessoa p = new Pessoa(nome, idade);
                p.setId(id);

                dao.atualizar(p);

            }

        } while (op != 0);

        sc.close();
    }
}