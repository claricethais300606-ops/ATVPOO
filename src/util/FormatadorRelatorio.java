package util;

import java.util.List;
import model.Produto;

public class FormatadorRelatorio {

    public static String formatarProduto(Produto p){
        return p.exibirDetalhes();
    }

    public static String formatarListaProdutos(
            List<Produto> lista){

        String texto="";

        for(Produto p:lista){
            texto+=p.exibirDetalhes()+"\n";
        }

        return texto;
    }

}