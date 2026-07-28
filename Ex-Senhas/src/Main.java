import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Senhas senha = new Senhas();
        Scanner scan = new Scanner(System.in);

        int escolha = 0;

        do{
            System.out.println("Escolha uma opção:");
            System.out.println("1. Emitir nova senha");
            System.out.println("2. Excluir da fila");
            System.out.println("3. Atender usuário");
            System.out.println("4. Buscar posição na fila");
            System.out.println("5. Imprimir fila");
            System.out.println("6. Sair");
            escolha = scan.nextInt();

            switch(escolha){
                case 1:
                    senha.novasenha();
                    break;
                case 2:
                    System.out.println("Qual senha quer remover? ");
                    int removersenha = scan.nextInt();
                    senha.excluirfila(removersenha);
                    break;
                case 3:
                    senha.atenderusuario();
                    break;
                case 4:
                    System.out.println("Qual senha quer buscar? ");
                    int senhabuscar = scan.nextInt();
                    senha.buscarposicao(senhabuscar);
                    break;
                case 5:
                    senha.imprimir();
                    break;
                case 6:
                    scan.close();
                    return;
                default:
                    System.out.println("Opção inválida");
            }
        }while(escolha != 6);
    }
}
