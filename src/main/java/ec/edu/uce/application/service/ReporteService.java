package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Reporte;
import ec.edu.uce.infraestructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl reporteRepositoryImpl;

    public List<Reporte> buscarTodos() {
        return (List<Reporte>) this.reporteRepositoryImpl.findAll().list();
    }

    public Reporte buscarPorId(Integer id) {
        return this.reporteRepositoryImpl.findById(id);
    }

    public void guardar(Reporte reporte) {
        this.reporteRepositoryImpl.persist(reporte);
    }

    public void eliminar(Integer id) {
        this.reporteRepositoryImpl.delete(this.buscarPorId(id));
    }

    public void actualizar(Reporte reporteA, Integer id) {
        //no hace falta realizar explicitamnete un update
        Reporte reporteBase = this.buscarPorId(id);
        reporteBase.setNumero(reporteA.getNumero());
        reporteBase.setTitulo(reporteA.getTitulo());
        reporteBase.setDescripcion(reporteA.getDescripcion());
        reporteBase.setAutor(reporteA.getAutor());
        reporteBase.setFecha(reporteA.getFecha());
    }

    public void actualizar2(Reporte reporte) {
        Reporte reporteBase = this.buscarPorId(reporte.getId());

    }
}