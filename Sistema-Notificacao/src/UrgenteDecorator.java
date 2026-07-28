public class UrgenteDecorator extends NotificacaoDecorator{//decoracao, implementa o NotificacaoDecorator
    public UrgenteDecorator(Notificacao notificacaoDecorada){
        super(notificacaoDecorada);
    }

    @Override
    public void enviar(String mensagem){
        mensagem = "URGENTE: " + mensagem;
        super.enviar(mensagem);
    }
}
