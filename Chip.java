package com.atividadePet.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "chip")
public class Chip {
	
	@Column(name = "codigo")
	private int codigo;
	@Column(name = "localDeColocacao")
	private String localDeColocacao;
	@Column(name = "status")
	private String status;//(Código, local de colocação, status)
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getLocalDeColocacao() {
		return localDeColocacao;
	}

	public void setLocalDeColocacao(String localDeColocacao) {
		this.localDeColocacao = localDeColocacao;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	public Chip() {
		
	}

}
