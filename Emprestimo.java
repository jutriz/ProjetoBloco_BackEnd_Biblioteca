package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {

    private Membro membro;
    private Exemplar exemplar;
    private LocalDate dataRetirada;
    private LocalDate prazoDevolucao;
    private LocalDate dataDevolucao;

    public Emprestimo(Membro membro, Exemplar exemplar,
                      LocalDate dataRetirada, LocalDate prazoDevolucao) {
        this.membro = membro;
        this.exemplar = exemplar;
        this.dataRetirada = dataRetirada;
        this.prazoDevolucao = prazoDevolucao;
        this.dataDevolucao = null;
    }

    public Membro getMembro() {
        return membro;
    }

    public Exemplar getExemplar() {
        return exemplar;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public LocalDate getPrazoDevolucao() {
        return prazoDevolucao;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void registrarDevolucao(LocalDate data) {
        if (!estaAtivo()) {
            throw new IllegalStateException("Emprestimo ja encerrado.");
        }

        this.dataDevolucao = data;
    }

    public long calcularDiasAtraso() {
        LocalDate dataReferencia = dataDevolucao != null
                ? dataDevolucao
                : LocalDate.now();

        if (dataReferencia.isAfter(prazoDevolucao)) {
            return ChronoUnit.DAYS.between(prazoDevolucao, dataReferencia);
        }

        return 0;
    }

    public boolean estaAtivo() {
        return dataDevolucao == null;
    }
}