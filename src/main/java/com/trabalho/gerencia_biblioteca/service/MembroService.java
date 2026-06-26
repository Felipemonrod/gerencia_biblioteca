package com.trabalho.gerencia_biblioteca.service;

import com.trabalho.gerencia_biblioteca.exception.RecursoNaoEncontradoException;
import com.trabalho.gerencia_biblioteca.model.Membro;
import com.trabalho.gerencia_biblioteca.repository.MembroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembroService {

    @Autowired
    private MembroRepository membroRepository;

    public List<Membro> listarTodos() {
        return membroRepository.findAll();
    }

    public Membro buscarPorId(Long id) {
        return membroRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Membro não encontrado com id: " + id));
    }

    public Membro salvar(Membro membro) {
        return membroRepository.save(membro);
    }

    public Membro atualizar(Long id, Membro dadosNovos) {
        Membro membro = buscarPorId(id);
        membro.setNome(dadosNovos.getNome());
        membro.setEndereco(dadosNovos.getEndereco());
        membro.setTelefone(dadosNovos.getTelefone());
        membro.setEmail(dadosNovos.getEmail());
        return membroRepository.save(membro);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        membroRepository.deleteById(id);
    }
}
