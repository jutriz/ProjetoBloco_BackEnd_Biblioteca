package modelo;

import java.math.BigDecimal;

public class Multa {

    private Emprestimo emprestimo;
    private Membro membro;
    private BigDecimal valor;
    private SituacaoPagamento situacaoPagamento;

    public Multa(Emprestimo emprestimo, BigDecimal valorDiario, long diasAtraso) {
        this.emprestimo = emprestimo;
        this.membro = emprestimo.getMembro();
        this.valor = calcularValor(diasAtraso, valorDiario);
        this.situacaoPagamento = SituacaoPagamento.PENDENTE;
    }

    public Emprestimo getEmprestimo() {
        return emprestimo;
    }

    public Membro getMembro() {
        return membro;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public SituacaoPagamento getSituacaoPagamento() {
        return situacaoPagamento;
    }

    public BigDecimal calcularValor(long diasAtraso, BigDecimal valorDiario) {
        return valorDiario.multiply(BigDecimal.valueOf(diasAtraso));
    }

    public void registrarPagamento() {
        this.situacaoPagamento = SituacaoPagamento.PAGO;
    }
}