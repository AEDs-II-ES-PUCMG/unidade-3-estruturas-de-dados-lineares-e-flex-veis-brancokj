import java.util.NoSuchElementException;

public class Fila<E> {

	private Celula<E> frente;
	private Celula<E> tras;
	
	Fila() {
		
		Celula<E> sentinela = new Celula<E>();
		frente = tras = sentinela;
	}
	
	public boolean vazia() {
		
		return (frente == tras);
	}
	
	public void enfileirar(E item) {
		
		Celula<E> novaCelula = new Celula<E>(item);
		
		tras.setProximo(novaCelula);
		tras = tras.getProximo();
	}
	
	public E desenfileirar() {
		
		E item = null;
		Celula<E> primeiro;
		
		item = consultarPrimeiro();
		
		primeiro = frente.getProximo();
		frente.setProximo(primeiro.getProximo());
		
		primeiro.setProximo(null);
			
		if (primeiro == tras)
			tras = frente;
		
		return item;
	}
	
	public E consultarPrimeiro() {

		if (vazia()) {
			throw new NoSuchElementException("Nao há nenhum item na fila!");
		}

		return frente.getProximo().getItem();

	}
	
	public void imprimir() {
		
		Celula<E> aux;
		
		if (vazia())
			System.out.println("A fila está vazia!");
		else {
			aux = this.frente.getProximo();
			while (aux != null) {
				System.out.println(aux.getItem());
				aux = aux.getProximo();
			}
		} 	
	}

    public int ocorrenciaDeCaracter(Character achar){
        Celula<E> aux = frente.getProximo();
        int contador = 0;
        while(!(aux == null)){
            if(aux.getItem().equals(achar)){
                contador++;
            }
            aux = aux.getProximo();
        }
        return contador;
    }

    public void imprimirLista(){
        Celula<E> aux = frente.getProximo();
        while(!(aux == null)){
            System.out.println(aux.getItem());
            aux = aux.getProximo();
        }
    }

    public Fila<E> extrairLote(int numItens){
        if(numItens <= 0 || vazia()){
			throw new IllegalArgumentException("Fila vazia, número de itens 0");
		}

        Fila<E> sub = new Fila<>();
        Celula<E> cAux = this.frente;

        for (int i = 0; i < numItens; i++) {
            if(cAux == null){
                throw new IllegalArgumentException("Fila sem elementos suficientes");
            }
            sub.enfileirar(cAux.getItem());
            cAux = cAux.getProximo();
        }
        return sub;
    }
}