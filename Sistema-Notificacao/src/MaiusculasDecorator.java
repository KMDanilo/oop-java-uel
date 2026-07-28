public class MaiusculasDecorator extends NotificacaoDecorator{//decoracao, implementa o NotificacaoDecorator
    public MaiusculasDecorator(Notificacao notificacaoDecorada){
        super(notificacaoDecorada);
    }

    @Override
    public void enviar(String mensagem){
        mensagem = mensagem.toUpperCase();
        super.enviar(mensagem);
    }
}
