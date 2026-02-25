package com.examen.c.Models;

import java.time.LocalDate;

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
@Table(name="revision", schema="public")
public class Revision {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="fecha_revision", nullable= false,length=1)
	private LocalDate fecha_revision;
	/*@Column(name="encargado", nullable= false)
	private int encargado;
	@Column(name="vehiculo", nullable= false,length=8)
	private String vehiculo;
	@Column(name="chofer", nullable= false)
	private int chofer;*/
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="encargado")
	private Tecnico tec;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="chofer")
	private Operador oper;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="vehiculo")
	private Vehiculo vehic;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public LocalDate getFecha_revision() {
		return fecha_revision;
	}

	public void setFecha_revision(LocalDate fecha_revision) {
		this.fecha_revision = fecha_revision;
	}

	public Tecnico getTec() {
		return tec;
	}

	public void setTec(Tecnico tec) {
		this.tec = tec;
	}

	public Operador getOper() {
		return oper;
	}

	public void setOper(Operador oper) {
		this.oper = oper;
	}

	public Vehiculo getVehic() {
		return vehic;
	}

	public void setVehic(Vehiculo vehic) {
		this.vehic = vehic;
	}

	
	
}
