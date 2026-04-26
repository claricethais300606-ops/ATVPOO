package model;

public class ProdutoEletronico extends Produto{

    private int garantiaMeses;

    public ProdutoEletronico(
            String codigo,
            String nome,
            int quantidade,
            double preco,
            int garantiaMeses){

        super(codigo,nome,quantidade,preco);

        this.garantiaMeses=garantiaMeses;
    }

    public boolean possuiGarantiaEstendida(){
        return garantiaMeses>=12;
    }

    @Override
    public String exibirDetalhes(){

        return "\nELETRÔNICO"+
                "\nCódigo: "+getCodigo()+
                "\nNome: "+getNome()+
                "\nQtd: "+getQuantidade()+
                "\nPreço: "+getPreco()+
                "\nGarantia: "+garantiaMeses+" meses";
    }
}
