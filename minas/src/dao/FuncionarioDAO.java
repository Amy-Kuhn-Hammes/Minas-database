package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import classes.Funcionario;
import main.Conexao;

public class FuncionarioDAO {
	public static List<String> listar() {
        List<String> funcionarios = new ArrayList<>();
        String sql = "SELECT * FROM funcionario";
        try (Connection con = Conexao.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                funcionarios.add(
                	rs.getInt("id_funcionario")+ " "+
                	rs.getString("nome")+ " "+
                	rs.getDouble("salario")+ " "+
                	rs.getString("cpf")+ " "+
                	rs.getString("pis")+ " "
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return funcionarios;
    }
	
	public static int inserir(Funcionario funcionario) {
	    String sql = "INSERT INTO funcionario (nome, salario, cpf, pis) VALUES (?, ?, ?, ?)";
	    int idGerado = -1;
	    try (Connection con = Conexao.getConnection();
	         PreparedStatement stmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

	        stmt.setString(1, funcionario.getNome());
	        stmt.setDouble(2, funcionario.getSalario());
	        stmt.setString(3, funcionario.getCpf());
	        stmt.setString(4, funcionario.getPis());
	        stmt.executeUpdate();

	        try (ResultSet rs = stmt.getGeneratedKeys()) {
	            if (rs.next()) {
	                idGerado = rs.getInt(1);
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return idGerado;
	}
	public static void deletar(int idFuncionario) {
        String sql = "DELETE FROM funcionario WHERE id_funcionario = ?";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, idFuncionario);
            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Funcionário removido com sucesso.");
            } else {
                System.out.println("Nenhum funcionário encontrado com esse ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
