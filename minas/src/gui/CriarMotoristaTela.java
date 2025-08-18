package gui;

import javax.swing.*;
import java.awt.*;
import dao.FuncionarioDAO;
import dao.MotoristaDAO;
import classes.Funcionario;
import classes.Motorista;

public class CriarMotoristaTela extends JFrame {

    private JTextField nomeField, cpfField, pisField, salarioField;
    private JTextField carteiraField, tipoCarteiraField;

    public CriarMotoristaTela() {
        setTitle("Criar Motorista");
        setSize(600, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        nomeField = new JTextField();
        cpfField = new JTextField();
        pisField = new JTextField();
        salarioField = new JTextField();
        carteiraField = new JTextField();
        tipoCarteiraField = new JTextField();

        panel.add(new JLabel("Nome:")); panel.add(nomeField);
        panel.add(new JLabel("CPF:")); panel.add(cpfField);
        panel.add(new JLabel("PIS:")); panel.add(pisField);
        panel.add(new JLabel("Salário:")); panel.add(salarioField);
        panel.add(new JLabel("Carteira Motorista:")); panel.add(carteiraField);
        panel.add(new JLabel("Tipo Carteira:")); panel.add(tipoCarteiraField);

        JButton salvarBtn = new JButton("Salvar");
        salvarBtn.addActionListener(e -> salvarMotorista());
        panel.add(new JLabel());
        panel.add(salvarBtn);

        add(panel);
    }

    private void salvarMotorista() {
        String nome = nomeField.getText().trim();
        String cpf = cpfField.getText().trim();
        String pis = pisField.getText().trim();
        String salarioStr = salarioField.getText().trim();
        String carteira = carteiraField.getText().trim();
        String tipo = tipoCarteiraField.getText().trim();

        if (nome.isEmpty() || cpf.isEmpty() || pis.isEmpty() || salarioStr.isEmpty() || carteira.isEmpty() || tipo.isEmpty()) {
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

            Motorista m = new Motorista();
            m.setIdFuncionario(f.getIdFuncionario());
            m.setCarteiraMotorista(carteira);
            m.setTipoCarteira(tipo);
            MotoristaDAO.inserir(m);

            ErrorToast.showError("Motorista criado com sucesso!");
            dispose();
        } catch (Exception ex) {
            ErrorToast.showError("Erro ao salvar motorista.");
            ex.printStackTrace();
        }
    }

    public static void abrir() {
        SwingUtilities.invokeLater(() -> new CriarMotoristaTela().setVisible(true));
    }
}
