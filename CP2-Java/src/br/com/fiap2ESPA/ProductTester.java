package br.com.fiap2ESPA;
import java.util.Scanner;

public class ProductTester {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ---------- Parte 1: Criar produtos diretamente ----------
        Produto p1 = new Produto(); // construtor padrão
        p1.setNumeroItem(101);
        p1.setNomeProduto("Gift card Xbox");
        p1.setQuantidadeEstoque(25);
        p1.setPreco(29.99);
        p1.setAtivo(false); // descontinuado

        Produto p2 = new Produto(102, "Luva de Boxe", 20, 229.90); // usando construtor com parâmetros
        Produto p3 = new Produto(103, "Caderno", 50, 15.90);
        Produto p4 = new Produto(104, "Caneta Azul", 100, 2.50);
        Produto p5 = new Produto(105, "Licença Windows 11", 10, 799.00);
        Produto p6 = new Produto(106, "Cadeira Escritório", 5, 399.90);

        // Exibindo todos
        System.out.println(p1);
        System.out.println("-----------------------------");
        System.out.println(p2);
        System.out.println("-----------------------------");

        // ---------- Parte 2: Criar produtos via Scanner ----------
        System.out.print("\nQuantos produtos deseja adicionar? (0 para sair): ");
        int maxSize;
        do {
            maxSize = sc.nextInt();
            if (maxSize < 0) {
                System.out.print("Valor incorreto inserido. Digite novamente: ");
            }
        } while (maxSize < 0);

        if (maxSize == 0) {
            System.out.println("Obrigado por utilizar nosso sistema de estoque!");
        } else {
            Produto[] produtos = new Produto[maxSize];

            for (int i = 0; i < maxSize; i++) {
                sc.nextLine(); // limpa o buffer

                System.out.println("\nProduto " + (i+1));
                System.out.print("Número do item: ");
                int tempNumber = sc.nextInt();
                sc.nextLine(); // limpa de novo

                System.out.print("Nome: ");
                String tempName = sc.nextLine();

                System.out.print("Quantidade: ");
                int tempQty = sc.nextInt();

                System.out.print("Preço: ");
                double tempPrice = sc.nextDouble();

                produtos[i] = new Produto(tempNumber, tempName, tempQty, tempPrice);
            }

            // Exibir produtos criados
            System.out.println("\n=== Lista de Produtos Inseridos ===");
            for (Produto prod : produtos) {
                System.out.println(prod);
                System.out.println("-----------------------------");
            }
        }

        sc.close();
    }
}
