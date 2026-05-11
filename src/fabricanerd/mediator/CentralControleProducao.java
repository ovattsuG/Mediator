package fabricanerd.mediator;

import fabricanerd.componente.Componente;
import fabricanerd.componente.Impressora3D;
import fabricanerd.componente.SensorFilamento;
import fabricanerd.componente.SistemaNotificacao;

public class CentralControleProducao implements MediadorProducao {

    private Impressora3D impressora;
    private SensorFilamento sensor;
    private SistemaNotificacao notificacao;

    // Métodos para registrar os componentes no mediador
    public void setImpressora(Impressora3D impressora) {
        this.impressora = impressora;
    }

    public void setSensor(SensorFilamento sensor) {
        this.sensor = sensor;
    }

    public void setNotificacao(SistemaNotificacao notificacao) {
        this.notificacao = notificacao;
    }

    @Override
    public void comunicar(Componente remetente, String evento) {
        if (remetente == sensor && evento.equals("ACABOU")) {
            System.out.println("-> Mediador interceptou: Fim de filamento. Coordenando ações...");
            if (impressora != null) impressora.pausar();
            if (notificacao != null) notificacao.avisarUsuario();
        } 
        else if (remetente == impressora && evento.equals("CONCLUIDO")) {
            System.out.println("-> Mediador interceptou: Impressão finalizada. Coordenando ações...");
            if (notificacao != null) notificacao.gerarEtiquetaEnvio();
        }
    }
}
