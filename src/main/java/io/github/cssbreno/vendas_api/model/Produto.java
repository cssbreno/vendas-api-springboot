package io.github.cssbreno.vendas_api.model;


// * POJO - Plain Old Java Object
import lombok.Data;

@Data
public class Produto {

    private String id;
    private String nome;
    private String descricao;
    private double preco;
}
