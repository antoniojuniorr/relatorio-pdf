package io.github.antoniojuniorr.generatepdf.runner;

import io.github.antoniojuniorr.generatepdf.runner.model.Produto;
import io.github.antoniojuniorr.generatepdf.runner.model.Venda;

import java.util.ArrayList;

public class RelatorioRunner {

    public static void main(String[] args) {
        Venda venda = new Venda("Marquês da Sapucaí", new ArrayList<Produto>());
        venda.addProdutoAoCarrinho(new Produto("Pinga", 2, 0.10));
        venda.addProdutoAoCarrinho(new Produto("Pão com mortadela", 1, 1.0));
        venda.addProdutoAoCarrinho(new Produto("Linguiça", 2, 0.90));
        venda.addProdutoAoCarrinho(new Produto("Gorgonzola", 3, 10.90));

        RelatorioPDFSimples relatorioPdfSimples = new RelatorioPDFSimples(venda);
        relatorioPdfSimples.gerarCabecalho();
        relatorioPdfSimples.gerarCorpo();
        relatorioPdfSimples.gerarRodape();
        relatorioPdfSimples.imprimir();
    }
}
