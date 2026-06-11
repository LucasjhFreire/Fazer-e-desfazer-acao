import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PilhaAcao pilha = new PilhaAcao(5);

        int opcao = 0;

        while (opcao != 4) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Inserir ação");
            System.out.println("2 - Desfazer última ação");
            System.out.println("3 - Listar ações");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Descrição da ação: ");
                    String descricao = sc.nextLine();

                    pilha.push(new Acao(descricao));

                    break;

                case 2:

                    Acao removida = pilha.pop();

                    if (removida != null) {
                        System.out.println("Ação desfeita: " + removida);
                    } else {
                        System.out.println("Não há ações para desfazer.");
                    }

                    break;

                case 3:

                    pilha.display();

                    break;

                case 4:

                    System.out.println("Encerrando...");
                    break;

                default:

                    System.out.println("Opção inválida.");
            }
        }

        sc.close();
    }
}