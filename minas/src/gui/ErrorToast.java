package gui;

import javax.swing.*;
import java.awt.*;

public class ErrorToast extends JDialog {

    public ErrorToast(String message) {
        setTitle("Erro");
        setSize(300, 150);
        setLocationRelativeTo(null); // centraliza na tela
        setModal(true); // bloqueia até fechar

        // Layout
        setLayout(new BorderLayout());

        // Mensagem
        JLabel label = new JLabel(message, SwingConstants.CENTER);
        label.setForeground(Color.RED);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        add(label, BorderLayout.CENTER);

        // Botão OK
        JButton okButton = new JButton("OK");
        okButton.addActionListener(e -> dispose());
        JPanel panel = new JPanel();
        panel.add(okButton);
        add(panel, BorderLayout.SOUTH);
    }

    public static void showError(String message) {
        ErrorToast window = new ErrorToast(message);
        window.setVisible(true);
    }
}
