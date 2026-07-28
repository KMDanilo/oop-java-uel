import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DataDecorator extends NotificacaoDecorator{//decoracao, implementa o NotificacaoDecorator
    public DataDecorator(Notificacao notificacaoDecorada){
        super(notificacaoDecorada);
    }

    public void enviar(String mensagem){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        mensagem = mensagem + " - Atualizado em: " + LocalDateTime.now().format(formatter);
        super.enviar(mensagem);
    }
}