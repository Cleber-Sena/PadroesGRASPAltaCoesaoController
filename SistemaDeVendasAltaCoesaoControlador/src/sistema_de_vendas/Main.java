package sistema_de_vendas;

//Main.java (Simulando uma Interface/API)
public class Main {
	public static void main(String[] args) {
		// Dados e Controller
		Produto cafe = new Produto("Café Expresso", 5.00);
		Produto bolo = new Produto("Fatia de Bolo", 12.50);
		ControladorVendas controlador = new ControladorVendas();

		// Venda 1
		Venda vendaAtual = controlador.iniciarVenda();
		controlador.adicionarItem(vendaAtual, cafe, 3);
		controlador.adicionarItem(vendaAtual, bolo, 1);
		double total = controlador.finalizarVenda(vendaAtual);
		System.out.println("\n*** Resultado da Transação ***");
		System.out.println("O total da venda é: R$ " + total);

		// ... CÓDIGO DO DESAFIO AQUI ...
		// Venda 2
		System.out.println("\nVenda 2");
		Venda venda2 = controlador.iniciarVenda();

		controlador.adicionarItem(venda2, bolo, 2); // 2 x 12.50 = 25.00
		controlador.adicionarItem(venda2, cafe, 1); // 1 x 5.00 = 5.00

		double total2 = controlador.finalizarVenda(venda2);
		System.out.println("*** Resultado da Venda 2 ***");
		System.out.println("Total da venda 2: R$ " + total2);
		System.out.println();
		
		//Cenário de Erro
		System.out.println("\nCenário de Erro");
        Venda vendaNula = null;

        // Tentando adicionar item a uma venda não iniciada
        controlador.adicionarItem(vendaNula, cafe, 5);
	}
}