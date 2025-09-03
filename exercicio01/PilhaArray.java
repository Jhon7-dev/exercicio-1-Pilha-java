package exercicio01;

public class PilhaArray {

	Object [] vetor;
	int indice;
	
	public PilhaArray(int tamanho) {
		this.vetor = new Object [tamanho];
		this.indice = 0;
	}
	public void empilhar(Object item) {
		if(indice<vetor.length) {
			vetor[indice] = item;
			indice++;
		}else {
			System.out.println("Pilha cheia!");
		}
	}
	
	public Object desempilhar() {
		if(!pilhaVazia()) {
			indice --;
			return vetor[indice];
		}else {
			System.out.println("Pilha vazia!");
			return null;
		}
	}
	public boolean pilhaVazia() {
		return indice == 0;
	}
	public boolean pilhaCheia() {
		return indice == vetor.length;
	}
	 
}
