package ec.edu.uce.application.service.interceptor;

import ec.edu.uce.domain.model.Evento;
import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(2)
public class AuditoriaMemorando implements TipoAuditoria{

    @Override
    public void auditar(Evento evento) {
        System.out.println("Auditando: " +evento.getNombre() + " tipo de evento: " +evento.getTipoEvento()+" auditoria: MEMORANDO");
    }
    
    
}
