package gui;

import javax.swing.*;
import java.awt.*;
import dao.FuncionarioDAO;
import dao.MineradorDAO;
import classes.Funcionario;
import classes.Minerador;

public class CriarMineradorTela extends JFrame {

    private JTextField nomeField, cpfField, pisField, salarioField;
    private JTextField tipoEquipamentoField;

    public CriarMineradorTela() {
        setTitle("Criar Minerador");
        setSize(600, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        nomeField = new JTextField();
        cpfField = new JTextField();
        pisField = new JTextField();
        salarioField = new JTextField();
        tipoEquipamentoField = new JTextField();

        panel.add(new JLabel("Nome:")); panel.add(nomeField);
        panel.add(new JLabel("CPF:")); panel.add(cpfField);
        panel.add(new JLabel("PIS:")); panel.add(pisField);
        panel.add(new JLabel("Salário:")); panel.add(salarioField);
        panel.add(new JLabel("Tipo Equipamento Favorito:")); panel.add(tipoEquipamentoField);

        JButton salvarBtn = new JButton("Salvar");
        salvarBtn.addActionListener(e -> salvarMinerador());
        panel.add(new JLabel());
        panel.add(salvarBtn);

        add(panel);
    }

    private void salvarMinerador() {
        String nome = nomeField.getText().trim();
        String cpf = cpfField.getText().trim();
        String pis = pisField.getText().trim();
        String salarioStr = salarioField.getText().trim();
        String tipo = tipoEquipamentoField.getText().trim();

        if (nome.isEmpty() || cpf.isEmpty() || pis.isEmpty() || salarioStr.isEmpty() || tipo.isEmpty()) {
            ErrorToast.showError("Preencha todos os campos!");
            return;
        }

        double salario;
        try { salario = Double.parseDouble(salarioStr); }
        catch (NumberFormatException e) { ErrorToast.showError("Salário inválido!"); return; }

        try {
            Funcionario f = new Funcionario();
            f.setNome(nome);
            f.setCpf(cpf);
            f.setPis(pis);
            f.setSalario(salario);

            int id = FuncionarioDAO.inserir(f);
            f.setIdFuncionario(id);

            Minerador m = new Minerador();
            m.setIdFuncionario(f.getIdFuncionario());
            m.setTipoEquipamentoFavorito(tipo);
            MineradorDAO.inserir(m);

            ErrorToast.showError("Minerador criado com sucesso!");
            dispose();
        } catch (Exception ex) {
            ErrorToast.showError("Erro ao salvar minerador.");
            ex.printStackTrace();
        }
    }

    public static void abrir() {
        SwingUtilities.invokeLater(() -> new CriarMineradorTela().setVisible(true));
    }
}
