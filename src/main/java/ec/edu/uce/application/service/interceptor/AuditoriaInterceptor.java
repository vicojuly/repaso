package ec.edu.uce.application.service.interceptor;

import ec.edu.uce.domain.model.Evento;
import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Any;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
@Auditoria
@Interceptor
@Priority(1)
public class AuditoriaInterceptor {

    @Inject
    @Any
    private Instance<TipoAuditoria> tipoAuditorias;

    @AroundInvoke
    public Object registrarAuditoria(InvocationContext context) throws Exception {
        // 1. Obtenemos los argumentos/parámetros del método interceptado
        Object[] args = context.getParameters();

        // 2. Verificamos que existan parámetros para no tener un NullPointerException
        if (args != null && args.length > 0) {
            
            // 3. Obtenemos el nombre de la clase del primer parámetro
            String tipoParametro = args[0].getClass().getSimpleName();

            // 4. Validamos si el parámetro es de tipo "Evento"
            if (tipoParametro.equals("Evento")) {
                Evento e = (Evento) args[0];

                System.out.println("\n--- INICIO AUDITORÍA ---");
                
                // Ejecutamos todas las auditorías inyectadas (Memorando, Mail, SMS, etc.)
                for (TipoAuditoria tipo : tipoAuditorias) {
                    tipo.auditar(e);
                }
                
                System.out.println("--------------------------");
            } else {
                // Si el método tiene @Auditoria pero no recibe un Evento, solo imprimimos un log básico
                System.out.println("\n[AUDITORIA] Operación '" + context.getMethod().getName() + "' ejecutada.");
            }
        }

        // 5. Finalmente, abrimos la puerta para que el método original se ejecute
        return context.proceed();
    }
}