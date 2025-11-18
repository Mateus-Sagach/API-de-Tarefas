package com.example.demorest.model;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tarefa {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private LocalDate dataEntrega;
	private String responsavel;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String name) {
		this.nome = name;
	}
	public String getResponsavel() {
		return responsavel;
	}
	public void setResponsavel(String email) {
		this.responsavel = email;
	}
	public LocalDate getdataEntrega() {
		return dataEntrega;
	}
	public void setdataEntrega(LocalDate dataEntrega) {
		this.dataEntrega = dataEntrega;
	}
	@Override
	public String toString() {
		return "Tarefa [id=" + id + ", nome=" + nome + ", responsavel=" + responsavel + ", data entrega=" + dataEntrega + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(responsavel, dataEntrega, id, nome);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Tarefa other = (Tarefa) obj;
		return Objects.equals(responsavel, other.responsavel) && Objects.equals(dataEntrega, other.dataEntrega) && Objects.equals(id, other.id)
				&& Objects.equals(nome, other.nome);
	}
}
