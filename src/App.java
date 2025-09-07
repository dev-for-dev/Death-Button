import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        // Garante que a interface gráfica seja criada na thread correta
        SwingUtilities.invokeLater(() -> {
            ContadorModel model = new ContadorModel();
            ContadorView view = new ContadorView();
            ContadorController controller = new ContadorController(model, view);

            controller.iniciar();
            view.getFrame().setVisible(true);
        });
    }
}