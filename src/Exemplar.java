package modelo;

public class Exemplar {

    private String codigoPatrimonio;
    private EstadoConservacao estadoConservacao;
    private boolean disponivel;

    public Exemplar(String codigoPatrimonio, EstadoConservacao estadoConservacao) {
        this.codigoPatrimonio = codigoPatrimonio;
        this.estadoConservacao = estadoConservacao;
        this.disponivel = true;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public EstadoConservacao getEstadoConservacao() {
        return estadoConservacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public boolean verificarDisponibilidade() {
        return disponivel && estadoConservacao == EstadoConservacao.ADEQUADO;
    }

    public void atualizarDisponibilidade(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public void atualizarConservacao(EstadoConservacao estado) {
        this.estadoConservacao = estado;
    }
}