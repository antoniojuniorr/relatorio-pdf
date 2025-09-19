package io.github.antoniojuniorr.generatepdf.runner.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Produto {
    private String nome;
    private Integer quantidade;
    private Double valor;

    public Double calcularPreco() {
        return this.quantidade * this.valor;
    }
}
