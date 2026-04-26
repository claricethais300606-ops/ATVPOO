package util;

public class GeradorCodigo {

    private static int sequencial=1;

    public static String gerarCodigo(String prefixo){

        String codigo=
                prefixo+
                String.format("%03d",sequencial);

        sequencial++;

        return codigo;
    }

}
