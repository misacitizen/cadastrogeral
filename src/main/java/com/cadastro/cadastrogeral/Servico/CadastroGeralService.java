package com.cadastro.cadastrogeral.Servico;

import com.cadastro.cadastrogeral.Interface.CadastroGeralRepository;
import com.cadastro.cadastrogeral.Model.CadastroGeral;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CadastroGeralService {
    private final CadastroGeralRepository repository;

    public CadastroGeralService(CadastroGeralRepository repository) {
        this.repository = repository;
    }


    public List<CadastroGeral> buscarTodos(){
        return repository.findAll();
    }

    public CadastroGeral salvarNovo(CadastroGeral cadastro) {
        return repository.save(cadastro);
    }

    public void excluirCadastro(Long id) {
        repository.deleteById(id);
    }

    public CadastroGeral BuscarCadastroId(Long id) {
        return repository.findById(id). orElse(null);
    }

}



