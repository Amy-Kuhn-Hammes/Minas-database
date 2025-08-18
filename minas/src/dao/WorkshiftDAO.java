package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import classes.Workshift;
import main.Conexao;

public class WorkshiftDAO {

    public static List<String> listar() {
        List<String> workshifts = new ArrayList<>();
        String sql = "SELECT \n"
        		+ "    w.id_workshift,\n"
        		+ "    w.data,\n"
        		+ "    w.missao,\n"
        		+ "    \n"
        		+ "    g.id_gerente,\n"
        		+ "    f_g.nome AS nome_gerente,\n"
        		+ "    g.setor,\n"
        		+ "    g.nivel_acesso,\n"
        		+ "    \n"
        		+ "    m.id_motorista,\n"
        		+ "    f_m.nome AS nome_motorista,\n"
        		+ "    m.carteira_motorista,\n"
        		+ "    m.tipo_carteira,\n"
        		+ "    \n"
        		+ "    mi.id_mina,\n"
        		+ "    mi.localizacao,\n"
        		+ "    mi.ativa,\n"
        		+ "    \n"
        		+ "    v.id_veiculo,\n"
        		+ "    v.placa,\n"
        		+ "    v.tipo_veiculo,\n"
        		+ "    v.capacidade\n"
        		+ "\n"
        		+ "FROM workshift w\n"
        		+ "JOIN gerente g ON w.id_gerente = g.id_gerente\n"
        		+ "JOIN funcionario f_g ON g.id_funcionario = f_g.id_funcionario\n"
        		+ "\n"
        		+ "JOIN motorista m ON w.id_motorista = m.id_motorista\n"
        		+ "JOIN funcionario f_m ON m.id_funcionario = f_m.id_funcionario\n"
        		+ "\n"
        		+ "JOIN mina mi ON w.id_mina = mi.id_mina\n"
        		+ "JOIN veiculo v ON w.id_veiculo = v.id_veiculo";
        try (Connection con = Conexao.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
            	workshifts.add(
            		    rs.getInt("id_workshift") + " " +
            		    rs.getDate("data") + " " +
            		    rs.getString("missao") + " | Gerente:" +

            		    rs.getInt("id_gerente") + " " +
            		    rs.getString("nome_gerente") + " " +
            		    rs.getString("setor") + " " +
            		    rs.getInt("nivel_acesso") + " | Motorista:" +

            		    rs.getInt("id_motorista") + " " +
            		    rs.getString("nome_motorista") + " " +
            		    rs.getString("carteira_motorista") + " " +
            		    rs.getString("tipo_carteira") + " | Mina: " +

            		    rs.getInt("id_mina") + " " +
            		    rs.getString("localizacao") + " " +
            		    rs.getBoolean("ativa") + " | Veiculo: " +

            		    rs.getInt("id_veiculo") + " " +
            		    rs.getString("placa") + " " +
            		    rs.getString("tipo_veiculo") + " " +
            		    rs.getInt("capacidade")
            		);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return workshifts;
    }

    public static void inserir(Workshift workshift) {
        String sql = "INSERT INTO workshift (id_gerente, id_motorista, id_mina, id_veiculo, data, missao) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, workshift.getIdGerente());
            stmt.setInt(2, workshift.getIdMotorista());
            stmt.setInt(3, workshift.getIdMina());
            stmt.setInt(4, workshift.getIdVeiculo());
            stmt.setDate(5, new java.sql.Date(workshift.getData().getTime()));
            stmt.setString(6, workshift.getMissao());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deletar(int idWorkshift) {
        String sql = "DELETE FROM workshift WHERE id_workshift = ?";
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, idWorkshift);
            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Workshift removido com sucesso.");
            } else {
                System.out.println("Nenhum workshift encontrado com esse ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
