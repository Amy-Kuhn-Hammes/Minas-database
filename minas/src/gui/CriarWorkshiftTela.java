package gui;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import dao.WorkshiftDAO;
import classes.Workshift;

public class CriarWorkshiftTela extends JFrame {

    private JTextField idGerenteField, idMotoristaField, idMinaField, idVeiculoField, dataField, missaoField;

    public CriarWorkshiftTela() {
        setTitle("Criar Workshift");
        setSize(600, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        idGerenteField = new JTextField();
        idMotoristaField = new JTextField();
        idMinaField = new JTextField();
        idVeiculoField = new JTextField();
        dataField = new JTextField();
        missaoField = new JTextField();

        panel.add(new JLabel("ID Gerente:")); panel.add(idGerenteField);
        panel.add(new JLabel("ID Motorista:")); panel.add(idMotoristaField);
        panel.add(new JLabel("ID Mina:")); panel.add(idMinaField);
        panel.add(new JLabel("ID Veículo:")); panel.add(idVeiculoField);
        panel.add(new JLabel("Data:")); panel.add(dataField);
        panel.add(new JLabel("Missão:")); panel.add(missaoField);

        JButton salvarBtn = new JButton("Salvar");
        salvarBtn.addActionListener(e -> salvarWorkshift());
        panel.add(new JLabel());
        panel.add(salvarBtn);

        add(panel);
    }

    private void salvarWorkshift() {
        try {
            int idGerente = Integer.parseInt(idGerenteField.getText().trim());
            int idMotorista = Integer.parseInt(idMotoristaField.getText().trim());
            int idMina = Integer.parseInt(idMinaField.getText().trim());
            int idVeiculo = Integer.parseInt(idVeiculoField.getText().trim());
            String data = dataField.getText().trim();
            String missao = missaoField.getText().trim();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate localDate = LocalDate.parse(data, formatter);
            Date sqlDate = Date.valueOf(localDate);
            
            Workshift w = new Workshift();
            w.setIdGerente(idGerente);
            w.setIdMotorista(idMotorista);
            w.setIdMina(idMina);
            w.setIdVeiculo(idVeiculo);
            w.setData(sqlDate);
            w.setMissao(missao);

            WorkshiftDAO.inserir(w);

            ErrorToast.showError("Workshift criado com sucesso!");
            dispose();
        } catch (NumberFormatException e) {
            ErrorToast.showError("IDs inválidos!");
        } catch (Exception ex) {
            ErrorToast.showError("Erro ao salvar workshift.");
            ex.printStackTrace();
        }
    }

    public static void abrir() {
        SwingUtilities.invokeLater(() -> new CriarWorkshiftTela().setVisible(true));
    }
}
