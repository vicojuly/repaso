package ec.edu.uce.application.service.interceptor;

import ec.edu.uce.domain.model.Evento;

public interface TipoAuditoria {

    public void auditar(Evento evento);

}
