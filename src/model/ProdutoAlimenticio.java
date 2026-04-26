package model;

public class ProdutoAlimenticio extends Produto{

    private String dataValidade;

    public ProdutoAlimenticio(
            String codigo,
            String nome,
            int quantidade,
            double preco,
            String dataValidade){

        super(codigo,nome,quantidade,preco);

        this.dataValidade=dataValidade;
    }

    public String getDataValidade(){
        return dataValidade;
    }

    @Override
    public String exibirDetalhes(){

        return "\nALIMENTÍCIO" +
                "\nCódigo: "+getCodigo()+
                "\nNome: "+getNome()+
                "\nQtd: "+getQuantidade()+
                "\nPreço: "+getPreco()+
                "\nValidade: "+dataValidade;
    }
}
