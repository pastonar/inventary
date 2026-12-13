package com.warehouse.domain.planillasAsistencia;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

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

@Entity
@Table(name = "planilla_asistencia")
public class PlanillasAsistencia {

    @Id
    @Column(name = "id_planilla")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPlanilla;

    @Column(name = "entrada", unique = true)
    private LocalDateTime entrada ;
    
    @Column(name = "salida")
    private LocalDateTime salida;

    @Column(name = "observaciones", length = 45)
    private String observaciones = "ninguna";

    @Column(name = "horas_trabajadas")
    private long horasTrabajadas = 0;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_empleado")
	private Empleado empleado;

    // Constructor vacío requerido por JPA
    

    // Getters y Setters
    public Integer getIdPlanilla() {
        return idPlanilla;
    }

    public void setIdPlanilla(Integer idDetallePlanilla) {
        this.idPlanilla = idDetallePlanilla;
    }

	public LocalDateTime getEntrada() {
		return entrada;
	}

	public void setEntrada(LocalDateTime entrada) {
		this.entrada = entrada;
	}

	public void setSalida(LocalDateTime salida) {
		this.salida = salida;
		calcWorkHours();
	}

	

	public LocalDateTime getSalida() {
		return salida;
		
	}

	public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public  Long getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(Long horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

	public Empleado getEmpleado() {
		return empleado;
	}

	public void setEmpleado(Empleado empleado) {
		this.empleado = empleado;
	}

	public PlanillasAsistencia() {
		super();
		this.idPlanilla = 0;
		this.entrada = null;//LocalDateTime.now(null);
		this.salida = null;//7LocalDateTime.now();
		this.observaciones = "";
		this.horasTrabajadas = 0;
		//this.empleado = new Empleado();
	}

	@Override
	public String toString() {
		return "PlanillasAsistencia [idPlanilla=" + idPlanilla + ", entrada=" + entrada + ", salida=" + salida + "]";
	}

	public void calcWorkHours()
	{
		if (entrada == null)
			this.horasTrabajadas = 	0;
		else if (salida == null)
			this.horasTrabajadas = 	0;
		else
		if (this.salida.isAfter(this.entrada))
		{
			this.horasTrabajadas = 	ChronoUnit.MINUTES.between(entrada, salida);
		    
		}
	}
	
	/*
	 * java.util.Date dt = new java.util.Date();
	 * 
	 * java.text.SimpleDateFormat sdf = new
	 * java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	 * 
	 * String currentTime = sdf.format(dt);
	 */
    
}
