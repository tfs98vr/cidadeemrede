package com.uninter.cidadeemrede.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uninter.cidadeemrede.model.Usuario;
import com.uninter.cidadeemrede.repository.UsuarioRepository;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*") // Libera para o Frontend
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    // 1. GET: Listar todos os usuários
    @GetMapping
    public List<Usuario> listarTodos() {
        return usuarioRepo.findAll();
    }

    // 2. POST: Criar novo usuário (Cadastro)
    @PostMapping
    public ResponseEntity<Object> criarUsuario(@RequestBody Usuario novoUsuario) {
        // REGRA DE NEGÓCIO: Validação de e-mail governamental
        if (novoUsuario.getTipoPerfil().name().equals("PREFEITURA")) {
            if (!novoUsuario.getEmail().endsWith("@voltaredonda.rj.gov.br")) {
                return ResponseEntity.status(403).body("Erro: Perfil Prefeitura exige e-mail @voltaredonda.rj.gov.br");
            }
        }
        
        Usuario salvo = usuarioRepo.save(novoUsuario);
        return ResponseEntity.ok(salvo);
    }
   
    @PostMapping("/login")
    public ResponseEntity<Usuario> fazerLogin(@RequestBody Usuario dadosLogin) {
        // 1. Busca no banco pelo e-mail
    	Usuario usuarioEncontrado = usuarioRepo.findByEmail(dadosLogin.getEmail()).orElse(null);
        
    	// 2. Verifica se achou e se a senha bate
    	if (usuarioEncontrado != null && usuarioEncontrado.getSenha().equals(dadosLogin.getSenha())) {
    	    return ResponseEntity.ok(usuarioEncontrado);
    	}

        // Fracasso: Retorna erro 401 (Não Autorizado)
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
}