package com.examen.c.Models;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="vehiculo", schema="public")
public class Vehiculo {
	@Id
	private String placa;
	@Column(name="odometro", nullable= false,precision=5,scale=2)
	private BigDecimal odometro;
	@Column(name="modelo", nullable= false,length=15)
	private String modelo;
	@Column(name="tipo", nullable= false,length=25)
	private String tipo;
	@OneToMany(fetch=FetchType.LAZY, mappedBy="vehic", targetEntity=Revision.class)
	private List<Revision> revisiones;
	public String getPlaca() {
		return placa;
	}
	public void setPlaca(String placa) {
		this.placa = placa;
	}
	public BigDecimal getOdometro() {
		return odometro;
	}
	public void setOdometro(BigDecimal odometro) {
		this.odometro = odometro;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public List<Revision> getRevisiones() {
		return revisiones;
	}
	public void setRevisiones(List<Revision> revisiones) {
		this.revisiones = revisiones;
	}
	
	
	
}
