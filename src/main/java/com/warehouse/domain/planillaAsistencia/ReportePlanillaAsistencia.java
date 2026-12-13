/**
 * @(#)cliente.java
 *
 *
 * @juan carlos pazos 
 * @version 1.00 2012/8/16
 */

package com.warehouse.domain.planillaAsistencia; 



/*import java.util.Date;
import java.util.List;*/
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.format.annotation.DateTimeFormat;

import com.warehouse.domain.empleados.Empleado;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
   
@Entity
@Table(name = "reporte_asistencia")

public class ReportePlanillaAsistencia implements Cloneable
	{
  
	@Column(name="fecha_planilla")
	@DateTimeFormat(pattern="YYYY-MM-dd")
	@Temporal(TemporalType.DATE) 
	private LocalDate fecPlanilla;
	
	@Column(name = "id_empleado")
	@Id	
	private int idEmpleado;
	
	@Column(name = "abreviatura")
	private String		abreviatura; 
	
	@Column(name = "num_identificacion")
	private String		numIdentificacion;
	
	@Column(name = "nombre_completo")
	private double nomCompleto;
	
	@Column(name = "horas_totales")
	private double horasTotales;

	public LocalDate getFecPlanilla() {
		return fecPlanilla;
	}

	public void setFecPlanilla(LocalDate fecPlanilla) {
		this.fecPlanilla = fecPlanilla;
	}

	public int getIdEmpleado() {
		return idEmpleado;
	}

	public void setIdEmpleado(int idEmpleado) {
		this.idEmpleado = idEmpleado;
	}

	public String getAbreviatura() {
		return abreviatura;
	}

	public void setAbreviatura(String abreviatura) {
		this.abreviatura = abreviatura;
	}

	public String getNumIdentificacion() {
		return numIdentificacion;
	}

	public void setNumIdentificacion(String numIdentificacion) {
		this.numIdentificacion = numIdentificacion;
	}

	public double getNomCompleto() {
		return nomCompleto;
	}

	public void setNomCompleto(double nomCompleto) {
		this.nomCompleto = nomCompleto;
	}

	public double getHorasTotales() {
		return horasTotales;
	}

	public void setHorasTotales(double horasTotales) {
		this.horasTotales = horasTotales;
	}
	
	
	
	
	
    }
