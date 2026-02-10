package com.petshop.entities;

	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;

	@Entity
	public class Vacinacao {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    
	    private String codigo;
	    private int validade;
	    private int periodo;

	    public Vacinacao() {
	    }

	    public Vacinacao(String codigo, int validade, int periodo) {
	        this.codigo = codigo;
	        this.validade = validade;
	        this.periodo = periodo;
	    }

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getCodigo() {
	        return codigo;
	    }

	    public void setCodigo(String codigo) {
	        this.codigo = codigo;
	    }

	    public int getValidade() {
	        return validade;
	    }

	    public void setValidade(int validade) {
	        this.validade = validade;
	    }

	    public int getPeriodo() {
	        return periodo;
	    }

	    public void setPeriodo(int periodo) {
	        this.periodo = periodo;
	    }
	}