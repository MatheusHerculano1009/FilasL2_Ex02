package model;

public class Cliente {
	
	private String nome;
	private int qtePecas;
	private float valorPecas;
	
	public Cliente(String nome, int qtePecas, float valorPecas) {
		this.nome = nome;
		this.qtePecas = qtePecas;
		this.valorPecas = valorPecas;
	}
	
	public String getNome() {
		return nome;
	}
	
	public int getQtePecas() {
		return qtePecas;
	}
	
	public float getValorPecas() {
		return valorPecas;
	}

}
