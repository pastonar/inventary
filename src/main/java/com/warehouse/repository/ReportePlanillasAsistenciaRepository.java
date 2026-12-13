package com.warehouse.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;


import com.warehouse.domain.planillasAsistencia.ReportePlanillasAsistencia;
import com.warehouse.dto.ReportePlanillaAsistenciaDTO;
import com.warehouse.dto.ReportePlanillasAsistenciaDTO;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;

public interface ReportePlanillasAsistenciaRepository extends CrudRepository<ReportePlanillasAsistencia, Integer> {

	// repore de horas trabajadas por empleado en un rango de horas dada 
	
	@Query(value= "SELECT fecha_planilla,id_empleado,abreviatura,"
			+ "num_identificacion,nombre_completo, horas_totales "
			+ "FROM  reporte_asistencia "
			+ "where fecha_planilla between :fecha1 and :fecha2  " 
			,nativeQuery = true)
	
	 List<ReportePlanillasAsistencia> reportByHoursAndDate(LocalDateTime fecha1,LocalDateTime fecha2);

	
	@Query(value= "select id_empleado, abreviatura,num_identificacion, "
			+ "nombre_completo,sum(horas_totales) as horas_totales "
			+ "from reporte_asistencia "
			+ "where fecha_planilla between :fecha1 and :fecha2 "
			+ "group by id_empleado;",nativeQuery = true)
	
	 List<ReportePlanillasAsistenciaDTO> reportByWorkingHoursByDate(LocalDate fecha1,LocalDate fecha2);
	
	@Query(value= "select id_empleado, abreviatura,num_identificacion, "
			+ "nombre_completo,count(*) as horas_totales "
			+ "from reporte_asistencia "
			+ "where fecha_planilla between  :fecha1 and :fecha2 "
			+ "group by id_empleado",nativeQuery = true)
	
	 List<ReportePlanillasAsistenciaDTO> reportByWorkingDaysByDate(LocalDate fecha1,LocalDate fecha2);
	
	
/*
 -- reporte asistencia totalizando horas en un rango de fechas dado
select id_empleado, abreviatura,num_identificacion, nombre_completo,sum(horas_totales) as horas_trabajadas
from reporte_asistencia
where fecha_planilla between '2026-09-02'and '2026-09-03'
group by id_empleado;

-- reporte asistencia totalizando dias en un rango de fechas dado
select id_empleado, abreviatura,num_identificacion, nombre_completo,count(*) as dias_trabajados
from reporte_asistencia
where fecha_planilla between '2026-09-02'and '2026-09-03'
group by id_empleado
 */

}
