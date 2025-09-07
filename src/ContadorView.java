import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class ContadorView {
    private JFrame frame;
    private JLabel totalLabel;
    private JLabel hojeLabel;
    private JButton btnMorte;
    private JButton btnReset;

    public ContadorView() {
        frame = new JFrame("☠ Contador de Mortes ☠");
        frame.setLayout(new BorderLayout(10, 10));

        // Painel para os contadores (no centro)
        JPanel labelsPanel = new JPanel();
        labelsPanel.setLayout(new BoxLayout(labelsPanel, BoxLayout.Y_AXIS));

        totalLabel = new JLabel("Total de Mortes: 0");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 24));
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT); // Centraliza o texto

        // Criação e configuração do novo label
        hojeLabel = new JLabel("Mortes Hoje: 0");
        hojeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        hojeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        labelsPanel.add(totalLabel);
        labelsPanel.add(Box.createRigidArea(new Dimension(0, 10))); // Espaçamento
        labelsPanel.add(hojeLabel);

        frame.add(labelsPanel, BorderLayout.CENTER);

        // Painel para os botões (embaixo)
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));

        btnMorte = new JButton("+ Morte");
        btnMorte.setFont(new Font("Arial", Font.PLAIN, 18));
        buttonsPanel.add(btnMorte);

        btnReset = new JButton("Resetar");
        btnReset.setFont(new Font("Arial", Font.PLAIN, 18));
        buttonsPanel.add(btnReset);

        frame.add(buttonsPanel, BorderLayout.SOUTH);

        frame.setSize(320, 200); // Aumentamos um pouco a altura
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
    }

    public JFrame getFrame() {
        return frame;
    }

    // Método único para atualizar ambos os contadores
    public void atualizarContadores(int total, int hoje) {
        totalLabel.setText("Total de Mortes: " + total);
        hojeLabel.setText("Mortes Hoje: " + hoje);
    }

    public void addAdicionarMorteListener(ActionListener listener) {
        btnMorte.addActionListener(listener);
    }

    public void addResetarListener(ActionListener listener) {
        btnReset.addActionListener(listener);
    }
}