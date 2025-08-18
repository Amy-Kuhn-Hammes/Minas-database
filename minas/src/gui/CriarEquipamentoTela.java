package gui;

import javax.swing.*;
import java.awt.*;
import dao.EquipamentoDAO;
import classes.Equipamento;

public class CriarEquipamentoTela extends JFrame {

    private JTextField tipoField;
    private JTextField statusField;

    public CriarEquipamentoTela() {
        setTitle("Criar Equipamento");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel tipoLabel = new JLabel("Tipo do Equipamento:");
        tipoField = new JTextField();

        JLabel statusLabel = new JLabel("Status:");
        statusField = new JTextField();

        JButton salvarBtn = new JButton("Salvar");
        salvarBtn.addActionListener(e -> salvarEquipamento());

        panel.add(tipoLabel);
        panel.add(tipoField);
        panel.add(statusLabel);
        panel.add(statusField);
        panel.add(new JLabel()); // espaço vazio
        panel.add(salvarBtn);

        add(panel);
    }

    private void salvarEquipamento() {
        String tipo = tipoField.getText().trim();
        String status = statusField.getText().trim();

        if (tipo.isEmpty() || status.isEmpty()) {
            ErrorToast.showError("Preencha todos os campos!");
            return;
        }

        Equipamento eq = new Equipamento();
        eq.setTipoEquipamento(tipo);
        eq.setStatus(status);

        try {
            EquipamentoDAO.inserir(eq);
            ErrorToast.showError("Equipamento criado com sucesso!");
            dispose();
        } catch (Exception ex) {
            ErrorToast.showError("Erro ao salvar equipamento.");
            ex.printStackTrace();
        }
    }

    public static void abrir() {
        SwingUtilities.invokeLater(() -> {
            CriarEquipamentoTela tela = new CriarEquipamentoTela();
            tela.setVisible(true);
        });
    }
}
