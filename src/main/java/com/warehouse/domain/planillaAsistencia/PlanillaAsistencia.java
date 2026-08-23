/**
 * @(#)cliente.java
 *
 *
 * @juan carlos pazos 
 * @version 1.00 2012/8/16
 */

package com.warehouse.domain.planillaAsistencia; 



import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.NamedEntityGraph;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;
import org.springframework.format.annotation.DateTimeFormat;

import com.warehouse.domain.empleados.Empleado;
import com.warehouse.domain.planillas.DetallePlanilla;
import com.warehouse.domain.ventas.DetalleVentas;

/*import java.util.Date;
import java.util.List;*/
import java.time.LocalDate;
import java.time.LocalTime;
   
@Entity
@Table(name = "planillas_asistencia")



	public class PlanillaAsistencia implements Cloneable
	{
  
	@Id
	@Column(name = "id_planilla_asistencia")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idPlanillaAsistencia;
	
	//@DateTimeFormat(pattern="dd/MM/yyyy")
	@Column(name="fecha_planilla")
	@DateTimeFormat(pattern="YYYY-MM-dd")
	@Temporal(TemporalType.DATE) 
	private LocalDate fecPlanilla;
	
	
	@Column(name = "hora_entrada")
	private LocalTime		horaEntrada;
	
	@Column(name = "hora_salida")
	private LocalTime		horaSalida; 
	
	@Column(name = "observaciones")
	private String		observaciones;
	
	@Column(name = "horas_trabajadas")
	private double horasTrabajadas;
	
	//@ManyToOne(cascade = CascadeType.ALL) 
		@ManyToOne(fetch = FetchType.EAGER)
	    @JoinColumn(name = "id_empleado")
		private Empleado empleado;
	
	public PlanillaAsistencia()
  	{
	  this.fecPlanilla =LocalDate.now();
	  this.idPlanillaAsistencia = 0;
	}

	
	public int getIdPlanillaAsistencia() {
		return idPlanillaAsistencia;
	}


	public void setIdPlanillaAsistencia(int idPlanillaAsistencia) {
		this.idPlanillaAsistencia = idPlanillaAsistencia;
	}



	public LocalDate getFecPlanilla() {
		return fecPlanilla;
	}

	public void setFecPlanilla(LocalDate fecPlanilla) {
		this.fecPlanilla = fecPlanilla;
	}

	public LocalTime getHoraEntrada() {
		return horaEntrada;
	}

	public void setHoraEntrada(LocalTime horaEntrada) {
		this.horaEntrada = horaEntrada;
	}

	public LocalTime getHoraSalida() {
		return horaSalida;
	}

	public void setHoraSalida(LocalTime horaSalida) {
		this.horaSalida = horaSalida;
		this.horasTrabajadas = calcularHours();
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public double getHorasTrabajadas() {
		return horasTrabajadas;
	}

	public void setHorasTrabajadas(double horasTrabajadas) {
		this.horasTrabajadas = horasTrabajadas;
	}

	public Empleado getEmpleado() {
		return empleado;
	}

	public void setEmpleado(Empleado empleado) {
		this.empleado = empleado;
	}

	public double calcularHours()
	{
		int hi,hf,mt,mi,mf,st,si,sf;
		long totalTime;
		double ht = 0;
		if (this.horaSalida.isAfter(this.horaEntrada))
		{
			hi = this.horaEntrada.getHour();
			mi = this.horaEntrada.getMinute();
			si = this.horaEntrada.getSecond();
			
			hf = this.horaSalida.getHour();
			mf = this.horaSalida.getMinute();
			sf = this.horaSalida.getSecond();
			
			ht = hf - hi;
			mt = Math.abs((mf/60) - (mi/60));
			st = Math.abs((sf /3600)- (si/3600));
			ht = ht + mt + st;
			}
		return ht;
	}
	
    }
