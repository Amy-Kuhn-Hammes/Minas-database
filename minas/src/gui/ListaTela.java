package gui;
import javax.swing.*;

import dao.EquipamentoDAO;
import dao.FuncionarioDAO;
import dao.GerenteDAO;
import dao.MinaDAO;
import dao.MineradorDAO;
import dao.MotoristaDAO;
import dao.VeiculoDAO;
import dao.WorkshiftDAO;

import java.awt.*;
import java.util.List;

public class ListaTela extends JFrame {
	
    public ListaTela(int id, List<String> dados) {
        setTitle("Lista de Dados");
        setSize(690, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] arrayDados = dados.toArray(new String[0]);
        JList<String> lista = new JList<>(arrayDados);
        
        JScrollPane scroll = new JScrollPane(lista);
        add(scroll, BorderLayout.CENTER);
        
        JPanel painelDeletar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JTextField txtId = new JTextField(10);
        JButton btnDeletar = new JButton("Deletar");
        btnDeletar.setPreferredSize(new Dimension(160, 25));
        
        JButton btnCriar = new JButton("Criar");
        btnCriar.setPreferredSize(new Dimension(80, 25));
        
        JButton btnAtualizar = new JButton("Atualizar");
        btnAtualizar.setPreferredSize(new Dimension(100, 25));

        painelDeletar.add(new JLabel("ID:"));
        painelDeletar.add(txtId);
        painelDeletar.add(btnDeletar);
        painelDeletar.add(btnCriar);
        painelDeletar.add(btnAtualizar);

        add(painelDeletar, BorderLayout.SOUTH);
        
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                // Quando a ListaTela for fechada, abrir a tela de seleção
                TelaSelecao.abrir();  // Substitua TelaSelecao pelo nome da sua tela de seleção
            }
        });

        // Ação do botão deletar
        btnDeletar.addActionListener(e -> {
            String idTexto = txtId.getText();
            if (idTexto.isEmpty()) {
            	ErrorToast.showError("Digite um ID para deletar!");
                return;
            }

            int idDeletar;
            try {
                idDeletar = Integer.parseInt(idTexto);
            } catch (NumberFormatException ex) {
            	ErrorToast.showError("ID inválido!");
                return;
            }

            try {
                switch (id) {
                    case 1 -> { EquipamentoDAO.deletar(idDeletar); }
                    case 2 -> {GerenteDAO.deletar(idDeletar); }
                    case 3 -> {MinaDAO.deletar(idDeletar); }
                    case 4 -> {MineradorDAO.deletar(idDeletar); }
                    case 5 -> {MotoristaDAO.deletar(idDeletar); }
                    case 6 -> {VeiculoDAO.deletar(idDeletar); }
                    case 7 -> {WorkshiftDAO.deletar(idDeletar); }
                    default -> {FuncionarioDAO.deletar(idDeletar); }
                }
        		ErrorToast.showError("ID " + idDeletar + " deletado!");

                txtId.setText("");
            } catch (Exception ex) {
        		ErrorToast.showError("ID " + idDeletar + " Erro!");
            }
        });
        
        btnCriar.addActionListener(e -> {
        	switch (id) {
    		case 1:
    			CriarEquipamentoTela.abrir();
    			break;
    		case 2:
    			CriarGerenteTela.abrir();
    			break;
    		case 3:
    			CriarMinaTela.abrir();
    			break;
    		case 4:
    			CriarMineradorTela.abrir();
    			break;
    		case 5:
    			CriarMotoristaTela.abrir();
    			break;
    		case 6:
    			CriarVeiculoTela.abrir();
    			break;
    		case 7:
    			CriarWorkshiftTela.abrir();
    			break;
    		default:
    	    	FuncionarioDAO.listar();
    			break;
    		}     
        });
        btnAtualizar.addActionListener(e -> {
        	try {
                List<String> dado;
                switch (id) {
                    case 1 -> dado = EquipamentoDAO.listar();
                    case 2 -> dado = GerenteDAO.listar();
                    case 3 -> dado = MinaDAO.listar();
                    case 4 -> dado = MineradorDAO.listar();
                    case 5 -> dado = MotoristaDAO.listar();
                    case 6 -> dado = VeiculoDAO.listar();
                    case 7 -> dado = WorkshiftDAO.listar();
                    default -> dado = FuncionarioDAO.listar();
                }
                lista.setListData(dado.toArray(new String[0]));
                ErrorToast.showError("Lista atualizada!");
            } catch (Exception er) {
                ErrorToast.showError("Erro ao atualizar lista!");
            }
        });
    }
    
    public static void abrir(int id) {
    	List<String> dados;
    	
    	try {
		
    	
    	switch (id) {
		case 1:
			dados = EquipamentoDAO.listar();
			break;
		case 2:
			dados = GerenteDAO.listar();
			break;
		case 3:
			dados = MinaDAO.listar();
			break;
		case 4:
			dados = MineradorDAO.listar();
			break;
		case 5:
			dados = MotoristaDAO.listar();
			break;
		case 6:
			dados = VeiculoDAO.listar();
			break;
		case 7:
			dados = WorkshiftDAO.listar();
			break;
		default:
	    	dados = FuncionarioDAO.listar();
			break;
		}
    	
    	SwingUtilities.invokeLater(() -> {
    		ListaTela tela = new ListaTela(id, dados);
    		tela.setVisible(true);
    	});
    	} catch (Exception e) {
    		ErrorToast.showError("Erro ao listar itens");
    	}
    	
    }
}
