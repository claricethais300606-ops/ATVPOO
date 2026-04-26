package model;

public class ProdutoVestuario extends Produto{

    private String tamanho;
    private String material;

    public ProdutoVestuario(
            String codigo,
            String nome,
            int quantidade,
            double preco,
            String tamanho,
            String material){

        super(codigo,nome,quantidade,preco);

        this.tamanho=tamanho;
        this.material=material;
    }

    public boolean isTamanhoUnico(){
        return tamanho.equalsIgnoreCase("único");
    }

    public double calcularPrecoPromocional(double percentual){
        return getPreco()-(getPreco()*percentual/100);
    }

    @Override
    public String exibirDetalhes(){

        return "\nVESTUÁRIO"+
                "\nCódigo: "+getCodigo()+
                "\nNome: "+getNome()+
                "\nQtd: "+getQuantidade()+
                "\nPreço: "+getPreco()+
                "\nTamanho: "+tamanho+
                "\nMaterial: "+material;
    }
}
