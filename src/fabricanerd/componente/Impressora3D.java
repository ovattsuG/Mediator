package fabricanerd.componente;

import fabricanerd.mediator.MediadorProducao;

public class Impressora3D extends Componente {

    public Impressora3D(MediadorProducao mediador) {
        super(mediador);
    }

    public void pausar() {
        System.out.println("[Impressora3D] Ação: Impressão PAUSADA para evitar perda da peça.");
    }

    public void finalizarImpressao() {
        System.out.println("[Impressora3D] Evento: Impressão CONCLUIDA com sucesso!");
        mediador.comunicar(this, "CONCLUIDO");
    }
}
