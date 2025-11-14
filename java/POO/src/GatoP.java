import java.util.Scanner;

public class GatoP {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Gato gato = new Gato ();
		
		gato.miar();

		gato.nome = "Amora";
		gato.raca = "Siamês";
		gato.idade = 10;
		gato.mostrarInformacoes();
		gato.comer();
				

	}



	}


