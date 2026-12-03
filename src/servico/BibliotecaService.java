
package servico;

import excecao.RegraNegocioException;
import modelo.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BibliotecaService {

    private List<Membro> membros;
    private List<Livro> livros;
    private List<Exemplar> exemplares;
    private List<Emprestimo> emprestimos;
    private List<Reserva> reservas;
    private List<Multa> multas;

    private int limiteEmprestimos = 3;
    private BigDecimal valorDiarioMulta;

    public BibliotecaService(BigDecimal valorDiarioMulta) {
        this.membros = new ArrayList<>();
        this.livros = new ArrayList<>();
        this.exemplares = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
        this.reservas = new ArrayList<>();
        this.multas = new ArrayList<>();
        this.valorDiarioMulta = valorDiarioMulta;
    }

    public void cadastrarMembro(Membro membro) {
        membros.add(membro);
    }

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
    }

    public void cadastrarExemplar(Livro livro, Exemplar exemplar) {
        if (!livros.contains(livro)) {
            throw new RegraNegocioException("Livro nao cadastrado.");
        }

        exemplares.add(exemplar);
        livro.adicionarExemplar(exemplar);
    }

    public List<Livro> consultarAcervo() {
        return new ArrayList<>(livros);
    }

    public List<Multa> consultarMultas() {
        return new ArrayList<>(multas);
    }

    public int contarEmprestimosAtivos(Membro membro) {
        int quantidade = 0;

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getMembro().equals(membro)
                    && emprestimo.estaAtivo()) {
                quantidade++;
            }
        }

        return quantidade;
    }

    private void validarCadastro(Membro membro) {
        if (membro == null || !membros.contains(membro)) {
            throw new RegraNegocioException("Membro nao cadastrado.");
        }
    }

    private void validarLimiteEmprestimos(Membro membro) {
        if (contarEmprestimosAtivos(membro) >= limiteEmprestimos) {
            throw new RegraNegocioException(
                    "Limite de emprestimos atingido."
            );
        }
    }

    private void validarDisponibilidade(Exemplar exemplar) {
        if (exemplar == null || !exemplares.contains(exemplar)) {
            throw new RegraNegocioException("Exemplar nao cadastrado.");
        }

        if (!exemplar.verificarDisponibilidade()) {
            throw new RegraNegocioException(
                    "Exemplar indisponivel ou danificado."
            );
        }
    }

    public Emprestimo solicitarEmprestimo(
            Membro membro, Exemplar exemplar) {

        LocalDate retirada = LocalDate.now();

        return solicitarEmprestimo(
                membro, exemplar, retirada, retirada.plusDays(14)
        );
    }

    public Emprestimo solicitarEmprestimo(
            Membro membro,
            Exemplar exemplar,
            LocalDate retirada,
            LocalDate prazo) {

        validarCadastro(membro);
        validarLimiteEmprestimos(membro);
        validarDisponibilidade(exemplar);

        Emprestimo emprestimo = new Emprestimo(
                membro, exemplar, retirada, prazo
        );

        emprestimos.add(emprestimo);
        exemplar.atualizarDisponibilidade(false);

        return emprestimo;
    }

    public void registrarDevolucao(Emprestimo emprestimo) {
        registrarDevolucao(emprestimo, LocalDate.now());
    }

    public void registrarDevolucao(
            Emprestimo emprestimo, LocalDate dataDevolucao) {

        if (emprestimo == null || !emprestimos.contains(emprestimo)) {
            throw new RegraNegocioException("Emprestimo nao encontrado.");
        }

        if (!emprestimo.estaAtivo()) {
            throw new RegraNegocioException("Emprestimo ja encerrado.");
        }

        emprestimo.registrarDevolucao(dataDevolucao);

        emprestimo.getExemplar().atualizarDisponibilidade(true);

        long diasAtraso = emprestimo.calcularDiasAtraso();

        if (diasAtraso > 0) {
            Multa multa = new Multa(
                    emprestimo, valorDiarioMulta, diasAtraso
            );

            multas.add(multa);
        }
    }

    public Reserva solicitarReserva(Membro membro, Livro livro) {
        validarCadastro(membro);

        if (livro == null || !livros.contains(livro)) {
            throw new RegraNegocioException("Livro nao cadastrado.");
        }

        if (livro.consultarDisponibilidade()) {
            throw new RegraNegocioException(
                    "Livro disponivel. Reserva nao necessaria."
            );
        }

        Reserva reserva = new Reserva(membro, livro, LocalDate.now());
        reservas.add(reserva);

        return reserva;
    }

    public void registrarPagamentoMulta(Multa multa) {
        if (multa == null || !multas.contains(multa)) {
            throw new RegraNegocioException("Multa nao encontrada.");
        }

        multa.registrarPagamento();
    }
}
