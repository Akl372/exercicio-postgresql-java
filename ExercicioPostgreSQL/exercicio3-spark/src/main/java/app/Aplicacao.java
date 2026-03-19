package app;

import static spark.Spark.*;

import java.util.List;

import dao.PessoaDAO;
import model.Pessoa;

public class Aplicacao {

    public static void main(String[] args) {

        port(4570);
        staticFiles.location("/public");

        get("/", (req, res) -> {
            res.redirect("/index.html");
            return null;
        });

        post("/inserir", (req, res) -> {
            String nome = req.queryParams("nome");
            int idade = Integer.parseInt(req.queryParams("idade"));

            Pessoa p = new Pessoa(nome, idade);
            PessoaDAO dao = new PessoaDAO();
            dao.inserir(p);

            res.redirect("/listar");
            return null;
        });

        get("/listar", (req, res) -> {
            PessoaDAO dao = new PessoaDAO();
            List<Pessoa> lista = dao.listar();

            String html = "<html><head><meta charset='UTF-8'><title>Lista de Pessoas</title></head><body>";
            html += "<h1>Lista de Pessoas</h1>";
            html += "<a href='/index.html'>Voltar para cadastro</a><br><br>";
            html += "<table border='1'>";
            html += "<tr><th>ID</th><th>Nome</th><th>Idade</th><th>Ações</th></tr>";

            for (Pessoa p : lista) {
                html += "<tr>";
                html += "<td>" + p.getId() + "</td>";
                html += "<td>" + p.getNome() + "</td>";
                html += "<td>" + p.getIdade() + "</td>";
                html += "<td>";
                html += "<a href='/editar/" + p.getId() + "'>Editar</a> ";
                html += "<a href='/excluir/" + p.getId() + "'>Excluir</a>";
                html += "</td>";
                html += "</tr>";
            }

            html += "</table>";
            html += "</body></html>";

            return html;
        });

        get("/excluir/:id", (req, res) -> {
            int id = Integer.parseInt(req.params(":id"));

            PessoaDAO dao = new PessoaDAO();
            dao.excluir(id);

            res.redirect("/listar");
            return null;
        });

        get("/editar/:id", (req, res) -> {
            int id = Integer.parseInt(req.params(":id"));

            PessoaDAO dao = new PessoaDAO();
            List<Pessoa> lista = dao.listar();

            Pessoa pessoa = null;
            for (Pessoa p : lista) {
                if (p.getId() == id) {
                    pessoa = p;
                    break;
                }
            }

            String html = "<html><head><meta charset='UTF-8'><title>Editar Pessoa</title></head><body>";
            html += "<h1>Editar Pessoa</h1>";
            html += "<form action='/atualizar' method='post'>";
            html += "<input type='hidden' name='id' value='" + pessoa.getId() + "'>";
            html += "Nome: <input type='text' name='nome' value='" + pessoa.getNome() + "'><br><br>";
            html += "Idade: <input type='number' name='idade' value='" + pessoa.getIdade() + "'><br><br>";
            html += "<input type='submit' value='Atualizar'>";
            html += "</form>";
            html += "<br><a href='/listar'>Voltar</a>";
            html += "</body></html>";

            return html;
        });

        post("/atualizar", (req, res) -> {
            int id = Integer.parseInt(req.queryParams("id"));
            String nome = req.queryParams("nome");
            int idade = Integer.parseInt(req.queryParams("idade"));

            Pessoa p = new Pessoa(nome, idade);
            p.setId(id);

            PessoaDAO dao = new PessoaDAO();
            dao.atualizar(p);

            res.redirect("/listar");
            return null;
        });

        init();
        awaitInitialization();

        System.out.println("Servidor rodando em http://localhost:4570");

        try {
            Thread.sleep(Long.MAX_VALUE);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}