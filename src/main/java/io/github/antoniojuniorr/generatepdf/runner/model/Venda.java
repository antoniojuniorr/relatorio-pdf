package io.github.antoniojuniorr.generatepdf.runner.model;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class Venda {
    private LocalDate dataVenda;
    private String nomeCliente;
    private List<Produto> produtosVendidos;

    public Venda(String nomeCliente, List<Produto> arrayList) {
        this.dataVenda = LocalDate.now();
        this.nomeCliente = nomeCliente;
        this.produtosVendidos = arrayList;
    }

    public Double calcularValorTotalCarrinho() {
        Double total = 0d;
        for (Produto produtosVendido : produtosVendidos) {
            total += produtosVendido.calcularPreco();
        }
        return total;
    }

    public void addProdutoAoCarrinho(Produto produto) {
        this.produtosVendidos.add(produto);
    }
}
