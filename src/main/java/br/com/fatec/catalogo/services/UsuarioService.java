package br.com.fatec.catalogo.services;

import br.com.fatec.catalogo.models.UsuarioModel;
import br.com.fatec.catalogo.repositories.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public void salvar(UsuarioModel usuario) {
        if (usuario.getUsername() == null || usuario.getUsername().isBlank()) {
            throw new IllegalArgumentException("O username e obrigatorio.");
        }

        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            throw new IllegalArgumentException("A senha e obrigatoria.");
        }

        if (usuario.getRole() == null || usuario.getRole().isBlank()) {
            throw new IllegalArgumentException("O perfil de acesso e obrigatorio.");
        }

        String usernameNormalizado = usuario.getUsername().trim();
        if (repository.existsByUsernameIgnoreCase(usernameNormalizado)) {
            throw new IllegalArgumentException("Ja existe um usuario com este username.");
        }

        usuario.setUsername(usernameNormalizado);
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        repository.save(usuario);
    }
}
