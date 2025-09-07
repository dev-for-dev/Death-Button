public class ContadorController {
    private ContadorModel model;
    private ContadorView view;

    public ContadorController(ContadorModel model, ContadorView view) {
        this.model = model;
        this.view = view;

        // Configura as ações dos botões
        this.view.addAdicionarMorteListener(e -> adicionarMorte());
        this.view.addResetarListener(e -> resetarContador());
    }

    public void iniciar() {
        // Define o valor inicial na View com base no Model
        view.atualizarContadores(model.getContador(), model.getMortesHoje());
    }

    private void adicionarMorte() {
        model.incrementar();
        view.atualizarContadores(model.getContador(), model.getMortesHoje());
    }

    private void resetarContador() {
        model.resetar();
        view.atualizarContadores(model.getContador(), model.getMortesHoje());
    }
}