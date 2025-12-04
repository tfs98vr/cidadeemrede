package com.uninter.cidadeemrede.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uninter.cidadeemrede.model.Ocorrencia;
import java.util.List;

public interface OcorrenciaRepository extends JpaRepository<Ocorrencia, Long> {

}
