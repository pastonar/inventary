package com.warehouse.controller;

import java.net.URI;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.warehouse.domain.planillaAsistencia.PlanillaAsistencia;
import com.warehouse.domain.planillasAsistencia.PlanillasAsistencia;
import com.warehouse.repository.PlanillaAsistenciaRepository;
import com.warehouse.repository.PlanillasAsistenciaRepository;
import com.warehouse.domain.empleados.Empleado;
import com.warehouse.repository.EmpleadoRepository;
import com.warehouse.dto.RangoFechas;
import com.warehouse.dto.RangosFecha;

import jakarta.validation.Valid;

@RestController
public class PlanillasAsistenciaController {

	@Autowired
	private PlanillasAsistenciaRepository planillasAsistenciaRepository;
	
	@Autowired
	private EmpleadoRepository empleadoRepository;
	
	@PreAuthorize("hasRole('ROLE_ADMIN')") 
	@GetMapping("/planillasAsistenciaXNit")
	public ResponseEntity<?> getAsistenciaBynumId(@PathVariable int numId) {
		Optional<PlanillasAsistencia> e = planillasAsistenciaRepository.findByIdPlanilla(numId);
		return new ResponseEntity<> (e, HttpStatus.OK);  
	}
	
	 
	
	  @PreAuthorize("hasRole('ROLE_ADMIN')")
	  @GetMapping("/planillasAsistenciaXFecha") 
	  ResponseEntity<List<PlanillasAsistencia>> 
	  getAllPlanillasByDate(@RequestParam LocalDateTime fecha1,@RequestParam LocalDateTime fecha2) { 
		  List<PlanillasAsistencia> allPlanillas =
		 planillasAsistenciaRepository.findAllByDate(fecha1, fecha2); 
		  return new ResponseEntity<>(allPlanillas, HttpStatus.OK); }
	  
	  @PreAuthorize("hasRole('ROLE_ADMIN')")
	  @GetMapping("/asistenciasXNumId") 
	  public ResponseEntity<?>
	  getAsistenciaByDate(@RequestParam String numId) { 
		  // recuperar empleado
		  Optional<Empleado> empleado = Optional.empty();
		  Optional<PlanillasAsistencia> asistente = Optional.empty();
		  // verificar que exista como empleado
		  empleado = empleadoRepository.findByNumId(numId);
		  //Optional<PlanillaAsistencia> asistente;
		  PlanillasAsistencia asistencia; 
		  //asistente = planillaAsistenciaRepository.findBynumIdAndDate3(fecha);  
		  //System.out.println(asistente.isEmpty());
		  if (empleado.isEmpty()) // no existe
			  asistencia = new PlanillasAsistencia();   
		  else // si existe el empleado
		  {
			  asistente = planillasAsistenciaRepository.findBynumId(numId);  
			
			  if (asistente.isEmpty()) // no existe el asistente
			  {
				  asistencia = new PlanillasAsistencia();  
				  asistencia.setEmpleado(empleado.get());
			  }

			  else //si existe el asistente
			  {
 			  asistencia = asistente.get(); 
			  }


	  	  }
		  return new ResponseEntity<> (asistencia, HttpStatus.OK); 
	  }
	  
	  
	
	@GetMapping("/PlanillasAsistencia/{IdPlanillaAsistencia}")
	public PlanillasAsistencia getplanillaAsistencia(@PathVariable int IdPlanilla) {
		Optional<PlanillasAsistencia> asistente = Optional.empty();
		asistente = planillasAsistenciaRepository.findByIdPlanilla(IdPlanilla);
		PlanillasAsistencia asistencia;
		//Empleado empleado = empleadoRepository.findByNumId(numId);
		if (asistente.isEmpty()) // no existe el asistente
		  {
			  asistencia = new PlanillasAsistencia();  
			  asistencia.setEmpleado(new Empleado());
		  }

		  else //si existe el asistente
		  {
		  asistencia = asistente.get(); 
		  }
		return  asistencia ;
	}
	
	
	
	//Crear un nuevo equipo
	@CrossOrigin(origins = "*") 
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@PostMapping("/nuevaPlanillasAsistencia")
	public ResponseEntity<?> createplanillaAsistencia(@RequestBody PlanillasAsistencia detalleplanilla) {
		/*
		 * System.out.println(detalleplanilla.toString());
		 * System.out.println("entrada "+detalleplanilla.getEntrada());
		 * System.out.println("salida "+detalleplanilla.getSalida());
		 */	HttpHeaders responseHeaders = new HttpHeaders();
			detalleplanilla = planillasAsistenciaRepository.save(detalleplanilla);
		URI newProductoUri = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(detalleplanilla.getIdPlanilla())
				.toUri();
		responseHeaders.setLocation(newProductoUri);
		return new ResponseEntity<>(null,responseHeaders, HttpStatus.CREATED);
	}
	
	//Borrar un equipo OK
	@DeleteMapping("/PlanillasAsistencia/{idPlanillaAsistencia}")
	public ResponseEntity<?> deleteplanillaAsistencia(@PathVariable int idPlanillaAsistencia) {
	
		planillasAsistenciaRepository.deleteById(idPlanillaAsistencia);
	return new ResponseEntity<>(HttpStatus.OK);
	}
	 
	
	//Actualizar un empleado OK
	
	@PatchMapping("/planillasAsistencia/{idPlanillaAsistencia}")
		@CrossOrigin(origins = "*") 
		public ResponseEntity<?> updateplanillaAsistencia(@PathVariable int idPlanillaAsistencia,
														  @RequestBody RangosFecha rangosFechas) 
		{
		Optional<PlanillasAsistencia> planillasAsistencia = planillasAsistenciaRepository.findById(idPlanillaAsistencia);
		if (planillasAsistencia.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); 
        }
		System.out.println("PATCH");
		System.out.println(rangosFechas.getHoraEntrada());
		System.out.println(rangosFechas.getHoraSalida());
		planillasAsistencia.get().setEntrada(rangosFechas.getHoraEntrada());
		planillasAsistencia.get().setSalida(rangosFechas.getHoraSalida());
		planillasAsistenciaRepository.save(planillasAsistencia.get());
		return new ResponseEntity<>(HttpStatus.OK);  
		}
		
	
	@PostMapping(value="/planillasAsistencia/saveGroup")
	public ResponseEntity<?> saveGroupClient(@RequestBody List<PlanillasAsistencia> detallesPlanilla) {
		//HttpHeaders responseHeaders = new HttpHeaders();
		List<PlanillasAsistencia> allAsistentes = new ArrayList<PlanillasAsistencia>();
		for (PlanillasAsistencia detallePlanilla : detallesPlanilla) {
			planillasAsistenciaRepository.save(detallePlanilla);
			  allAsistentes.add(detallePlanilla);
	        }
		 return ResponseEntity.ok(allAsistentes);
		 //return new ResponseEntity<>(null, responseHeaders,HttpStatus.CREATED);
	}
	
}
