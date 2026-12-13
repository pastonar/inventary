package com.warehouse.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.warehouse.repository.ReportePlanillaAsistenciaRepository;
import com.warehouse.repository.ReportePlanillaAsistenciaRepositoryDTO;
import com.warehouse.domain.planillaAsistencia.ReportePlanillaAsistencia;
import com.warehouse.dto.ReportePlanillaAsistenciaDTO;

@Controller
@CrossOrigin(origins = "*")
public class ReportePlanillaAsistenciaController {


	@Autowired
	private ReportePlanillaAsistenciaRepository reportePlanillaAsistenciaRepository;
	
	@Autowired
	private ReportePlanillaAsistenciaRepositoryDTO reportePlanillaAsistenciaRepositoryDTO;
	
	
	
	@GetMapping("/reporteAsistencia/reportByWorkingHoursByDate") 
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	
	
	public ResponseEntity<Iterable<ReportePlanillaAsistenciaDTO>> 
	reportByDate(@RequestParam LocalDate fecha1,@RequestParam LocalDate fecha2) {
		Iterable<ReportePlanillaAsistenciaDTO> allRegister = reportePlanillaAsistenciaRepositoryDTO.reportByWorkingHoursByDate(fecha1, fecha2);
		return new ResponseEntity<>(allRegister, HttpStatus.OK);
	}
	
	
	@GetMapping("/reporteAsistencia/reportByHoursAndDate") 
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	
	
	public ResponseEntity<Iterable<ReportePlanillaAsistencia>> 
	findAllByDate(@RequestParam LocalDate fecha1,@RequestParam LocalDate fecha2) {
		Iterable<ReportePlanillaAsistencia> allRegister = reportePlanillaAsistenciaRepository.reportByHoursAndDate(fecha1, fecha2);
		return new ResponseEntity<>(allRegister, HttpStatus.OK);
	}

	@GetMapping("/reporteAsistencia/reportByWorkingDaysByDate") 
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	
	
	public ResponseEntity<Iterable<ReportePlanillaAsistenciaDTO>> 
	findAllByDate1(@RequestParam LocalDate fecha1,@RequestParam LocalDate fecha2) {
		Iterable<ReportePlanillaAsistenciaDTO> allRegister = reportePlanillaAsistenciaRepositoryDTO.reportByWorkingDaysByDate(fecha1, fecha2);
		return new ResponseEntity<>(allRegister, HttpStatus.OK);
	}
	
	
}
