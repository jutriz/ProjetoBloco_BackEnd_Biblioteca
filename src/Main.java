
import modelo.*;
import servico.BibliotecaService;
import excecao.RegraNegocioException;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        BibliotecaService biblioteca =
                new BibliotecaService(new BigDecimal("2.00"));

        System.out.println("=== SISTEMA DE BIBLIOTECA ===");

        // 1. Cadastro de usuarios
        Membro membro = new Membro(
                1, "Ana Silva", "2026001", TipoMembro.ALUNO
        );

        Bibliotecario bibliotecario =
                new Bibliotecario(2, "Carlos Souza");

        biblioteca.cadastrarMembro(membro);

        System.out.println("\n1. CADASTRO");
        System.out.println("Membro: " + membro.getNome());
        System.out.println("Bibliotecario: " + bibliotecario.getNome());

        // 2. Teste de polimorfismo
        System.out.println("\n2. POLIMORFISMO");

        Usuario usuario1 = membro;
        Usuario usuario2 = bibliotecario;

        System.out.println("Membro pode gerenciar: "
                + usuario1.podeGerenciarSistema());

        System.out.println("Bibliotecario pode gerenciar: "
                + usuario2.podeGerenciarSistema());

        // 3. Cadastro de livro e exemplar
        Livro livro = new Livro(
                "Dom Casmurro",
                "Machado de Assis",
                "9788535910663"
        );

        biblioteca.cadastrarLivro(livro);

        Exemplar exemplar = new Exemplar(
                "EX001", EstadoConservacao.ADEQUADO
        );

        biblioteca.cadastrarExemplar(livro, exemplar);

        // 4. Emprestimo e devolucao
        System.out.println("\n3. EMPRESTIMO E DEVOLUCAO");

        Emprestimo emprestimo =
                biblioteca.solicitarEmprestimo(membro, exemplar);

        System.out.println("Emprestimo registrado!");
        System.out.println("Retirada: " + emprestimo.getDataRetirada());
        System.out.println("Prazo: " + emprestimo.getPrazoDevolucao());

        biblioteca.registrarDevolucao(emprestimo);

        System.out.println("Devolucao registrada!");
        System.out.println("Exemplar disponivel: "
                + exemplar.isDisponivel());

        // 5. Teste de exemplar danificado
        System.out.println("\n4. TESTE DE EXEMPLAR DANIFICADO");

        Exemplar danificado = new Exemplar(
                "EX002", EstadoConservacao.DANIFICADO
        );

        biblioteca.cadastrarExemplar(livro, danificado);

        try {
            biblioteca.solicitarEmprestimo(membro, danificado);
            System.out.println("ERRO: emprestimo permitido.");
        } catch (RegraNegocioException e) {
            System.out.println("Bloqueio confirmado: " + e.getMessage());
        }

        // 6. Teste de exemplar indisponivel
        System.out.println("\n5. TESTE DE EXEMPLAR INDISPONIVEL");

        Exemplar indisponivel = new Exemplar(
                "EX003", EstadoConservacao.ADEQUADO
        );

        indisponivel.atualizarDisponibilidade(false);
        biblioteca.cadastrarExemplar(livro, indisponivel);

        try {
            biblioteca.solicitarEmprestimo(membro, indisponivel);
            System.out.println("ERRO: emprestimo permitido.");
        } catch (RegraNegocioException e) {
            System.out.println("Bloqueio confirmado: " + e.getMessage());
        }

        // 7. Teste do limite de emprestimos
        System.out.println("\n6. TESTE DO LIMITE DE EMPRESTIMOS");

        for (int i = 4; i <= 6; i++) {
            Exemplar unidade = new Exemplar(
                    "EX00" + i, EstadoConservacao.ADEQUADO
            );

            biblioteca.cadastrarExemplar(livro, unidade);
            biblioteca.solicitarEmprestimo(membro, unidade);
        }

        Exemplar quartoExemplar = new Exemplar(
                "EX007", EstadoConservacao.ADEQUADO
        );

        biblioteca.cadastrarExemplar(livro, quartoExemplar);

        try {
            biblioteca.solicitarEmprestimo(membro, quartoExemplar);
            System.out.println("ERRO: limite nao respeitado.");
        } catch (RegraNegocioException e) {
            System.out.println("Bloqueio confirmado: " + e.getMessage());
        }

        // 8. Teste de reserva
        System.out.println("\n7. TESTE DE RESERVA");

        Livro livroReservado = new Livro(
                "Memorias Postumas de Bras Cubas",
                "Machado de Assis",
                "9788535910664"
        );

        biblioteca.cadastrarLivro(livroReservado);

        Exemplar unidadeReservada = new Exemplar(
                "EX008", EstadoConservacao.ADEQUADO
        );

        unidadeReservada.atualizarDisponibilidade(false);

        biblioteca.cadastrarExemplar(
                livroReservado, unidadeReservada
        );

        Reserva reserva = biblioteca.solicitarReserva(
                membro, livroReservado
        );

        System.out.println("Reserva registrada: "
                + reserva.getLivro().getTitulo());

        // 9. Teste integrado de multa automatica
        System.out.println("\n8. TESTE DE MULTA AUTOMATICA");

        Membro segundoMembro = new Membro(
                3, "Pedro Santos", "2026002", TipoMembro.ALUNO
        );

        biblioteca.cadastrarMembro(segundoMembro);

        Livro livroAtrasado = new Livro(
                "Iracema", "Jose de Alencar", "9788535910665"
        );

        biblioteca.cadastrarLivro(livroAtrasado);

        Exemplar exemplarAtrasado = new Exemplar(
                "EX009", EstadoConservacao.ADEQUADO
        );

        biblioteca.cadastrarExemplar(livroAtrasado, exemplarAtrasado);

        Emprestimo emprestimoAtrasado =
                biblioteca.solicitarEmprestimo(
                        segundoMembro,
                        exemplarAtrasado,
                        LocalDate.of(2026, 11, 1),
                        LocalDate.of(2026, 11, 15)
                );

        biblioteca.registrarDevolucao(
                emprestimoAtrasado,
                LocalDate.of(2026, 11, 18)
        );

        System.out.println("Devolucao com atraso registrada!");

        Multa multa = biblioteca.consultarMultas().get(0);

        System.out.println("Dias de atraso: "
                + emprestimoAtrasado.calcularDiasAtraso());

        System.out.println("Multa gerada automaticamente: R$ "
                + multa.getValor());

        // 10. Teste de pagamento da multa
        System.out.println("\n9. TESTE DE PAGAMENTO");

        biblioteca.registrarPagamentoMulta(multa);

        System.out.println("Situacao do pagamento: "
                + multa.getSituacaoPagamento());

        System.out.println("\n=== SISTEMA ENCERRADO ===");
    }
}
