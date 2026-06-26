package com.trabalho.gerencia_biblioteca.service;

import com.trabalho.gerencia_biblioteca.exception.RecursoNaoEncontradoException;
import com.trabalho.gerencia_biblioteca.exception.RegraDeNegocioException;
import com.trabalho.gerencia_biblioteca.model.Emprestimo;
import com.trabalho.gerencia_biblioteca.model.Livro;
import com.trabalho.gerencia_biblioteca.model.Membro;
import com.trabalho.gerencia_biblioteca.model.StatusLivro;
import com.trabalho.gerencia_biblioteca.repository.EmprestimoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmprestimoService {

    private static final int LIMITE_EMPRESTIMOS_POR_MEMBRO = 3;

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    @Autowired
    private LivroService livroService;

    @Autowired
    private MembroService membroService;

    public List<Emprestimo> listarTodos() {
        return emprestimoRepository.findAll();
    }

    public List<Emprestimo> listarAtivos() {
        return emprestimoRepository.findByDataDevolucaoIsNull();
    }

    public Emprestimo buscarPorId(Long id) {
        return emprestimoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Empréstimo não encontrado com id: " + id));
    }

    public Emprestimo realizarEmprestimo(Long idLivro, Long idMembro) {
        Livro livro = livroService.buscarPorId(idLivro);
        Membro membro = membroService.buscarPorId(idMembro);

        // Regra 2: livro precisa estar disponível
        if (livro.getStatus() != StatusLivro.DISPONIVEL) {
            throw new RegraDeNegocioException(
                "O livro '" + livro.getTitulo() + "' não está disponível para empréstimo."
            );
        }

        // Regra 1: membro não pode ter mais de 3 empréstimos ativos
        long emprestimosAtivos = emprestimoRepository.countByMembroAndDataDevolucaoIsNull(membro);
        if (emprestimosAtivos >= LIMITE_EMPRESTIMOS_POR_MEMBRO) {
            throw new RegraDeNegocioException(
                "O membro '" + membro.getNome() + "' já possui " + LIMITE_EMPRESTIMOS_POR_MEMBRO +
                " empréstimos ativos. Devolva um livro antes de realizar novo empréstimo."
            );
        }

        livro.setStatus(StatusLivro.EMPRESTADO);

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setLivro(livro);
        emprestimo.setMembro(membro);
        emprestimo.setDataEmprestimo(LocalDate.now());

        return emprestimoRepository.save(emprestimo);
    }

    public Emprestimo registrarDevolucao(Long idEmprestimo) {
        Emprestimo emprestimo = buscarPorId(idEmprestimo);

        if (!emprestimo.isAtivo()) {
            throw new RegraDeNegocioException("Este empréstimo já foi devolvido em: " + emprestimo.getDataDevolucao());
        }

        emprestimo.setDataDevolucao(LocalDate.now());
        emprestimo.getLivro().setStatus(StatusLivro.DISPONIVEL);

        return emprestimoRepository.save(emprestimo);
    }
}
