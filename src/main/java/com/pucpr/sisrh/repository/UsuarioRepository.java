package com.pucpr.sisrh.repository;

import com.pucpr.sisrh.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String> {

    List<Usuario> findByTipo(String tipo);

    List<Usuario> findByPerfil(String perfil);

    Optional<Usuario> findByNomeAndSenha(String nome, String senha);
}