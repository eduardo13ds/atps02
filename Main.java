import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArvoreBinariaMorse arvore = new ArvoreBinariaMorse();
        arvore.inicializar();
        arvore.carregarAlfabeto();
        
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;
        
        System.out.println("==============================================");
        System.out.println("  Sistema de Arvore Binaria - Codigo Morse");
        System.out.println("==============================================");
        System.out.println();
        
        while (opcao != 6) {
            System.out.println("Menu de Opcoes:");
            System.out.println("1 - Inserir caractere");
            System.out.println("2 - Buscar caractere");
            System.out.println("3 - Remover caractere");
            System.out.println("4 - Exibir arvore");
            System.out.println("5 - Decodificar mensagem morse");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opcao: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine();
            
            System.out.println();
            
            if (opcao == 1) {
                System.out.print("Digite o codigo morse (ex: ...): ");
                String codigo = scanner.nextLine();
                System.out.print("Digite o caractere: ");
                String caractere = scanner.nextLine();
                arvore.inserir(codigo, caractere);
                System.out.println("Caractere inserido com sucesso!");
                System.out.println();
            } else if (opcao == 2) {
                System.out.print("Digite o codigo morse (ex: ...): ");
                String codigo = scanner.nextLine();
                String resultado = arvore.buscar(codigo);
                if (resultado.length() > 0) {
                    System.out.println("Caractere encontrado: " + resultado);
                } else {
                    System.out.println("Caractere nao encontrado!");
                }
                System.out.println();
            } else if (opcao == 3) {
                System.out.print("Digite o codigo morse a remover (ex: ...): ");
                String codigo = scanner.nextLine();
                arvore.remover(codigo);
                System.out.println("Caractere removido!");
                System.out.println();
            } else if (opcao == 4) {
                arvore.exibir();
                System.out.println();
            } else if (opcao == 5) {
                System.out.print("Digite a mensagem em codigo morse (separe por espaco): ");
                String mensagem = scanner.nextLine();
                String decodificada = arvore.decodificarMensagem(mensagem);
                System.out.println("Mensagem decodificada: " + decodificada);
                System.out.println();
            } else if (opcao == 6) {
                System.out.println("Encerrando o programa...");
            } else {
                System.out.println("Opcao invalida!");
                System.out.println();
            }
        }
        
        scanner.close();
    }
}
