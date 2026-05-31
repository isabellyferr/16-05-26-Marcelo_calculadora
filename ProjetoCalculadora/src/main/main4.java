package main;

import java.util.Scanner;

public class main4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite o primeiro número da operação, podendo ser 2 ou 3.");
		
		double  número = sc.nextInt();
		
		System.out.println("Escolha o operador básico(+, -, :, x).");
		
		char operador = sc.next().charAt(0); //
		
		System.out.println("Digite o segundo algarismo da operação, podendo ser 2 ou 3 e obtenha seu resultado.");
		
		double algarismo = sc.nextInt();
		
		switch (operador) {
		case '+':
			System.out.println("Seu resultado é: " + (número + algarismo) + ".");
			break;
		case '-':
			System.out.println("Seu resultado é" + (número - algarismo) + ".");
			break;
		case ':':
			System.out.println("Seu resultado é: " + (número / algarismo) + ".");
			break;
		case 'x':
			System.out.println("Seu resultado é: " + (número * algarismo) + ".");
			break;
			
		default:
			System.out.println("Resultado indisponível.");
			break;
		}
		
		
				
		
		}

	}


