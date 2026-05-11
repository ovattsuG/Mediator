package fabricanerd;

import fabricanerd.componente.Impressora3D;
import fabricanerd.componente.SensorFilamento;
import fabricanerd.componente.SistemaNotificacao;
import fabricanerd.mediator.CentralControleProducao;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== FabricaNerdBR: Hub de Automação (Mediator) ===\n");

        // 1. Criar o Mediador
        CentralControleProducao mediador = new CentralControleProducao();

        // 2. Criar os Componentes (Colegas), passando o mediador
        SensorFilamento sensor = new SensorFilamento(mediador);
        Impressora3D impressora = new Impressora3D(mediador);
        SistemaNotificacao notificacao = new SistemaNotificacao(mediador);

        // 3. Registrar os componentes no Mediador
        mediador.setSensor(sensor);
        mediador.setImpressora(impressora);
        mediador.setNotificacao(notificacao);

        // 4. Simular Evento 1: Fim de filamento
        System.out.println("--- Cenário 1: Acabou o Filamento ---");
        sensor.detectarFimFilamento();

        System.out.println("\n--------------------------------------------------\n");

        // 5. Simular Evento 2: Impressão Concluída
        System.out.println("--- Cenário 2: Impressão Finalizada ---");
        impressora.finalizarImpressao();
    }
}
