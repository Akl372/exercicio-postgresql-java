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
            String senha = "Aklsonho372!";

            return DriverManager.getConnection(url, usuario, senha);

        } catch (Exception e) {
            System.out.println("Erro conexão: " + e);
            return null;
        }
    }

    public void inserir(Pessoa p) {
        String sql = "INSERT INTO pessoa (nome, idade) VALUES (?, ?)";

        try {
            Connection conn = conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, p.getNome());
            ps.setInt(2, p.getIdade());

            ps.execute();
            conn.close();

        } catch (Exception e) {
            System.out.println("Erro inserir: " + e);
        }
    }

    public List<Pessoa> listar() {
        List<Pessoa> lista = new ArrayList<>();

        String sql = "SELECT * FROM pessoa ORDER BY id";

        try {
            Connection conn = conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Pessoa p = new Pessoa();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setIdade(rs.getInt("idade"));

                lista.add(p);
            }

            conn.close();

        } catch (Exception e) {
            System.out.println("Erro listar: " + e);
        }

        return lista;
    }

    public void excluir(int id) {
        String sql = "DELETE FROM pessoa WHERE id = ?";

        try {
            Connection conn = conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ps.execute();

            conn.close();

        } catch (Exception e) {
            System.out.println("Erro excluir: " + e);
        }
    }

    public void atualizar(Pessoa p) {

        String sql = "UPDATE pessoa SET nome = ?, idade = ? WHERE id = ?";

        try {
            Connection conn = conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, p.getNome());
            ps.setInt(2, p.getIdade());
            ps.setInt(3, p.getId());

            ps.execute();

            conn.close();

        } catch (Exception e) {
            System.out.println("Erro atualizar: " + e);
        }
    }
}