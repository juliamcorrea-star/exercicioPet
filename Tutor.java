package com.atividadePet.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Tutor {

	@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;

@Column(name = "nome")
private String nome; //(nome, data nascimento)

@Column(name = "dataNascimento")
private String dataNascimento;

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getNome() {
	return nome;
}

public void setNome(String nome) {
	this.nome = nome;
}

public String getDataNascimento() {
	return dataNascimento;
}

public void setDataNascimento(String dataNascimento) {
	this.dataNascimento = dataNascimento;
}
public Tutor() {
	
}
}
