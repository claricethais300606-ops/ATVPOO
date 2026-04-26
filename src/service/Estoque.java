package service;

import java.util.*;

import model.Produto;

public class Estoque {

    private HashMap<String, Produto> produtosMap;
    private List<Produto> produtosList;

    public Estoque(){

        produtosMap=new HashMap<>();
        produtosList=new ArrayList<>();
    }

    public boolean cadastrarProduto(Produto p){

        if(produtosMap.containsKey(p.getCodigo())){
            return false;
        }

        produtosMap.put(p.getCodigo(),p);
        produtosList.add(p);

        return true;
    }

    public Produto buscarProdutoPorCodigo(String codigo){

        return produtosMap.get(codigo);
    }

    public boolean removerProduto(String codigo){

        Produto p=produtosMap.remove(codigo);

        if(p!=null){
            produtosList.remove(p);
            return true;
        }

        return false;
    }

    public boolean registrarEntrada(String codigo,int qtd){

        Produto p=produtosMap.get(codigo);

        if(p!=null){
            p.entradaEstoque(qtd);
            return true;
        }

        return false;
    }

    public boolean registrarSaida(String codigo,int qtd){

        Produto p=produtosMap.get(codigo);

        if(p!=null){
            return p.saidaEstoque(qtd);
        }

        return false;
    }

    public List<Produto> listarProdutos(){
        return produtosList;
    }

    public List<Produto> listarProdutosComEstoqueBaixo(int limite){

        List<Produto> baixos = new ArrayList<>();

        for(Produto p:produtosList){
            if(p.getQuantidade()<limite){
                baixos.add(p);
            }
        }

        return baixos;
    }

    public String gerarRelatorioGeral(){

        String relatorio="--- RELATÓRIO ---\n";

        for(Produto p:produtosList){
            relatorio+=p.exibirDetalhes()+"\n";
        }

        relatorio+="\nTotal produtos criados: "
                +Produto.getTotalProdutos();

        return relatorio;
    }
}
