package gui;

import javax.swing.*;
import java.awt.*;
import dao.MinaDAO;
import classes.Mina;

public class CriarMinaTela extends JFrame {

    private JTextField localizacaoField;
    private JCheckBox ativaCheck;

    public CriarMinaTela() {
        setTitle("Criar Mina");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        localizacaoField = new JTextField();
        ativaCheck = new JCheckBox("Ativa");

        panel.add(new JLabel("Localização:")); panel.add(localizacaoField);
        panel.add(ativaCheck);

        JButton salvarBtn = new JButton("Salvar");
        salvarBtn.addActionListener(e -> salvarMina());
        panel.add(new JLabel());
        panel.add(salvarBtn);

        add(panel);
    }

    private void salvarMina() {
        String localizacao = localizacaoField.getText().trim();
        boolean ativa = ativaCheck.isSelected();

        if (localizacao.isEmpty()) {
            ErrorToast.showError("Preencha todos os campos!");
            return;
        }

        try {
            Mina m = new Mina();
            m.setLocalizacao(localizacao);
            m.setAtiva(ativa);
            MinaDAO.inserir(m);

            ErrorToast.showError("Mina criada com sucesso!");
            dispose();
        } catch (Exception ex) {
            ErrorToast.showError("Erro ao salvar mina.");
            ex.printStackTrace();
        }
    }

    public static void abrir() {
        SwingUtilities.invokeLater(() -> new CriarMinaTela().setVisible(true));
    }
}
