package com.examen.c.Models;

import java.time.LocalDate;

import com.examen.c.Models.Operador;

import jakarta.persistence.*;

@Entity
@Table(name="operador_detalle", schema="public")
public class OperadorDetalle {
	@Id
	private int id;
	@Column(name="telefono", nullable= false)
	private int telefono;
	@Column(name="direccion", nullable= false,length=40)
	private String direccion;
	@Column(name="email", nullable= false,length=40)
	private String email;
	@OneToOne(fetch=FetchType.LAZY ) // , mappedBy="operador", targetEntity=Operador.class)
	@MapsId
	@JoinColumn(name="id")
	private Operador operador;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getTelefono() {
		return telefono;
	}
	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Operador getOperador() {
		return operador;
	}
	public void setOperador(Operador operador) {
		this.operador = operador;
	}
	
	
	
}
