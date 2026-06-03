package ec.edu.uce.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "Evento")
@NamedQueries({
    @NamedQuery(name ="Evento.seleccionarCritico", query= "SELECT e FROM Evento e WHERE e.tipoEvento= :tipoEvento")
})
public class Evento {

    @Id
    @SequenceGenerator(name = "sec_evento_generador", sequenceName = "sec_evento", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sec_evento_generador")
    @Column(name = "event_id")
    private Integer id;

    @Column(name = "event_nombre")
    private String nombre;

    @Column(name = "event_tipoEvento")
    private String tipoEvento;

    public Evento(){

    }
    
    public Evento(Integer id, String nombre, String tipoEvento) {
        this.id = id;
        this.nombre = nombre;
        this.tipoEvento = tipoEvento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(String tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    @Override
    public String toString() {
        return "Evento [id=" + id + ", nombre=" + nombre + ", tipoEvento=" + tipoEvento + "]";
    }
    
    


}
