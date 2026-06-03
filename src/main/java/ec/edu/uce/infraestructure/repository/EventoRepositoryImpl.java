package ec.edu.uce.infraestructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.Evento;
import ec.edu.uce.domain.repository.EventoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Typed;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EventoRepositoryImpl implements EventoRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crear(Evento evento) {
        this.em.persist(evento);
    }

    @Override
    public void actualizar(Evento evento) {
        this.em.merge(evento);
    }

    @Override
    public Evento seleccionarPorId(Integer id) {
        return this.em.find(Evento.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(id);
    }

    //Typed
    @Override
    public List<Evento> seleccionarTodos() {
        TypedQuery<Evento> myQuery = this.em.createQuery("SELECT e FROM Evento e", Evento.class);
        return myQuery.getResultList();
    }

    //NAMED
    @Override
    public List<Evento> seleccionarCritico() {
        TypedQuery<Evento> myQuery = this.em.createNamedQuery("Evento.seleccionarCritico", Evento.class);
        return myQuery.getResultList();
    }

    //
    @Override
    public List<Evento> seleccionarNormal() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Evento> myQuery = cb.createQuery(Evento.class);
        Root<Evento> root = myQuery.from(Evento.class);
        myQuery.select(root);
        TypedQuery<Evento> query = this.em.createQuery(myQuery);
        return query.getResultList();
    }

    @Override
    public List<Evento> seleccionarPorNombre(String nombre) {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM Evento WHERE nombre = :nombre", Evento.class);
        myQuery.setParameter("nombre", nombre);
        return (List<Evento>) myQuery.getResultList();
    }

}
