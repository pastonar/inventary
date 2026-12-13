package com.warehouse.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.warehouse.repository.ReportePlanillasAsistenciaRepository;
import com.warehouse.repository.ReportePlanillasAsistenciaRepositoryDTO;
import com.warehouse.domain.planillasAsistencia.ReportePlanillasAsistencia;
import com.warehouse.dto.ReportePlanillasAsistenciaDTO;

@Controller
@CrossOrigin(origins = "*")
public class ReportePlanillasAsistenciaController {


	@Autowired
	private ReportePlanillasAsistenciaRepository reportePlanillasAsistenciaRepository;
	
	@Autowired
	private ReportePlanillasAsistenciaRepositoryDTO reportePlanillasAsistenciaRepositoryDTO;
	
	
	
	@GetMapping("/reporteAsistencias/reportByWorkingHoursByDate") 
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	
	public ResponseEntity<List<ReportePlanillasAsistenciaDTO>> 
	reportByDate(@RequestParam LocalDateTime fecha1,@RequestParam LocalDateTime fecha2) {
		List<ReportePlanillasAsistenciaDTO> allRegister = reportePlanillasAsistenciaRepository.reportByWorkingHoursByDate(fecha1.toLocalDate(), fecha2.toLocalDate());
		return new ResponseEntity<>(allRegister, HttpStatus.OK);
	}
	
	
	@GetMapping("/reporteAsistencias/reportByHoursAndDate") 
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	
	
	public ResponseEntity<List<ReportePlanillasAsistencia>> 
	findAllByDate(@RequestParam LocalDateTime fecha1,@RequestParam LocalDateTime fecha2) {
		List<ReportePlanillasAsistencia> allRegister = reportePlanillasAsistenciaRepository.reportByHoursAndDate(fecha1, fecha2);
		return new ResponseEntity<>(allRegister, HttpStatus.OK);
	}

	@GetMapping("/reporteAsistencias/reportByWorkingDaysByDate") 
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	
	
	public ResponseEntity<List<ReportePlanillasAsistenciaDTO>> 
	findAllByDate1(@RequestParam LocalDateTime fecha1,@RequestParam LocalDateTime fecha2) {
		List<ReportePlanillasAsistenciaDTO> allRegister = reportePlanillasAsistenciaRepositoryDTO.reportByWorkingDaysByDate(fecha1.toLocalDate(), fecha2.toLocalDate());
		return new ResponseEntity<>(allRegister, HttpStatus.OK);
	}
	
	
}
