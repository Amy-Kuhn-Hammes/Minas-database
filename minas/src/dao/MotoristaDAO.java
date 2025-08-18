package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import classes.Motorista;
import main.Conexao;

public class MotoristaDAO {
    
    public static List<String> listar() {
        List<String> motoristas = new ArrayList<>();
        String sql = "SELECT * FROM motorista join funcionario on funcionario.id_funcionario = motorista.id_funcionario";
        try (Connection con = Conexao.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                motoristas.add(
                    rs.getInt("id_motorista") + " " +
                    rs.getString("nome")+ " "+
                    rs.getDouble("salario")+ " "+
                    rs.getString("cpf")+ " "+
                    rs.getString("pis")+ " "+
                    rs.getString("carteira_motorista") + " " +
                    rs.getString("tipo_carteira") + " " +
                    rs.getInt("id_funcionario")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return motoristas;
    }

    public static void inserir(Motorista motorista) {
        String sql = "INSERT INTO motorista (carteira_motorista, tipo_carteira, id_funcionario) VALUES (?, ?, ?)";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, motorista.getCarteiraMotorista());
            stmt.setString(2, motorista.getTipoCarteira());
            stmt.setInt(3, motorista.getIdFuncionario());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deletar(int idMotorista) {
        String sql = "DELETE FROM motorista WHERE id_motorista = ?";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, idMotorista);
            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Motorista removido com sucesso.");
            } else {
                System.out.println("Nenhum motorista encontrado com esse ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
