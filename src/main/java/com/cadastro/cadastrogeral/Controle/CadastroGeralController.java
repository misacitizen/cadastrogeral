package com.cadastro.cadastrogeral.Controle;

import com.cadastro.cadastrogeral.Model.CadastroGeral;
import com.cadastro.cadastrogeral.Servico.CadastroGeralService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/cadastro")
public class CadastroGeralController {
    private final CadastroGeralService service;

    public CadastroGeralController(CadastroGeralService service) {
        this.service = service;
    }

    @GetMapping
    public List<CadastroGeral> buscarCadastroSalvo() {
        return service.buscarTodos();
    }

    @GetMapping("/{id}")
    public CadastroGeral bucsarCadastro(@PathVariable Long id) {
        return service.BuscarCadastroId(id);
    }

    @PostMapping
    public CadastroGeral salvarCadastroNovo(@RequestBody CadastroGeral cadastro) {
        return service.salvarNovo(cadastro);
    }

    @PutMapping("/{id}")
    public CadastroGeral atualizarCadastro(@PathVariable Long id, @RequestBody CadastroGeral novoCadastro) {
        CadastroGeral cadastro = service.BuscarCadastroId(id);
        if (cadastro == null) return null;
        cadastro.setNomeProduto(novoCadastro.getNomeProduto());
        cadastro.setDescricaProduto(novoCadastro.getDescricaProduto());
        cadastro.setQuantidadeProduto(novoCadastro.getQuantidadeProduto());
        return service.salvarNovo(cadastro);
    }
}
