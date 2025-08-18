package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import classes.Mina;
import main.Conexao;

public class MinaDAO {
    public static List<String> listar() {
        List<String> minas = new ArrayList<>();
        String sql = "SELECT * FROM mina";
        try (Connection con = Conexao.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                minas.add(
                    rs.getInt("id_mina") + " " +
                    rs.getString("localizacao") + " " +
                    rs.getBoolean("ativa")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return minas;
    }

    public static void inserir(Mina mina) {
        String sql = "INSERT INTO mina (localizacao, ativa) VALUES (?, ?)";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, mina.getLocalizacao());
            stmt.setBoolean(2, mina.isAtiva());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deletar(int idMina) {
        String sql = "DELETE FROM mina WHERE id_mina = ?";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, idMina);
            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("Mina removida com sucesso.");
            } else {
                System.out.println("Nenhuma mina encontrada com esse ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
