package com.uninter.cidadeemrede;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uninter.cidadeemrede.model.Ocorrencia;
import com.uninter.cidadeemrede.model.StatusOcorrencia;
import com.uninter.cidadeemrede.model.TipoPerfil;
import com.uninter.cidadeemrede.model.Usuario;
import com.uninter.cidadeemrede.repository.OcorrenciaRepository;
import com.uninter.cidadeemrede.repository.UsuarioRepository;

import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(UsuarioRepository usuarioRepo, OcorrenciaRepository ocorrenciaRepo) {
        return args -> {
            // Verifica se já tem dados para não duplicar
            if (usuarioRepo.count() == 0) {
                
                // 1. Criar um Cidadão de Teste
                Usuario cidadao = new Usuario();
                cidadao.setNome("João da Silva");
                cidadao.setEmail("joao@email.com");
                cidadao.setSenha("123456"); // Num sistema real, criptografaríamos isso
                cidadao.setTipoPerfil(TipoPerfil.CIDADAO);
                usuarioRepo.save(cidadao); // Salva no MySQL!

                // 2. Criar a Prefeitura de Teste
                Usuario prefeitura = new Usuario();
                prefeitura.setNome("Prefeitura Municipal");
                prefeitura.setEmail("admin@cidade.gov.br");
                prefeitura.setSenha("admin");
                prefeitura.setTipoPerfil(TipoPerfil.PREFEITURA);
                usuarioRepo.save(prefeitura);

                // 3. Criar uma Ocorrência de Teste
                Ocorrencia buraco = new Ocorrencia();
                buraco.setTitulo("Buraco na Rua das Flores");
                buraco.setDescricao("Um buraco enorme impedindo a passagem de carros.");
                buraco.setEndereco("Rua das Flores, 123, Centro");
                buraco.setCategoria("Pavimentação");
                buraco.setStatus(StatusOcorrencia.ABERTO);
                buraco.setUsuario(cidadao); // Associa ao João
                ocorrenciaRepo.save(buraco);

                System.out.println("✅ Dados de teste inseridos com sucesso!");
            }
        };
    }
}