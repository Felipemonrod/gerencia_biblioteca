package com.trabalho.gerencia_biblioteca.repository;

import com.trabalho.gerencia_biblioteca.model.Emprestimo;
import com.trabalho.gerencia_biblioteca.model.Membro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {

    List<Emprestimo> findByDataDevolucaoIsNull();

    long countByMembroAndDataDevolucaoIsNull(Membro membro);
}
