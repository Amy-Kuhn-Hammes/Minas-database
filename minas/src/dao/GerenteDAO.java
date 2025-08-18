package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import classes.Gerente;
import main.Conexao;

public class GerenteDAO {
    public static List<String> listar() {
        List<String> gerentes = new ArrayList<>();
        String sql = "SELECT * FROM gerente JOIN funcionario on funcionario.id_funcionario = gerente.id_funcionario";
        try (Connection con = Conexao.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                gerentes.add(
                    rs.getInt("id_gerente") + " " +
                    rs.getString("nome")+ " "+
                    rs.getDouble("salario")+ " "+
                    rs.getString("cpf")+ " "+
                    rs.getString("pis")+ 
                    rs.getString("setor") + " " +
                    rs.getInt("nivel_acesso") + " " +
                    rs.getInt("id_funcionario")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return gerentes;
    }

    public static void inserir(Gerente gerente) {
        String sql = "INSERT INTO gerente (setor, nivel_acesso, id_funcionario) VALUES (?, ?, ?)";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, gerente.getSetor());
            stmt.setInt(2, gerente.getNivelAcesso());
            stmt.setInt(3, gerente.getIdFuncionario());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deletar(int idGerente) {
        String sql = "DELETE FROM gerente WHERE id_gerente = ?";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, idGerente);
            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("Gerente removido com sucesso.");
            } else {
                System.out.println("Nenhum gerente encontrado com esse ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
