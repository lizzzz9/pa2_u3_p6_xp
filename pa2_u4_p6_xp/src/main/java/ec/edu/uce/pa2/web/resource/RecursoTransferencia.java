package ec.edu.uce.pa2.web.resource;

import ec.edu.uce.pa2.application.service.TransferenciaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/transferencia")
public class RecursoTransferencia {
    @Inject
    private TransferenciaService service;

    @Path("/realizar")
    @POST
    public String realizarTranseferencia(TransferenciaResource transferencia) {

        return this.service.realizarTransferencia(transferencia.getCuentaOrigen(), transferencia.getCuentaDestino(),
                transferencia.getMonto());

    }

    @Path("/realizarReactiva")
    @POST
    public String realizarTranseferenciaReactiva(TransferenciaResource transferencia) {

        return this.service.realizarTransferenciaReactiva(transferencia.getCuentaOrigen(), transferencia.getCuentaDestino(),
                transferencia.getMonto());
                
    }
}
