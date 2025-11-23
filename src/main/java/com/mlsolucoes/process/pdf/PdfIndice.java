package com.mlsolucoes.process.pdf;

public class PdfIndice {
	private String nome;
	private Integer inicio;
	private Integer fim;
	private String senha;

	public PdfIndice(String nome, Integer inicio, Integer fim, String senha) {
		this.nome = nome;
		this.inicio = inicio;
		this.fim = fim;
		this.senha = senha;
	}

	public String getNome() {
		return nome;
	}

	public Integer getInicio() {
		return inicio;
	}

	public Integer getFim() {
		return fim;
	}

	public String getSenha() {
		return senha;
	}

}
