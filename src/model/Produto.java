package model;

public abstract class Produto {

    private final String codigo;
    private String nome;
    private int quantidade;
    private double preco;

    private static int totalProdutos = 0;

    public Produto(String codigo,String nome,int quantidade,double preco){

        if(quantidade<0 || preco<0){
            throw new IllegalArgumentException("Valores inválidos");
        }

        this.codigo = codigo;
        this.nome=nome;
        this.quantidade=quantidade;
        this.preco=preco;

        totalProdutos++;
    }

    public String getCodigo(){
        return codigo;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome=nome;
    }

    public int getQuantidade(){
        return quantidade;
    }

    public double getPreco(){
        return preco;
    }

    public void setPreco(double preco){
        this.preco=preco;
    }

    // FINAL
    public final void entradaEstoque(int qtd){
        if(qtd>0){
            quantidade+=qtd;
        }
    }

    // SOBRECARGA
    public final void entradaEstoque(int qtd,String observacao){
        entradaEstoque(qtd);
        System.out.println("Observação: "+observacao);
    }

    public boolean saidaEstoque(int qtd){

        if(qtd<=quantidade && qtd>0){
            quantidade-=qtd;
            return true;
        }

        return false;
    }

    // SOBRECARGA
    public boolean saidaEstoque(int qtd,boolean permitirZerar){

        if(permitirZerar){
            if(qtd<=quantidade){
                quantidade-=qtd;
                return true;
            }
        }

        return saidaEstoque(qtd);
    }

    public static int getTotalProdutos(){
        return totalProdutos;
    }

    public abstract String exibirDetalhes();
}