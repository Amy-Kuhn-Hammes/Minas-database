package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import classes.Minerador;
import main.Conexao;

public class MineradorDAO {
    
    public static List<String> listar() {
        List<String> mineradores = new ArrayList<>();
        String sql = "SELECT * FROM minerador join funcionario on funcionario.id_funcionario = minerador.id_funcionario";
        try (Connection con = Conexao.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                mineradores.add(
                    rs.getInt("id_minerador") + " " +
                    rs.getString("nome")+ " "+
                    rs.getDouble("salario")+ " "+
                    rs.getString("cpf")+ " "+
                    rs.getString("pis")+ " "+
                    rs.getString("tipo_equipamento_favorito") + " " +
                    rs.getInt("id_funcionario")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return mineradores;
    }

    public static void inserir(Minerador minerador) {
        String sql = "INSERT INTO minerador (tipo_equipamento_favorito, id_funcionario) VALUES (?, ?)";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, minerador.getTipoEquipamentoFavorito());
            stmt.setInt(2, minerador.getIdFuncionario());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deletar(int idMinerador) {
        String sql = "DELETE FROM minerador WHERE id_minerador = ?";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, idMinerador);
            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Minerador removido com sucesso.");
            } else {
                System.out.println("Nenhum minerador encontrado com esse ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
