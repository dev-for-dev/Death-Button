public class ContadorController {
    private ContadorModel model;
    private ContadorView view;

    public ContadorController(ContadorModel model, ContadorView view) {
        this.model = model;
        this.view = view;

        this.view.addAdicionarMorteListener(e -> adicionarMorte());
        this.view.addResetarListener(e -> resetarContador());
    }

    public void iniciar() {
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