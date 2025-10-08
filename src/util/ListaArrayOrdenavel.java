//João marcelo ferreira de jesus
package util;

public class ListaArrayOrdenavel<T extends Comparable<T>> extends ListaArray<T> implements IListaOrdenavel<T> {

	/**
	 * Implementação do insertion sort na lista array ordenável
	 */
	public void ordenar() {
		for (int j = 0; j < this.obterNumElementos()-1; j++) {
			//
			// Primeiramente, vamos descobrir em que POSIÇÃO
			// está o menor elemento entre a posição 'j' e o final
			//
			int posMenor = j;
			for (int i = j + 1; i < this.obterNumElementos(); i++)
				if(this.obter(i).compareTo(this.obter(posMenor)) < 0)
					posMenor = i;
			//
			// Agora vamos fazer uma troca: vamos colocar o valor presente
			// na posição posMenor na posição j e o que está na posição j
			// colocaremos na posição posMenor
			//
			T aux = this.obter(j);
			this.substituir(this.obter(posMenor),j);
			this.substituir(aux,posMenor);
			//
			// Após a troca, o elemento presente na posição 'j' está na sua posição
			// final de ordenação. Assim, só precisamos ordenar da posição j+1 em diante
			// que é o que ocorrerá na próxima iteração do 'for' mais externo
		}
	}
}
