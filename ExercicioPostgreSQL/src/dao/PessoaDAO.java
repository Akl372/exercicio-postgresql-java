package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Pessoa;

public class PessoaDAO {

    private Connection conectar() {

        try {

            String url = "jdbc:postgresql://localhost:2004/postgres";
            String usuario = "postgres";
            String senha = "sua_senha_aqui";

            Connection conn = DriverManager.getConnection(url, usuario, senha);

            return conn;

        } catch (Exception e) {

            System.out.println("Erro na conexão: " + e);
            return null;

        }

    }

    public void inserir(Pessoa p) {

        try {

            Connection conn = conectar();

            String sql = "INSERT INTO pessoa (nome, idade) VALUES (?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, p.getNome());
            stmt.setInt(2, p.getIdade());

            stmt.execute();

            conn.close();

        } catch (Exception e) {

            System.out.println("Erro ao inserir: " + e);

        }

    }

    public List<Pessoa> listar() {

        List<Pessoa> lista = new ArrayList<>();

        try {

            Connection conn = conectar();

            String sql = "SELECT * FROM pessoa";

            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Pessoa p = new Pessoa();

                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setIdade(rs.getInt("idade"));

                lista.add(p);

            }

            conn.close();

        } catch (Exception e) {

            System.out.println("Erro ao listar: " + e);

        }

        return lista;

    }

    public void excluir(int id) {

        try {

            Connection conn = conectar();

            String sql = "DELETE FROM pessoa WHERE id = ?";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, id);

            stmt.execute();

            conn.close();

        } catch (Exception e) {

            System.out.println("Erro ao excluir: " + e);

        }

    }

    public void atualizar(Pessoa p) {

        try {

            Connection conn = conectar();

            String sql = "UPDATE pessoa SET nome = ?, idade = ? WHERE id = ?";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, p.getNome());
            stmt.setInt(2, p.getIdade());
            stmt.setInt(3, p.getId());

            stmt.execute();

            conn.close();

        } catch (Exception e) {

            System.out.println("Erro ao atualizar: " + e);

        }

    }
}