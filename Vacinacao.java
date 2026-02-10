package com.atividadePet.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vacinacao")
public class Vacinacao {

	@Column(name = "codigo")
	private int codigo;
	@Column(name = "validade")
	private String validade;
	@Column(name = "periodo")
	private String periodo;// (código, validade, período)

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getValidade() {
		return validade;
	}

	public void setValidade(String validade) {
		this.validade = validade;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Vacinacao() {

	}
}
