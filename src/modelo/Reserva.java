package modelo;

import java.time.LocalDate;

public class Reserva {

    private Membro membro;
    private Livro livro;
    private LocalDate dataReserva;
    private boolean ativa;

    public Reserva(Membro membro, Livro livro, LocalDate dataReserva) {
        this.membro = membro;
        this.livro = livro;
        this.dataReserva = dataReserva;
        this.ativa = true;
    }

    public Membro getMembro() {
        return membro;
    }

    public Livro getLivro() {
        return livro;
    }

    public LocalDate getDataReserva() {
        return dataReserva;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void cancelar() {
        this.ativa = false;
    }
}