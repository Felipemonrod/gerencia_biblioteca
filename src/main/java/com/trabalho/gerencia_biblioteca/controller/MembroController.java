package com.trabalho.gerencia_biblioteca.controller;

import com.trabalho.gerencia_biblioteca.model.Membro;
import com.trabalho.gerencia_biblioteca.service.MembroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/membros")
public class MembroController {

    @Autowired
    private MembroService membroService;

    @GetMapping
    public ResponseEntity<List<Membro>> listarTodos() {
        return ResponseEntity.ok(membroService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Membro> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(membroService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Membro> criar(@Valid @RequestBody Membro membro) {
        return ResponseEntity.status(HttpStatus.CREATED).body(membroService.salvar(membro));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Membro> atualizar(@PathVariable Long id, @Valid @RequestBody Membro membro) {
        return ResponseEntity.ok(membroService.atualizar(id, membro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        membroService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
