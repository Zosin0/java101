package org.zoser.banco;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response; 
import jakarta.transaction.Transactional;

@Path("/conta")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ContaResource {

    @Inject
    TransferenciaService service;

    @GET
    @Path("/{numero}/saldo")
    public Response consultar(@PathParam("numero") String numero) {

        Conta conta = Conta.buscaPorNumero(numero);
        if(conta == null){
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(conta).build(); 
    }

    @POST
    @Path("/pix")
    @Produces
    public Response realizarPix(PixDTO dados){

        if(service.realizarPix(dados.contaOrigem, dados.valor)){
            return Response.ok("{\"mensagem\": \"PIX realizado com sucesso!\"}").build();
        } else {
            return Response.status(400).entity("{\"erro\": \"Falha na transação\"}").build();
        }
    }

    @POST
    @Transactional
    public Response abrirConta(Conta novaConta){

        novaConta.persist();
        return Response.status(Response.Status.CREATED).entity(novaConta).build();
    }
}
