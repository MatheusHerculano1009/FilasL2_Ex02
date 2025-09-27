package controller;

import br.edu.fateczl.fila.Fila;
import java.text.DecimalFormat;
import model.Cliente;

public class OperacaoController {
	
	public OperacaoController() {
		super();
	}
	
	public void Caixa(Fila<Cliente> fila) throws Exception {
		DecimalFormat f = new DecimalFormat("0.00");
		while (!fila.isEmpty()) {
			Cliente cliente = fila.remove();
			float total = cliente.getQtePecas() * cliente.getValorPecas();
			System.out.println(cliente.getNome()+ " | Total: R$ " + (f.format(total)));
		}
	}

}
