package main;

import java.util.Scanner;

public class main5 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Escreva um número e descubra se é primo ou não");
		
		int numero = sc.nextInt();
		
		boolean primo = true;
		
		if(numero <=1) {
			primo = false;
		} else {
		for(int i = 2; i < numero; i ++) {
			if(numero % i == 0) {
				primo = false;
				break;
			  }
			
		   }
		}
		
		if(primo) {
			System.out.println(numero + " é um número primo.");
		} else {
			System.out.println(numero + " não é um número primo.");
			
		}
		
	}
	
}
		
				

	


