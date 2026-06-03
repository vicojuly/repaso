package ec.edu.uce;

import ec.edu.uce.application.service.EventoService;
import ec.edu.uce.domain.model.Evento;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import jakarta.persistence.Entity;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        EventoService eventoService;

        @Override
        public int run(String... args) throws Exception {

            Evento evento = new Evento();
            evento.setNombre("Inicio");
            evento.setTipoEvento("C");
            eventoService.crearEvento(evento);

            System.out.println(evento.toString());
            

            return 0;
        }
    }
}
