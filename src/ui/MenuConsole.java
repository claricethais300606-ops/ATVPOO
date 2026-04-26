package ui;

import java.util.Scanner;

import model.*;
import service.Estoque;
import util.GeradorCodigo;

public class MenuConsole {

    private Scanner scanner;
    private Estoque estoque;

    public MenuConsole(Estoque estoque){
        this.estoque=estoque;
        scanner=new Scanner(System.in);
    }

    public void iniciar(){

        int op;

        do{

            exibirMenu();
            op=scanner.nextInt();
            scanner.nextLine();

            switch(op){

                case 1:
                    cadastrarProduto();
                    break;

                case 2:
                    listarProdutos();
                    break;

                case 3:
                    buscarProduto();
                    break;

                case 4:
                    registrarEntrada();
                    break;

                case 5:
                    registrarSaida();
                    break;

                case 6:
                    System.out.println(
                     estoque.gerarRelatorioGeral()
                    );
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }

        }while(op!=0);
    }

    private void exibirMenu(){

        System.out.println("\n1-Cadastrar");
        System.out.println("2-Listar");
        System.out.println("3-Buscar");
        System.out.println("4-Entrada");
        System.out.println("5-Saída");
        System.out.println("6-Relatório");
        System.out.println("0-Sair");
    }

    private void cadastrarProduto(){

        System.out.println(
         "1-Alimentício 2-Eletrônico 3-Vestuário"
        );

        int tipo=scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nome: ");
        String nome=scanner.nextLine();

        System.out.print("Quantidade: ");
        int qtd=scanner.nextInt();

        System.out.print("Preço: ");
        double preco=scanner.nextDouble();
        scanner.nextLine();

        Produto p=null;

        if(tipo==1){

            System.out.print("Validade: ");
            String validade=scanner.nextLine();

            p=new ProdutoAlimenticio(
                    GeradorCodigo.gerarCodigo("ALI-"),
                    nome,qtd,preco,validade
            );
        }

        if(tipo==2){

            System.out.print("Garantia: ");
            int garantia=scanner.nextInt();

            p=new ProdutoEletronico(
                    GeradorCodigo.gerarCodigo("ELE-"),
                    nome,qtd,preco,garantia
            );
        }

        if(tipo==3){

            scanner.nextLine();

            System.out.print("Tamanho: ");
            String tamanho=scanner.nextLine();

            System.out.print("Material: ");
            String material=scanner.nextLine();

            p=new ProdutoVestuario(
                    GeradorCodigo.gerarCodigo("VES-"),
                    nome,qtd,preco,
                    tamanho,
                    material
            );
        }

        if(estoque.cadastrarProduto(p)){
            System.out.println("Cadastrado.");
        }
    }

    private void listarProdutos(){

        for(Produto p: estoque.listarProdutos()){
            System.out.println(p.exibirDetalhes());
        }
    }

    private void buscarProduto(){

        System.out.print("Código: ");
        String cod=scanner.nextLine();

        Produto p=
          estoque.buscarProdutoPorCodigo(cod);

        if(p!=null)
            System.out.println(
               p.exibirDetalhes()
            );
        else
            System.out.println("Não encontrado");
    }

    private void registrarEntrada(){

        System.out.print("Código:");
        String cod=scanner.nextLine();

        System.out.print("Qtd:");
        int qtd=scanner.nextInt();
        scanner.nextLine();

        estoque.registrarEntrada(cod,qtd);
    }

    private void registrarSaida(){

        System.out.print("Código:");
        String cod=scanner.nextLine();

        System.out.print("Qtd:");
        int qtd=scanner.nextInt();
        scanner.nextLine();

        if(!estoque.registrarSaida(cod,qtd)){
            System.out.println("Saída inválida.");
        }
    }

}
