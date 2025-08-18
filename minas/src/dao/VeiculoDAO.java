package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import classes.Veiculo;
import main.Conexao;

public class VeiculoDAO {
    public static List<String> listar() {
        List<String> veiculos = new ArrayList<>();
        String sql = "SELECT * FROM veiculo";
        try (Connection con = Conexao.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                veiculos.add(
                    rs.getInt("id_veiculo") + " " +
                    rs.getString("placa") + " " +
                    rs.getString("tipo_veiculo") + " " +
                    rs.getInt("capacidade")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return veiculos;
    }

    public static void inserir(Veiculo veiculo) {
        String sql = "INSERT INTO veiculo (placa, tipo_veiculo, capacidade) VALUES (?, ?, ?)";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, veiculo.getPlaca());
            stmt.setString(2, veiculo.getTipoVeiculo());
            stmt.setInt(3, veiculo.getCapacidade());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deletar(int idVeiculo) {
        String sql = "DELETE FROM veiculo WHERE id_veiculo = ?";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, idVeiculo);
            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("Veículo removido com sucesso.");
            } else {
                System.out.println("Nenhum veículo encontrado com esse ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
