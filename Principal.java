package View;

import Controller.BinarioController;

public class Principal 
{
	public static void main(String[] args) 
	{
		BinarioController binarioController = new BinarioController();
		int numero = 10; // número inteiro até 2000
		if (numero >= 0 && numero <= 2000) 
		{
			String resultado = binarioController.converterBinario(numero);
			System.out.println("Número em binário: " + resultado);
		}
		else 
		{
			System.out.println("Número inválido. Digite um valor entre 0 e 2000.");
		}
	}
}