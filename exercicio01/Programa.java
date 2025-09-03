package exercicio01;

public class Programa {

	public static void main(String[] args) {
		
		PilhaArray pilha = new PilhaArray(3);
		if(pilha.pilhaVazia())
			System.out.println("A pilha está vazia!");
		if(pilha.pilhaCheia())
			System.out.println("A pilha está cheia!");
		
		System.out.println("Pilha vazia? " + pilha.pilhaVazia());
		   pilha.empilhar("Java");
		   pilha.empilhar("Js");
		   pilha.empilhar("Css");
		   pilha.empilhar("Python");
		// pilha.empilhar("");
		   System.out.println("Pilha cheia? " + pilha.pilhaCheia());
		
		   
		   
		   System.out.println("Desempilhado: " + pilha.desempilhar());
		   System.out.println("Desempilhado: " + pilha.desempilhar());

		   System.out.println("Pilha vazia? " + pilha.pilhaVazia());
		   
		   System.out.println("Desempilhado: " + pilha.desempilhar());
		   
		   System.out.println("Desempilhado: " + pilha.desempilhar());
		   

	}
}
