import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        // Garante que a interface gráfica seja criada na thread correta (Event Dispatch Thread)
        SwingUtilities.invokeLater(() -> {
            // 1. Cria o Model (dados)
            ContadorModel model = new ContadorModel();

            // 2. Cria a View (interface)
            ContadorView view = new ContadorView();

            // 3. Cria o Controller para conectar os dois
            ContadorController controller = new ContadorController(model, view);

            // 4. Inicia o estado da view e a torna visível
            controller.iniciar();
            view.getFrame().setVisible(true);
        });
    }
}