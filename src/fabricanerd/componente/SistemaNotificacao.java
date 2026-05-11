package fabricanerd.componente;

import fabricanerd.mediator.MediadorProducao;

public class SistemaNotificacao extends Componente {

    public SistemaNotificacao(MediadorProducao mediador) {
        super(mediador);
    }

    public void avisarUsuario() {
        System.out.println("[SistemaNotificacao] Enviando Telegram/E-mail: ATENÇÃO! O filamento acabou. Por favor, reabasteça.");
    }

    public void gerarEtiquetaEnvio() {
        System.out.println("[SistemaNotificacao] Ação: Gerando etiqueta de envio para o cliente.");
    }
}
