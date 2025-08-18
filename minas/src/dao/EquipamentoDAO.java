package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import classes.Equipamento;
import main.Conexao;

public class EquipamentoDAO {
    public static List<String> listar() {
        List<String> equipamentos = new ArrayList<>();
        String sql = "SELECT * FROM equipamento";
        try (Connection con = Conexao.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                equipamentos.add(
                    rs.getInt("id_equipamento") + " " +
                    rs.getString("tipo_equipamento") + " " +
                    rs.getString("status")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return equipamentos;
    }

    public static void inserir(Equipamento equipamento) {
        String sql = "INSERT INTO equipamento (tipo_equipamento, status) VALUES (?, ?)";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, equipamento.getTipoEquipamento());
            stmt.setString(2, equipamento.getStatus());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deletar(int idEquipamento) {
        String sql = "DELETE FROM equipamento WHERE id_equipamento = ?";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, idEquipamento);
            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("Equipamento removido com sucesso.");
            } else {
                System.out.println("Nenhum equipamento encontrado com esse ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
