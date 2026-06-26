package com.trabalho.gerencia_biblioteca.service;

import com.trabalho.gerencia_biblioteca.exception.RecursoNaoEncontradoException;
import com.trabalho.gerencia_biblioteca.model.Categoria;
import com.trabalho.gerencia_biblioteca.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Categoria> listarTodas() {
        return categoriaRepository.findAll();
    }

    public Categoria buscarPorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada com id: " + id));
    }

    public Categoria salvar(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public Categoria atualizar(Long id, Categoria dadosNovos) {
        Categoria categoria = buscarPorId(id);
        categoria.setNome(dadosNovos.getNome());
        categoria.setDescricao(dadosNovos.getDescricao());
        return categoriaRepository.save(categoria);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        categoriaRepository.deleteById(id);
    }
}
