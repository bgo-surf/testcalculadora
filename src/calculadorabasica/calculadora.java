package calculadorabasica;

import java.util.Scanner;



public class calculadora {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		//VARIASVEIS
		int opcao;
		double n1, n2, resultado = 0;
			
		//INICIO DO DO WHILE
		do {
			System.out.println(" ===CALCULADORA SIMPLES=== ");
			System.out.println("1 - SOMA");
			System.out.println("2 - SUBTRAÇÃO");
			System.out.println("3 - MULTIPLICAÇÃO");
			System.out.println("4 - DIVISÂO");
			System.out.println("0 - SAIR");
			System.out.println("ESCOLHA UMA OPÇÃO!");
			
			opcao = scan.nextInt();
			
			if (opcao !=0) {
			
			System.out.println("Digite o primeiro numero: ");
			n1 = scan.nextDouble();
			System.out.println("Digite o segundo numero: ");
			n2 = scan.nextDouble();
			
			//INICIO SWITCH CASE
			switch (opcao) {
			
			case 1: 
				
				resultado = n1 + n2;
				System.out.println("RESULTADO: " + resultado);
				break;
	
			case 2:
				   
				resultado = n1 - n2;
				System.out.println("RESULTADO: " + resultado);
				break;
		
			case 3:
				
				resultado = n1 * n2;
				System.out.println("RESULTADO: " + resultado);
				break;
				 
			case 4:
			    //INICIO DO IF ELSE
				if (n2 !=0) {
				resultado = n1 / n2;
				System.out.println("RESULTADO: " + resultado);
			}else {
				System.out.println("ERRO Divião por ZERO não é Permitida!!! ");
			}// FIM IF ELSE
				break;
			
			default:
			
				System.out.println("OPÇÃO INVALIDA! ");
				
			}//FIM SWITCH CASE
			
			System.out.println();
			}
			
		} while (opcao !=0);
		//FIM DO  WHILE
		System.out.println("ENCERRANDO A CALCULADORA...");
		scan.close();

	}//fim do metodo

}//fim da classe
