package ec.edu.uce.web.resource;

import java.util.List;

import ec.edu.uce.application.service.ReporteService;
import ec.edu.uce.domain.model.Reporte;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.core.MediaType;

@Path("/reporte")
public class ReporteResource {

    @Inject
    private ReporteService reporteService;

    @Path("/porId/{id1}")
    @GET
    public Reporte buscarPorId(@PathParam("id1") Integer id) {
        return this.reporteService.buscarPorId(id);
    }

    @Path("/todos")
    @GET
    public List<Reporte> buscarTodos() {
        return this.reporteService.buscarTodos();
    }

    @Path("/guardar")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public void guardar(Reporte reporte) {
        this.reporteService.guardar(reporte);
    }

    @Path("actualizar/{id}")
    @PUT
    public void actualizar(Reporte reporteA,@PathParam("id") Integer id) {
        this.reporteService.actualizar(reporteA, id);
    }

    @Path("eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id") Integer id) {
        this.reporteService.eliminar(id);
    }
}