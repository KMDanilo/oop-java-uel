public class NotificacaoBase implements Notificacao{//concreto do decorator
    @Override
    public void enviar(String mensagem){
        System.out.println(mensagem);
    }
}