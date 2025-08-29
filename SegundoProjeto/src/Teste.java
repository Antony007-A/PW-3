import java.util.Scanner;

public class Teste {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int idade =17;
		Scanner receber = new Scanner(System.in);
		String nome;
		nome = receber.nextLine();
		System.out.println(nome);
		System.out.println("teste");
		System.out.println(idade);
		if(idade >= 18) {
			System.out.println("voce e maior de idade");
		}
		else {
			System.out.println("voce e menor de idade");
		}
	}

}
