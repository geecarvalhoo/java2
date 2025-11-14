import java.util.Scanner;

public class For {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		//Mostrando os números até 10
				for(int cont = 0; cont <= 10; cont++) {
				System.out.println(cont);

				}

				//Mostrando uma mensagem
				for(int texto = 1;texto <= 3; texto++) {
				System.out.println("Hoje é quinta");
				}
				
				System.out.println("-------------");
				//Mostrando uma mensagem
				System.out.println("Quantas vezes quer ver a mensagem?");
				int escolha = sc.nextInt();

				for(int texto = 1; texto <= escolha; texto++) {
				System.out.println("Hoje é quinta");
				}
				System.out.println("----------");
				

	}

}
