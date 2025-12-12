package com.javaNaty.padaria.infrastructure.repository;

import com.javaNaty.padaria.infrastructure.entitys.Cadastro;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CadastroRepository extends MongoRepository<Cadastro, String> {
}
