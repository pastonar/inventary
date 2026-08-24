package com.warehouse.dto;

import jakarta.persistence.Column;

public class DatosEmpleadoDTO {

   private String	numId	= "";   
	
   private String 	nomCompleto;
	
   private String 	direccion;
	
   private String 	numCelular;
	
   private String 	codVerificacion;

   public DatosEmpleadoDTO() {
		
		this.numId = "";
		this.nomCompleto = "";
		this.direccion = "";
		this.numCelular = "";
		this.codVerificacion = "";
	}
   
   
   public DatosEmpleadoDTO(String numId, String nomCompleto, String direccion, String numCelular, String codVerificacion) {
	super();
	this.numId = numId;
	this.nomCompleto = nomCompleto;
	this.direccion = direccion;
	this.numCelular = numCelular;
	this.codVerificacion = codVerificacion;
}

public String getNumId() {
	return numId;
}

public void setNumId(String numId) {
	this.numId = numId;
}

public String getNomCompleto() {
	return nomCompleto;
}

public void setNomCompleto(String nomCompleto) {
	this.nomCompleto = nomCompleto;
}

public String getDireccion() {
	return direccion;
}

public void setDireccion(String direccion) {
	this.direccion = direccion;
}

public String getNumCelular() {
	return numCelular;
}

public void setNumCelular(String numCelular) {
	this.numCelular = numCelular;
}

public String getCodVerificacion() {
	return codVerificacion;
}

public void setCodVerificacion(String codVerificacion) {
	this.codVerificacion = codVerificacion;
}

	
	
	
}
