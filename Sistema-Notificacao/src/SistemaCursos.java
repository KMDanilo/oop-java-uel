import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaCursos{
    private static List<Curso> cursos = new ArrayList<>();
    private static List<Aluno> alunos = new ArrayList<>();

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        while(opcao != 6){
            System.out.println("Menu:");
            System.out.println("1: Cadastrar um novo curso");
            System.out.println("2: Atualizar informacoes de um curso existente");
            System.out.println("3: Inscrever aluno em notificacoes de um curso");
            System.out.println("4: Personalizar notificacoes de um aluno");
            System.out.println("5: Listar cursos cadastrados");
            System.out.println("6: Sair");
            opcao = scanner.nextInt();
            scanner.nextLine();//limpar buffer, n bugar

            switch(opcao){
                case 1:
                    cadastrarCurso(scanner);
                    break;
                case 2:
                    atualizarCurso(scanner);
                    break;
                case 3:
                    inscreverAluno(scanner);
                    break;
                case 4:
                    personalizarNotificacao(scanner);
                    break;
                case 5:
                    listarCursos();
                    break;
                case 6:
                    System.out.println("Fechando o programa");
                    break;
                default:
                    System.out.println("Opcao invalida");
            }
        }
    }

    private static void cadastrarCurso(Scanner scanner){
        System.out.println("Nome do curso:");
        String nome = scanner.nextLine();
        System.out.println("Descricao do curso:");
        String descricao = scanner.nextLine();
    
        cursos.add(new Curso(nome, descricao));
        System.out.println("Curso cadastrado");
    }

    private static void atualizarCurso(Scanner scanner){
        if(cursos.isEmpty()){
            System.out.println("Nenhum curso cadastrado");
            return;
        }

        listarCursos();
        System.out.println("Selecione o curso pelo numero: ");
        int index = scanner.nextInt() - 1;
        scanner.nextLine();

        if(index >= 0 && index < cursos.size()){
            Curso curso = cursos.get(index);
            System.out.println("Coloque a nova descricao: ");
            String descricao = scanner.nextLine();
            curso.atualizarCurso(descricao);
            System.out.println("Curso atualizado");
        }else{
            System.out.println("Curso invalido");
        }
    }

    private static void inscreverAluno(Scanner scanner){
        if(cursos.isEmpty()){
            System.out.println("Nenhum curso cadastrado");
            return;
        }

        System.out.println("Nome do aluno: ");
        String nomeAluno = scanner.nextLine();
        Aluno aluno = new Aluno(nomeAluno);
        alunos.add(aluno);

        listarCursos();
        System.out.println("Selecione o curso para inscricao pelo numero: ");
        int index = scanner.nextInt() - 1;
        scanner.nextLine();

        if(index >= 0 && index <cursos.size()){
            Curso curso = cursos.get(index);
            curso.inscrever(aluno);
            System.out.println("Aluno inscrito");
        }else{
            System.out.println("Curso invalido");
        }
    }

    private static void personalizarNotificacao(Scanner scanner){
        if(cursos.isEmpty()){
            System.out.println("Nenhum aluno cadastrado");
            return;
        }

        System.out.println("Alunos: ");
        for(int i = 0; i < alunos.size(); i++){
            System.out.println((i + 1) + ": " + alunos.get(i).getNome());
        }
        
        System.out.print("Selecione o aluno pelo numero: ");
        int index = scanner.nextInt() - 1;
        scanner.nextLine();
        if(index >= 0 && index < alunos.size()){
            Aluno aluno = alunos.get(index);
            Notificacao notificacao = new NotificacaoBase();

            System.out.println("Escolha o que quer personalizar: ");
            System.out.println("1: Adicionar URGENTE");
            System.out.println("2: Mensagem em letra maiuscula");
            System.out.println("3: Incluir data de atualizacao");
            System.out.println("4: Aplicar todas as opcoes");
            int escolha = scanner.nextInt();
            scanner.nextLine();

            switch(escolha){
                case 1:
                    notificacao = new UrgenteDecorator(notificacao);
                    break;
                case 2:
                    notificacao = new MaiusculasDecorator(notificacao);
                    break;
                case 3:
                    notificacao = new DataDecorator(notificacao);
                    break;
                case 4:
                    notificacao = new UrgenteDecorator(new MaiusculasDecorator(new DataDecorator(notificacao)));
                    break;
                default:
                    System.out.println("Opcao invalida");
                    return;
            }
            aluno.setNotificacao(notificacao);
            System.out.println("Notificacoes personalizadas para o aluno " + aluno.getNome());
        }else{
            System.out.println("Aluno invalido");
        }
    }

    private static void listarCursos(){
        if(cursos.isEmpty()){
            System.out.println("Nenhum curso cadastrado");
        }else{
            System.out.println("Cursos cadastrados: ");
            for(int i = 0; i < cursos.size(); i++){
                Curso curso = cursos.get(i);
                System.out.println((i + 1) + ": " + curso.getNome() + " - " + curso.getDescricao());
            }
        }
    }
}