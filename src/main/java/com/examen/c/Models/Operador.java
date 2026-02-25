package com.examen.c.Models;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import com.examen.c.Models.OperadorDetalle;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.*;

@Entity
@Table(name="operador", schema="public")
public class Operador implements Serializable{

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="nombre", nullable= false,length=20)
	private String nombre;
	@Column(name="apellido", nullable= false,length=20)
	private String apellido;
	@Column(name="categoria_licencia", nullable= false,length=1)
	private String categoria_licencia;
	@Column(name="fecha_vencimiento", nullable= false,length=1)
	private LocalDate fecha_vencimiento;
	
	@OneToOne(fetch=FetchType.LAZY, mappedBy="operador", targetEntity=OperadorDetalle.class, cascade=CascadeType.ALL)
	private OperadorDetalle operador_detalle;
	
	@OneToMany(fetch=FetchType.LAZY, mappedBy="oper", targetEntity=Revision.class)
	private List<Revision> revisiones;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public String getCategoria_licencia() {
		return categoria_licencia;
	}
	public void setCategoria_licencia(String categoria_licencia) {
		this.categoria_licencia = categoria_licencia;
	}
	public LocalDate getFecha_vencimiento() {
		return fecha_vencimiento;
	}
	public void setFecha_vencimiento(LocalDate fecha_vencimiento) {
		this.fecha_vencimiento = fecha_vencimiento;
	}
	public OperadorDetalle getOperador_detalle() {
		return operador_detalle;
	}
	public void setOperador_detalle(OperadorDetalle operador_detalle) {
		this.operador_detalle = operador_detalle;
	}
	
}
