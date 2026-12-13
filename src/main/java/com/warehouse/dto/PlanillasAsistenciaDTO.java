package com.warehouse.dto; 

import jakarta.persistence.Column;
import jakarta.persistence.Transient;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

import com.warehouse.domain.clientes.Cliente;
import com.warehouse.domain.planillas.DetallePlanilla;

@Entity
@Table(name = "detalle_planillas")

public class PlanillasAsistenciaDTO implements Cloneable
{
	

	@Id
	@Column(name = "id_planilla")
	private int		idPlanilla 	= 0;
	
	@Column(name = "horas_trabajadas")
	private double horasTrabajadas;
	
	@Column(name = "id_empleado")
	private int idEmpleado;
	
	@Column(name = "hora_entrada")
	private LocalDateTime		horaEntrada;
	
	@Column(name = "hora_salida")
	private LocalDateTime		horaSalida;
	
	@Column(name = "observaciones")
	private String		observaciones;
	
	
	
	@Transient
	private boolean selected;
	
	
	public PlanillasAsistenciaDTO()
	  {
		this.idPlanilla	= 0;
		this.horaEntrada = LocalDateTime.now();
		this.horaSalida  = LocalDateTime.now();
		this.observaciones = "Por el grupo";
	  }

	

	



	public int getIdEmpleado() {
		return idEmpleado;
	}


	public void setIdEmpleado(int idEmpleado) {
		this.idEmpleado = idEmpleado;
	}


	public LocalDateTime getHoraEntrada() {
		return horaEntrada;
	}


	public void setHoraEntrada(LocalDateTime horaEntrada) {
		this.horaEntrada = horaEntrada;
	}

	public double calculateHour()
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
			 
			//this.horasTrabajadas =   LocalDate.ofSecondOfDay(t3);
		}
		//totalTime =   this.horaEntrada.until(this.horaSalida, ChronoUnit.HOURS);
		return ht;
	}

	public LocalDateTime getHoraSalida() {
	return this.horaSalida;
	}


	public void setHoraSalida(LocalDateTime horaSalida) {
		this.horaSalida = horaSalida;
		
		//tiempoTotal(this);
	}

	public boolean isSelected() {
		return selected;
	}


	public void setSelected(boolean selected) {
		this.selected = selected;
	}
	

	public String horaEntradaFormateada()
	{
	return this.horaEntrada.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
	}
	
	
	public LocalDateTime horaSalidaFormateada()
	{
	return this.horaSalida;
	//.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
	}
	
	
	public String getObservaciones() {
		return observaciones;
	}


	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}


	public int getIdPlanilla() {
		return idPlanilla;
	}


	public void setIdPlanilla(int idPlanilla) {
		this.idPlanilla = idPlanilla;
	}

	
	
	
	
	/*
	 * public static void tiempoTotal(DetallePlanillaDTO detalleplanilla){ LocalTime
	 * timeIn = detalleplanilla.horaEntrada; LocalTime timeOut =
	 * detalleplanilla.horaSalida; Duration duracion; duracion=
	 * Duration.between(timeIn, timeOut); detalleplanilla.horasTrabajadas =
	 * LocalTime.of(duracion.toHoursPart(), duracion.toMinutesPart(),
	 * duracion.toSecondsPart()); }
	 */

	
	
	public static String format1(Duration duration) {
	    return String.format("%02d:%02d:%02d", duration.toHoursPart(), duration.toMinutesPart(), duration.toSecondsPart());
	}



	public void setHorasTrabajadas(double horasTrabajadas) {
		this.horasTrabajadas = horasTrabajadas;
		//tiempoTotal(this);
	}

	
	
	public double getHorasTrabajadas() {
		return horasTrabajadas;
	}



	public  void  tiempoTotal(PlanillasAsistenciaDTO detalleplanilla){
		LocalDateTime timeIn  = detalleplanilla.horaEntrada;
		LocalDateTime timeOut = detalleplanilla.horaSalida;
		Duration duracion;
		if (timeOut.isAfter(timeIn))
		{
		duracion= Duration.between(timeIn, timeOut);
		System.out.println("duracion "+duracion);
		//detalleplanilla.horasTrabajadas =  LocalTime.of(duracion.toHoursPart(), duracion.toMinutesPart(), duracion.toSecondsPart());
		}
		}
	
	
}