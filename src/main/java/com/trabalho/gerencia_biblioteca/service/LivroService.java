package com.trabalho.gerencia_biblioteca.service;

import com.trabalho.gerencia_biblioteca.exception.RecursoNaoEncontradoException;
import com.trabalho.gerencia_biblioteca.model.Autor;
import com.trabalho.gerencia_biblioteca.model.Categoria;
import com.trabalho.gerencia_biblioteca.model.Livro;
import com.trabalho.gerencia_biblioteca.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private AutorService autorService;

    @Autowired
    private CategoriaService categoriaService;

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    public Livro buscarPorId(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Livro não encontrado com id: " + id));
    }

    public List<Livro> buscarPorTitulo(String titulo) {
        return livroRepository.findByTituloContainingIgnoreCase(titulo);
    }

    public Livro salvar(Livro livro) {
        Autor autor = autorService.buscarPorId(livro.getAutor().getId());
        Categoria categoria = categoriaService.buscarPorId(livro.getCategoria().getId());
        livro.setAutor(autor);
        livro.setCategoria(categoria);
        return livroRepository.save(livro);
    }

    public Livro atualizar(Long id, Livro dadosNovos) {
        Livro livro = buscarPorId(id);
        Autor autor = autorService.buscarPorId(dadosNovos.getAutor().getId());
        Categoria categoria = categoriaService.buscarPorId(dadosNovos.getCategoria().getId());

        livro.setTitulo(dadosNovos.getTitulo());
        livro.setIsbn(dadosNovos.getIsbn());
        livro.setAnoPublicacao(dadosNovos.getAnoPublicacao());
        livro.setAutor(autor);
        livro.setCategoria(categoria);
        return livroRepository.save(livro);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        livroRepository.deleteById(id);
    }
}
