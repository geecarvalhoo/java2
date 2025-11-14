import java.util.Scanner;

public class SwitchCase {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Escolha um numero e veja uma cor: ");
		int numero = scanner.nextInt();
		
		switch (numero) {
		case 1: 
			System.out.println("vermelho");
			break;
			default:
				System.out.println("valor incorreto");
				
				System.out.println("Qual categoria você pertence?");
				String categoria = scanner.next();
				switch (categoria.toUpperCase()) {
				case "A":
					System.out.println("Infantil");
					break;
				case"B":
					System.out.println("juvenil");
					break;
					System.out.println("Categoria incorreta");
					
					System.out.println("escolha a operação matematica de dois números");
					string operacao = scanner.next();
					
					
					switch (operacao) {
					case "+":
						int adicao = 5 + 5;
						break;
					case "-":
						int subtracao = 5 - 5;
						break;
					case "*":
						int multi = 5 * 5;
						break;
					case "/":
						int divisao = 5 / 5;
						break;
						default:
							System.out.println("Operação incorreta");
		
	}

}
