import java.util.ArrayList;
import java.util.List;

//Padrao do observer
public class Curso {
    private String nome;
    private String descricao;
    private List<Observer> observers = new ArrayList<>();

    public Curso(String nome, String descricao){
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome(){
        return nome;
    }

    public String getDescricao(){
        return descricao;
    }

    public void setNome(String nome){
        this.nome = nome;
        notificar("O nome do curso foi atualizado: " + nome);
    }

    public void setDescricao(String descricao){
        this.descricao = descricao;
        notificar("A descricao do curso foi atualizada: " + descricao);
    }

    //lista dos observadores, no caso os alunos
    public void inscrever(Observer observer){
        observers.add(observer);
    }
    public void desiscrever(Observer observer){
        observers.remove(observer);
    }

    public void notificar(String mensagem){
        for(Observer observer : observers){
            observer.atualiza(mensagem);
        }
    }

    public void atualizarCurso(String novaDescricao){
        setDescricao(novaDescricao);
    }

}