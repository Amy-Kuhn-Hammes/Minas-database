package gui;

import javax.swing.*;
import java.awt.*;

public class TelaSelecao extends JFrame {

    public TelaSelecao() {
        setTitle("Sistema de Mineração");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); 

        setLayout(new GridLayout(2, 4, 10, 10)); 

        JButton btnEquipamento = new JButton("Equipamento");
        JButton btnGerente = new JButton("Gerente");
        JButton btnMina = new JButton("Mina");
        JButton btnMinerador = new JButton("Minerador");
        JButton btnMotorista = new JButton("Motorista");
        JButton btnVeiculo = new JButton("Veiculo");
        JButton btnWorkshift = new JButton("Workshift");

        add(btnEquipamento);
        add(btnGerente);
        add(btnMina);
        add(btnMinerador);
        add(btnMotorista);
        add(btnVeiculo);
        add(btnWorkshift);

        btnEquipamento.addActionListener(e -> abrirLista(1));
        btnGerente.addActionListener(e -> abrirLista(2));
        btnMina.addActionListener(e -> abrirLista(3));
        btnMinerador.addActionListener(e -> abrirLista(4));
        btnMotorista.addActionListener(e -> abrirLista(5));
        btnVeiculo.addActionListener(e -> abrirLista(6));
        btnWorkshift.addActionListener(e -> abrirLista(7));
    }
    
    private void abrirLista(int id) {
    	ListaTela.abrir(id);
    	this.setVisible(false);
    }
    
    public static void abrir() {
        SwingUtilities.invokeLater(() -> {
            TelaSelecao tela = new TelaSelecao();
            tela.setVisible(true);
        });
    }
}
