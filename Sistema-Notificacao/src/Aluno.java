public class Aluno implements Observer {
    private String nome;
    private Notificacao notificacao;

    public Aluno(String nome){
        this.nome = nome;
        this.notificacao = new NotificacaoBase();
    }

    public String getNome(){
        return nome;
    }

    public void setNotificacao(Notificacao notificacao){
        this.notificacao = notificacao;
    }

    @Override
    public void atualiza(String mensagem){
        System.out.print("Notificacao para " + nome + ": ");
        notificacao.enviar(mensagem);
    }
}