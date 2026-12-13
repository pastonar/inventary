package com.warehouse.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.warehouse.domain.planillaAsistencia.PlanillaAsistencia;
import com.warehouse.domain.planillasAsistencia.PlanillasAsistencia;

public interface PlanillasAsistenciaRepository extends CrudRepository<PlanillasAsistencia, Integer>{
	//seleccionr por Id
	
	@Query("select p from PlanillasAsistencia  p where p.empleado.numId = :numId")
	Optional<PlanillasAsistencia> findByIdPlanilla(int numId) ;
	
	@Query("select p from PlanillasAsistencia p where p.entrada between :d1 and :d2")
	public List<PlanillasAsistencia> findAllByDate(LocalDateTime d1,LocalDateTime d2);
	
	
	@Query("select p from PlanillasAsistencia p where p.idPlanilla = :planillaId")
	public List<PlanillasAsistencia> findByIdPlanilla(Integer planillaId);

	// recuperar todas las planillas
	@Query("select p from PlanillasAsistencia p")
	 List<PlanillasAsistencia> findAll() ;
	
	//@Query("select e from PlanillasAsistencia  e where e.idPlanilla  in (:idFacturas)")
	//@Query(value="select * from detalle_facturas  as e where e.id_factura  in  (:idFacturas)",nativeQuery = true)

	@Query("select p from PlanillasAsistencia   p where  p.empleado.numId = :numId  and horasTrabajadas = 0")
	Optional<PlanillasAsistencia> findBynumId(String numId);
	
	
	
	@Query(value="select count(*) from Planilla ",nativeQuery = true)
	long countAll(String descripcion);
	
	// planillas por empleado
	@Query("select p from PlanillasAsistencia  p where  p.empleado.idEmpleado = :idEmpleado")
	List<PlanillasAsistencia> findAllByidCliente(Long idEmpleado) ;
	
}
