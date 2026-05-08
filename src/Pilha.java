import java.util.Calendar;
import java.util.NoSuchElementException;

public class Pilha<E> {

	private Celula<E> topo;
	private Celula<E> fundo;

	public Pilha() {

		Celula<E> sentinela = new Celula<E>();
		fundo = sentinela;
		topo = sentinela;

	}

	public boolean vazia() {
		return fundo == topo;
	}

	public void empilhar(E item) {

		topo = new Celula<E>(item, topo);
	}

	public E desempilhar() {

		E desempilhado = consultarTopo();
		topo = topo.getProximo();
		return desempilhado;

	}

	public E consultarTopo() {

		if (vazia()) {
			throw new NoSuchElementException("Nao há nenhum item na pilha!");
		}

		return topo.getItem();
	}

	/**
	 * Cria e devolve uma nova pilha contendo os primeiros numItens elementos
	 * do topo da pilha atual.
	 * 
	 * Os elementos são mantidos na mesma ordem em que estavam na pilha original.
	 * Caso a pilha atual possua menos elementos do que o valor especificado,
	 * uma exceção será lançada.
	 *
	 * @param numItens o número de itens a serem copiados da pilha original.
	 * @return uma nova instância de Pilha<E> contendo os numItens primeiros elementos.
	 * @throws IllegalArgumentException se a pilha não contém numItens elementos.
	 */
	public Pilha<E> subPilha(int numItens) {
		
		if(numItens <= 0 || vazia()){
			throw new IllegalArgumentException("Pilha vazia, número de itens 0");
		}

		Pilha<E> sub = new Pilha<>();
		Celula<E> cAux = this.topo;
		Pilha<E> aux = new Pilha<>();

		for (int i = 0; i < numItens; i++) {
			if(cAux == fundo){
				throw new IllegalArgumentException("Pilha sem elementos suficientes");
			}

			aux.empilhar(cAux.getItem());

			cAux = cAux.getProximo();
		}

		while(!aux.vazia()){
			sub.empilhar(aux.desempilhar());
		}

		return sub;
	}

	// private Object percorrePilhaSemDesempilharPorFor(int qnt){
	// 	Celula<E> aux = this.topo;
	// 	String g = "";
	// 	for (int i = 0; i < array.length; i++) {
			
	// 	}
	// 		g += String.valueOf(aux.getItem());
	// 		aux = aux.getProximo();
	// 	}while(!aux.equals(fundo));
	// 	return g;
	// }
}