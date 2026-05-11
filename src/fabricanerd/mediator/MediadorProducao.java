package fabricanerd.mediator;

import fabricanerd.componente.Componente;

public interface MediadorProducao {
    void comunicar(Componente remetente, String evento);
}
