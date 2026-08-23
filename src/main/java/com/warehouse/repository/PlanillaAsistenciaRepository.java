package com.warehouse.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;


import com.warehouse.domain.planillaAsistencia.PlanillaAsistencia;
import com.warehouse.domain.productos.Producto;
import com.warehouse.dto.PlanillaDTO;

public interface PlanillaAsistenciaRepository extends CrudRepository<PlanillaAsistencia, Integer>{

	@Query("select p from PlanillaAsistencia p where p.fecPlanilla between :d1 and :d2")
	public List<PlanillaAsistencia> findAllByDate(LocalDate d1,LocalDate d2);
	
	@Query("select p from PlanillaAsistencia  p where p.empleado.numId = :numId")
	Optional<PlanillaAsistencia> findBynumId(int numId) ;
	
	@Query(value ="select * from planillas_asistencia as  p where  p.id_empleado = :numId and p.fecha_planilla = :fecha  and horas_trabajadas = 0",nativeQuery = true)
	Optional<PlanillaAsistencia> findBynumIdAndDate2(int numId,LocalDate fecha);
	
	/*
	 * @Query("select p from PlanillaAsistencia  p where p.fecPlanilla = :fecha  and horasTrabajadas = 0"
	 * ) Optional<PlanillaAsistencia> findBynumIdAndDate3(LocalDate fecha);
	 * 
	 * 
	 * @Query("select p from PlanillaAsistencia  p where  p.empleado.numId = :numId1 and horasTrabajadas = 0"
	 * ) Optional<PlanillaAsistencia> findBynumIdAndDate1(String numId1);
	 */
	@Query("select p from PlanillaAsistencia  p where  p.empleado.numId = :numId and p.fecPlanilla = :fecha and   horasTrabajadas = 0")
	Optional<PlanillaAsistencia> findBynumIdAndDate(String numId,LocalDate fecha);
	
	
	@Query("select pa from PlanillaAsistencia pa where pa.idPlanillaAsistencia = :idPlanillaAsistencia")
	public List<PlanillaAsistencia> findByIdPlanilla(Integer idPlanillaAsistencia);

	@Query("select p from PlanillaAsistencia p")
	//@Query("SELECT m FROM Movie m WHERE m.title LIKE %:title%")
	 List<PlanillaAsistencia> findAll() ;
	
	@Query("select p from PlanillaAsistencia  p where p.idPlanillaAsistencia = :idPlanillaAsistencia")
	List<PlanillaAsistencia> findAllById(Integer idPlanillaAsistencia) ;
	
	@Query("select p from PlanillaAsistencia  p where p.idPlanillaAsistencia  = :idPlanillaAsistencia")
	List<PlanillaAsistencia> findByIdFactura(Long idPlanillaAsistencia) ; 
	
	@Query("select p from PlanillaAsistencia  p where p.idPlanillaAsistencia  in (:idFacturas)")
	//@Query(value="select * from detalle_facturas  as e where e.id_factura  in  (:idFacturas)",nativeQuery = true)

	List<PlanillaAsistencia>findByIdPlanillas (List<Integer> idFacturas) ;
	
	@Query(value="select count(*) from Planilla ",nativeQuery = true)
	long countByPresentacionYUnidad(String descripcion);
	
	// ventas por cliente
	@Query("select p from PlanillaAsistencia  p where  p.idPlanillaAsistencia = :idDetalle")
	List<PlanillaAsistencia> findAllByidCliente(Long idDetalle) ;
	
}
