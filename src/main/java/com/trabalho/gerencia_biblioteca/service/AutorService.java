package com.trabalho.gerencia_biblioteca.service;

import com.trabalho.gerencia_biblioteca.exception.RecursoNaoEncontradoException;
import com.trabalho.gerencia_biblioteca.model.Autor;
import com.trabalho.gerencia_biblioteca.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    public List<Autor> listarTodos() {
        return autorRepository.findAll();
    }

    public Autor buscarPorId(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Autor não encontrado com id: " + id));
    }

    public Autor salvar(Autor autor) {
        return autorRepository.save(autor);
    }

    public Autor atualizar(Long id, Autor dadosNovos) {
        Autor autor = buscarPorId(id);
        autor.setNome(dadosNovos.getNome());
        autor.setNacionalidade(dadosNovos.getNacionalidade());
        autor.setDataNascimento(dadosNovos.getDataNascimento());
        return autorRepository.save(autor);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        autorRepository.deleteById(id);
    }
}
