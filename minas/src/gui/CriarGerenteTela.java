package gui;

import javax.swing.*;
import java.awt.*;
import dao.GerenteDAO;
import dao.FuncionarioDAO;
import classes.Gerente;
import classes.Funcionario;

public class CriarGerenteTela extends JFrame {

    private JTextField nomeField, cpfField, pisField, salarioField;
    private JTextField setorField, nivelAcessoField;

    public CriarGerenteTela() {
        setTitle("Criar Gerente");
        setSize(600, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        nomeField = new JTextField();
        cpfField = new JTextField();
        pisField = new JTextField();
        salarioField = new JTextField();
        setorField = new JTextField();
        nivelAcessoField = new JTextField();

        panel.add(new JLabel("Nome:")); panel.add(nomeField);
        panel.add(new JLabel("CPF:")); panel.add(cpfField);
        panel.add(new JLabel("PIS:")); panel.add(pisField);
        panel.add(new JLabel("Salário:")); panel.add(salarioField);
        panel.add(new JLabel("Setor:")); panel.add(setorField);
        panel.add(new JLabel("Nível de Acesso:")); panel.add(nivelAcessoField);

        JButton salvarBtn = new JButton("Salvar");
        salvarBtn.addActionListener(e -> salvarGerente());
        panel.add(new JLabel()); // vazio
        panel.add(salvarBtn);

        add(panel);
    }

    private void salvarGerente() {
        String nome = nomeField.getText().trim();
        String cpf = cpfField.getText().trim();
        String pis = pisField.getText().trim();
        String salarioStr = salarioField.getText().trim();
        String setor = setorField.getText().trim();
        String nivelStr = nivelAcessoField.getText().trim();

        if (nome.isEmpty() || cpf.isEmpty() || pis.isEmpty() || salarioStr.isEmpty() || setor.isEmpty() || nivelStr.isEmpty()) {
            ErrorToast.showError("Preencha todos os campos!");
            return;
        }

        double salario;
        int nivel;
        try {
            salario = Double.parseDouble(salarioStr);
            nivel = Integer.parseInt(nivelStr);
        } catch (NumberFormatException e) {
            ErrorToast.showError("Salário ou Nível inválido!");
            return;
        }

        try {
            Funcionario f = new Funcionario();
            f.setNome(nome);
            f.setCpf(cpf);
            f.setPis(pis);
            f.setSalario(salario);
            int id = FuncionarioDAO.inserir(f);
            f.setIdFuncionario(id);
            Gerente g = new Gerente();
            g.setIdFuncionario(f.getIdFuncionario());
            g.setSetor(setor);
            g.setNivelAcesso(nivel);
            GerenteDAO.inserir(g);

            ErrorToast.showError("Gerente criado com sucesso!");
            dispose();
        } catch (Exception ex) {
            ErrorToast.showError("Erro ao salvar gerente.");
            ex.printStackTrace();
        }
    }

    public static void abrir() {
        SwingUtilities.invokeLater(() -> new CriarGerenteTela().setVisible(true));
    }
}
