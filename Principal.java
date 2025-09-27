package view;

import controller.OperacaoController;
import model.Cliente;
import javax.swing.JOptionPane;
import br.edu.fateczl.fila.Fila;

public class Principal {

	public static void main(String[] args) {
		OperacaoController c = new OperacaoController();
		Fila <Cliente> fila = new Fila<>();
		for (int i = 1; i <= 20; i++) {
			String nome = "Cliente" +i;
			int qtePecas = (int) (Math.random() * (50 - 20 + 1)) + 20;
			float valorPecas = (float) ((Math.random() * (100.00 - 5.00 + 1)) + 5.00);
			Cliente m = new Cliente(nome, qtePecas, valorPecas);
			fila.insert(m);
		}
		try {
			c.Caixa(fila);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
