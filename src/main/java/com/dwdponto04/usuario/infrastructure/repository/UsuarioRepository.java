package com.dwdponto04.usuario.infrastructure.repository;


import com.dwdponto04.usuario.infrastructure.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario,Long> {

    boolean existsByEmail(String email);

    //Classe do java util, evita o retorno de informações nulas.
    Optional <Usuario> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);
}
