//João marcelo ferreira de jesus
package util;

public class ListaEncadeadaOrdenavel<T extends Comparable<T>> extends ListaEncadeada<T> implements IListaOrdenavel<T> {

	/**
	 * Implementação do insertion sort na lista array ordenável
	 */
	public void ordenar() {
		if(this.obterNumElementos() < 2)
			return;		
		No<T> atual = this.primeiro;	
		// Vamos neste loop descobrir onde está o menor de todos entre
		// o atual até o final da lista
		while(atual.proximo != null) {
			No<T> menor = atual;
			No<T> aux = atual.proximo;
			// Vamos percorrer a lista até ficar com o menor de todos entre
			// o atual e o final
			while(aux != null) {
				if(aux.elemento.compareTo(menor.elemento) < 0)
					menor = aux;
				aux = aux.proximo;
			}
			// Vamos trocar os elementos entre os nós atual e menor
			T aux2 = menor.elemento;
			menor.elemento = atual.elemento;
			atual.elemento = aux2;
			// Avanço o atual
			atual = atual.proximo;
		}
	}
}
