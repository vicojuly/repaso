package ec.edu.uce.application.service;

import ec.edu.uce.application.service.interceptor.Auditoria;
import ec.edu.uce.domain.model.Evento;
import ec.edu.uce.infraestructure.repository.EventoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EventoService {

    @Inject
    EventoRepositoryImpl eventoRepositoryImpl;

    public void crearEvento(Evento evento){
        this.eventoRepositoryImpl.crear(evento);
    }
    public void actualizarEvento(Evento evento){
        this.eventoRepositoryImpl.actualizar(evento);
    }
    public Evento seleccionarPorIdEvento(Integer id){
        return this.eventoRepositoryImpl.seleccionarPorId(id);
    }
    public void eliminar(Integer id){
        this.eventoRepositoryImpl.eliminar(id);
    }

    @Auditoria
    public void registrarEvento(Evento evento){
        System.out.print("Guardando el evento: " + evento.getNombre());
    }
}
