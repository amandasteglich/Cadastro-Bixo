
/**
 * Escreva uma descrição da classe AppBicho aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
import java.util.Scanner;

public class AppBicho {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CadastroBicho cadastro = new CadastroBicho(5);

        int opcao = -1;

        do {
            System.out.println("\n========= MENU APPBICHO =========");
            System.out.println("1. Adicionar Bicho");
            System.out.println("2. Mostrar Todos os Bichos");
            System.out.println("3. Contar Bichos Cadastrados");
            System.out.println("4. Procurar Bicho por Nome");
            System.out.println("5. Remover Bicho por Nome");
            System.out.println("0. Sair do Programa");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do bicho: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite a idade do bicho: ");
                    int idade = scanner.nextInt();
                    scanner.nextLine(); 
                    System.out.print("Digite a cor do bicho: ");
                    String cor = scanner.nextLine();
                    
                    Bicho novoBicho = new Bicho(nome, idade, cor);
                    if (cadastro.adicionaBicho(novoBicho)) {
                        System.out.println("Sucesso: Bicho adicionado ao vetor!");
                    } else {
                        System.out.println("Erro: O vetor está cheio!");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Lista de Bichos ---");
                    cadastro.mostraTodos();
                    break;

                case 3:
                    System.out.println("Quantidade de bichos armazenados: " + cadastro.contaBichos());
                    break;

                case 4:
                    System.out.print("Digite o nome que deseja procurar: ");
                    String nomeBusca = scanner.nextLine();
                    if (cadastro.procuraNome(nomeBusca)) {
                        System.out.println("Resultado: Encontrado! Este bicho existe no vetor.");
                    } else {
                        System.out.println("Resultado: Bicho não encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Digite o nome do bicho que deseja remover: ");
                    String nomeRemover = scanner.nextLine();
                    cadastro.removeNome(nomeRemover);
                    break;

                case 0:
                    System.out.println("Encerrando o sistema AppBicho. Até mais!");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        } while (opcao != 0);
    }
}