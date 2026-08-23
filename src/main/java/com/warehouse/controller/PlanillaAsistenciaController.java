package com.warehouse.controller;

import java.net.URI;
import java.time.LocalDate;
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
import com.warehouse.repository.PlanillaAsistenciaRepository;

import com.warehouse.domain.empleados.Empleado;
import com.warehouse.repository.EmpleadoRepository;
import com.warehouse.dto.RangoFechas;
import jakarta.validation.Valid;

@RestController
public class PlanillaAsistenciaController {

	@Autowired
	private PlanillaAsistenciaRepository planillaAsistenciaRepository;
	
	@Autowired
	private EmpleadoRepository empleadoRepository;
	
	@PreAuthorize("hasRole('ROLE_ADMIN')") 
	@GetMapping("/planillaAsistenciaXNit")
	public ResponseEntity<?> getAsistenciaBynumId(@PathVariable int numId) {
		Optional<PlanillaAsistencia> e = planillaAsistenciaRepository.findBynumId(numId);
		return new ResponseEntity<> (e, HttpStatus.OK);  
	}
	
	 
	
	  @PreAuthorize("hasRole('ROLE_ADMIN')")
	  @GetMapping("/planillaAsistenciaXFecha") 
	  ResponseEntity<List<PlanillaAsistencia>> 
	  getAllPlanillasByDate(@RequestParam LocalDate fecha1,@RequestParam LocalDate fecha2) { 
		  List<PlanillaAsistencia> allPlanillas =
		 planillaAsistenciaRepository.findAllByDate(fecha1, fecha2); 
		  return new ResponseEntity<>(allPlanillas, HttpStatus.OK); }
	  
	  @PreAuthorize("hasRole('ROLE_ADMIN')")
	  @GetMapping("/asistenciaXFecha") 
	  public ResponseEntity<?>
	  getAsistenciaByDate(@RequestParam String numId,@RequestParam LocalDate fecha) { 
		  // recuperar empleado
		  Optional<Empleado> empleado = Optional.empty();
		  Optional<PlanillaAsistencia> asistente = Optional.empty();
		  // verificar que exista como empleado
		  empleado = empleadoRepository.findByNumId(numId);
		  //Optional<PlanillaAsistencia> asistente;
		  PlanillaAsistencia asistencia; 
		  //asistente = planillaAsistenciaRepository.findBynumIdAndDate3(fecha);  
		  //System.out.println(asistente.isEmpty());
		  if (empleado.isEmpty()) // no existe
			  asistencia = new PlanillaAsistencia();   
		  else // si existe el empleado
		  {
			  asistente = planillaAsistenciaRepository.findBynumIdAndDate(numId,fecha);  
			  System.out.println(numId);
			  System.out.println(empleado.get().getIdEmpleado());
			  System.out.println(fecha);
			  System.out.println(asistente.isEmpty());
			  if (asistente.isEmpty()) // no existe el asistente
			  {
				  asistencia = new PlanillaAsistencia();  
				  asistencia.setEmpleado(empleado.get());
			  }

			  else //si existe el asistente
			  {

				  asistencia = asistente.get(); 
				  System.out.println(asistencia.getIdPlanillaAsistencia());
			  }


	  	  }
		  return new ResponseEntity<> (asistencia, HttpStatus.OK); 
	  }
	  
	  
	
	@GetMapping("/PlanillaAsistencia/{IdPlanillaAsistencia}")
	public List<PlanillaAsistencia> getAllplanillaAsistencia(@PathVariable int IdPlanilla) {
	
		return planillaAsistenciaRepository.findByIdPlanilla(IdPlanilla);
	}
	
	
	
	
	
	
	
	//Crear un nuevo equipo
	@CrossOrigin(origins = "*") 
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	@PostMapping("/nuevaPlanillaAsistencia")
	//@RequestMapping(value="/equipos", method=RequestMethod.POST)
	public ResponseEntity<?> createplanillaAsistencia(@Valid @RequestBody PlanillaAsistencia detalleplanilla) {
		
		HttpHeaders responseHeaders = new HttpHeaders();
			detalleplanilla = planillaAsistenciaRepository.save(detalleplanilla);
		URI newProductoUri = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(detalleplanilla.getIdPlanillaAsistencia())
				.toUri();
		responseHeaders.setLocation(newProductoUri);
		return new ResponseEntity<>(null,responseHeaders, HttpStatus.CREATED);
	}
	
	//Borrar un equipo OK
	@DeleteMapping("/PlanillaAsistencia/{idPlanillaAsistencia}")
	public ResponseEntity<?> deleteplanillaAsistencia(@PathVariable int idPlanillaAsistencia) {
	
		planillaAsistenciaRepository.deleteById(idPlanillaAsistencia);
	return new ResponseEntity<>(HttpStatus.OK);
	}
	 
	
	//Actualizar un empleado OK
	
	@PatchMapping("/planillaAsistencia/{idPlanillaAsistencia}")
		@CrossOrigin(origins = "*") 
		public ResponseEntity<?> updateplanillaAsistencia(@PathVariable int idPlanillaAsistencia,
														  @RequestBody RangoFechas rangoFechas) 
		{
		Optional<PlanillaAsistencia> planillaAsistencia = planillaAsistenciaRepository.findById(idPlanillaAsistencia);
		planillaAsistencia.get().setHoraEntrada(rangoFechas.getHoraEntrada());
		planillaAsistencia.get().setHoraSalida(rangoFechas.getHoraSalida());
		planillaAsistenciaRepository.save(planillaAsistencia.get());
		return new ResponseEntity<>(HttpStatus.OK);  
		}
		
	
	@PostMapping(value="/planillaAsistencia/saveGroup")
	public ResponseEntity<?> saveGroupClient(@RequestBody List<PlanillaAsistencia> detallesPlanilla) {
		//HttpHeaders responseHeaders = new HttpHeaders();
		List<PlanillaAsistencia> allAsistentes = new ArrayList<PlanillaAsistencia>();
		for (PlanillaAsistencia detallePlanilla : detallesPlanilla) {
			planillaAsistenciaRepository.save(detallePlanilla);
			  allAsistentes.add(detallePlanilla);
	        }
		 return ResponseEntity.ok(allAsistentes);
		 //return new ResponseEntity<>(null, responseHeaders,HttpStatus.CREATED);
	}
	
}
