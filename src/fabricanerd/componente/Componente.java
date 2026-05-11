package fabricanerd.componente;

import fabricanerd.mediator.MediadorProducao;

public abstract class Componente {
    protected MediadorProducao mediador;

    public Componente(MediadorProducao mediador) {
        this.mediador = mediador;
    }
}
