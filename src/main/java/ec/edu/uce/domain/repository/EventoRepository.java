package ec.edu.uce.domain.repository;

import java.util.List;

import ec.edu.uce.domain.model.Evento;

public interface EventoRepository {

    public void crear(Evento evento);
    public void actualizar(Evento evento);
    public Evento seleccionarPorId(Integer id);
    public void eliminar(Integer id);

    //typed
    public List<Evento> seleccionarTodos();
    //named
    public List<Evento> seleccionarCritico();
    //criteria
    public List<Evento> seleccionarNormal();
    
    //native
    public List<Evento> seleccionarPorNombre(String nombre);




}
