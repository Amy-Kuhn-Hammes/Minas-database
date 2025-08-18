package gui;

import javax.swing.*;
import java.awt.*;
import dao.VeiculoDAO;
import classes.Veiculo;

public class CriarVeiculoTela extends JFrame {

    private JTextField placaField;
    private JTextField tipoVeiculoField;
    private JTextField capacidadeField;

    public CriarVeiculoTela() {
        setTitle("Criar Veículo");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        placaField = new JTextField();
        tipoVeiculoField = new JTextField();
        capacidadeField = new JTextField();

        panel.add(new JLabel("Placa:")); panel.add(placaField);
        panel.add(new JLabel("Tipo do Veículo:")); panel.add(tipoVeiculoField);
        panel.add(new JLabel("Capacidade:")); panel.add(capacidadeField);

        JButton salvarBtn = new JButton("Salvar");
        salvarBtn.addActionListener(e -> salvarVeiculo());
        panel.add(new JLabel());
        panel.add(salvarBtn);

        add(panel);
    }

    private void salvarVeiculo() {
        String placa = placaField.getText().trim();
        String tipo = tipoVeiculoField.getText().trim();
        String capacidadeStr = capacidadeField.getText().trim();

        if (placa.isEmpty() || tipo.isEmpty() || capacidadeStr.isEmpty()) {
            ErrorToast.showError("Preencha todos os campos!");
            return;
        }

        int capacidade;
        try {
            capacidade = Integer.parseInt(capacidadeStr);
        } catch (NumberFormatException e) {
            ErrorToast.showError("Capacidade inválida!");
            return;
        }

        try {
            Veiculo v = new Veiculo();
            v.setPlaca(placa);
            v.setTipoVeiculo(tipo);
            v.setCapacidade(capacidade);

            VeiculoDAO.inserir(v);

            ErrorToast.showError("Veículo criado com sucesso!");
            dispose();
        } catch (Exception ex) {
            ErrorToast.showError("Erro ao salvar veículo.");
            ex.printStackTrace();
        }
    }

    public static void abrir() {
        SwingUtilities.invokeLater(() -> new CriarVeiculoTela().setVisible(true));
    }
}
