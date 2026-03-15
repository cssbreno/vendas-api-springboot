package io.github.cssbreno.vendas_api.controller;

import io.github.cssbreno.vendas_api.model.Produto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// * Essa classe vai receber requisições REST
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @PostMapping
    public Produto salvar(@RequestBody Produto produto) {
        // * Aqui a gente vai salvar o produto no banco de dados
        System.out.println("Produto salvo: " + produto);
        return produto;
    }
}
