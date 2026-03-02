/*
 * Criar uma aplicação em Java que tenha uma função recursiva que, recebendo um número
inteiro, converta para binário. Entrada limitada a 2000.
• O Código deve apresentar, em formato de comentário, como foi definida a condição de
parada;
• O Código deve apresentar, em formato de comentário, como foi definida a relação de
chamada dos passos;
 */

package Controller;

public class BinarioController 
{
	public BinarioController() 
	{
		super();
	}
	public String converterBinario(int numero) 
	{
		// Condição de parada:
		// Quando o número for 0 ou 1, ele já está em binário,
		// então retornamos ele convertido para String.
		if (numero == 0 || numero == 1) 
		{
			return String.valueOf(numero);
		}
		else 
		{
			// Relação da chamada recursiva:
			// Dividimos o número por 2 e chamamos a função novamente.
			// Depois concatenamos com o resto da divisão (numero % 2),
			// que representa o bit atual.
			return converterBinario(numero / 2) + String.valueOf(numero % 2);
		}
	}
}