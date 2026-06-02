package br.com.fatec.catalogo.services;

import br.com.fatec.catalogo.models.AuditoriaModel;
import br.com.fatec.catalogo.repositories.AuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditoriaService {

    @Autowired
    private AuditoriaRepository repository;

    public void registrar(String acao, String entidade, String nomeEntidade, String detalhes, String usuario) {
        repository.save(new AuditoriaModel(acao, entidade, nomeEntidade, detalhes, usuario));
    }

    public List<AuditoriaModel> listarTodos() {
        return repository.findAllByOrderByDataHoraDesc();
    }
}
