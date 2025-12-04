package com.uninter.cidadeemrede.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uninter.cidadeemrede.model.Ocorrencia;
import com.uninter.cidadeemrede.repository.OcorrenciaRepository;

@RestController
@RequestMapping("/ocorrencias") // O endereço será http://localhost:8080/ocorrencias
@CrossOrigin(origins = "*") // Libera acesso para qualquer site (Front-end)
public class OcorrenciaController {

    @Autowired
    private OcorrenciaRepository ocorrenciaRepo;

    // 1. GET: Listar tudo
    // Quando acessar GET /ocorrencias, retorna a lista do banco
    @GetMapping
    public List<Ocorrencia> listarTodas() {
        return ocorrenciaRepo.findAll();
    }
    
    @org.springframework.web.bind.annotation.PutMapping("/{id}/status")
    public Ocorrencia atualizarStatus(@org.springframework.web.bind.annotation.PathVariable Long id, @org.springframework.web.bind.annotation.RequestBody String novoStatus) {
        return ocorrenciaRepo.findById(id).map(ocorrencia -> {
            // O Java recebe o texto (ex: "RESOLVIDO") e converte para o Enum
            ocorrencia.setStatus(com.uninter.cidadeemrede.model.StatusOcorrencia.valueOf(novoStatus));
            return ocorrenciaRepo.save(ocorrencia);
        }).orElse(null);
    }

    // 2. POST: Criar nova
    // Quando enviar um POST com JSON, salva no banco
    @PostMapping
    public Ocorrencia criarNova(@RequestBody Ocorrencia novaOcorrencia) {
        return ocorrenciaRepo.save(novaOcorrencia);
    }
}