package com.javaNaty.padaria.infrastructure.repository;

import com.javaNaty.padaria.infrastructure.entitys.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface UsuarioRepository extends MongoRepository<Usuario, Integer> {

    Optional<Usuario> findByCpf(String cpf);
    void deleteByCpf(String cpf);
}
