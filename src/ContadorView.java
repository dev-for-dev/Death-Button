import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;

public class ContadorView {
    private JFrame frame;
    private JLabel totalLabel;
    private JLabel hojeLabel;
    private JButton btnMorte;
    private JButton btnReset;

    public ContadorView() {
        frame = new JFrame("☠ Contador de Mortes ☠");

        BackgroundPanel mainPanel = new BackgroundPanel("/data/images/Background.png");
        frame.setContentPane(mainPanel);
        mainPanel.setLayout(null);

        ImageIcon deathIcon = new ImageIcon(getClass().getResource("/data/images/ButtonDeath.png"));
        ImageIcon resetIcon = new ImageIcon(getClass().getResource("/data/images/ButtonReset.png"));

        btnMorte = new JButton(deathIcon);
        btnReset = new JButton(resetIcon);

        configureTransparentButton(btnMorte);
        configureTransparentButton(btnReset);

        // Usando uma cor mais quente (como a luz da vela) e uma fonte mais robusta.
        Color corTextoPrincipal = new Color(255, 239, 213); // Um branco "papiro"
        Color corTextoSecundario = new Color(180, 180, 180); // Um cinza claro

        totalLabel = new JLabel("Total de Mortes: 0", SwingConstants.CENTER);
        totalLabel.setFont(new Font("Georgia", Font.BOLD, 26)); // Fonte mais elegante e legível
        totalLabel.setForeground(corTextoPrincipal);

        hojeLabel = new JLabel("Mortes Hoje: 0", SwingConstants.CENTER);
        hojeLabel.setFont(new Font("Georgia", Font.PLAIN, 22)); // Tamanho menor, mas ainda legível
        hojeLabel.setForeground(corTextoSecundario);

        // Posiciona os textos na face escura do altar para máximo contraste.
        totalLabel.setBounds(30, 10, 300, 35);
        hojeLabel.setBounds(30, 95, 300, 25);

        int btnWidth = deathIcon.getIconWidth();
        int btnHeight = deathIcon.getIconHeight();
        int totalWidthBotoes = btnWidth * 2 + 20;
        int startX = (360 - totalWidthBotoes) / 2 -5;

        // Posiciona os botões mais abaixo, no "chão" da cena.
        btnMorte.setBounds(startX, 165, btnWidth, btnHeight);
        btnReset.setBounds(startX + btnWidth + 20, 165, btnWidth, btnHeight);

        mainPanel.add(totalLabel);
        mainPanel.add(hojeLabel);
        mainPanel.add(btnMorte);
        mainPanel.add(btnReset);

        frame.setSize(360, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
    }

    // --- NOVO: EFEITO ROLLOVer NOS BOTÕES ---
    private void configureTransparentButton(JButton button) {
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Guarda a posição original do botão para o efeito de "zoom"
        final Rectangle originalBounds = button.getBounds();

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Ao entrar com o mouse, aumenta o botão em 10%
                Rectangle bounds = button.getBounds();
                int newWidth = (int) (bounds.width * 1.1);
                int newHeight = (int) (bounds.height * 1.1);
                int newX = bounds.x - (newWidth - bounds.width) / 2;
                int newY = bounds.y - (newHeight - bounds.height) / 2;
                button.setBounds(newX, newY, newWidth, newHeight);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // Ao sair, restaura o tamanho e posição originais
                button.setBounds(button.getBounds()); // Precisa pegar a posição atual para recalcular
                Rectangle currentBounds = button.getBounds();
                int originalWidth = (int) (currentBounds.width / 1.1);
                int originalHeight = (int) (currentBounds.height / 1.1);
                int originalX = currentBounds.x + (currentBounds.width - originalWidth) / 2;
                int originalY = currentBounds.y + (currentBounds.height - originalHeight) / 2;
                button.setBounds(originalX, originalY, originalWidth, originalHeight);
            }
        });
    }

    // O resto da classe continua igual...
    public JFrame getFrame() {
        return frame;
    }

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