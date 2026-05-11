package fabricanerd.componente;

import fabricanerd.mediator.MediadorProducao;

public class SensorFilamento extends Componente {

    public SensorFilamento(MediadorProducao mediador) {
        super(mediador);
    }

    public void detectarFimFilamento() {
        System.out.println("[SensorFilamento] Detectado: O filamento/resina ACABOU!");
        mediador.comunicar(this, "ACABOU");
    }
}
