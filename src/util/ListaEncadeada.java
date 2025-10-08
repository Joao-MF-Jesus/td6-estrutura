//João marcelo ferreira de jesus
package util;

public class ListaEncadeada<T> implements IListaAleatoria<T> {
	//
	// ATRIBUTOS
	// 
	private int     numElementos;
	protected No<T> primeiro;
	private   No<T> ultimo;
	
	//
	// CLASSE INTERNA (No<T>)
	//
	protected class No<T> {
		//
		// ATRIBUTOS
		//
		public No<T> proximo;
		public T elemento;
		
		//
		// CONSTRUTOR
		//
		public No(T elemento) {
			this.elemento = elemento;
			this.proximo = null;
		}
	}
	
	//
	// MÉTODOS
	//
	public ListaEncadeada() {
		this.numElementos = 0;
		this.primeiro = null;
		this.ultimo = null;
	}
	
	/**
	 * Adiciona o elemento no final da lista encadeada
	 * @param elemento objeto a ser adicionado
	 * @return sempre será true
	 */
	public boolean adicionar(T elemento) {
		No<T> novoNo = new No(elemento);
		if(this.numElementos == 0)
			this.primeiro = novoNo;
		else
			this.ultimo.proximo = novoNo;
		this.ultimo = novoNo;
		this.numElementos++;
		return true;		
	}
	
	/**
	 * Adiciona um novo elemento na posição indicada
	 * @param elemento objeto a ser adicionado
	 * @param posicao local onde o elemento deve ser colocado na lista
	 * @return
	 */
	public boolean adicionar(T elemento, int posicao) {
		if(posicao < 0 || posicao > this.numElementos)
			return false;
		if(posicao == this.numElementos)
			// 1o situação - colocar o elemento no final
			return this.adicionar(elemento);
		No<T> novoNo = new No(elemento);
		if(posicao == 0) {
			// 2o situação - colocar o elemento no início
			novoNo.proximo = this.primeiro;
			this.primeiro = novoNo;
		} else {
			// 3o situação - colocar o elemento no meio (entre nós existentes)
			No<T> aux = this.primeiro;
			for(int i = 0; i < posicao - 1; i++) 
				aux = aux.proximo;
			novoNo.proximo = aux.proximo;
			aux.proximo = novoNo;
		}
		this.numElementos++;
		return true;
	}
	
	/**
	 * Substitui na posição indicada o elemento que estava presente pelo parâmetro passado
	 * @param elemento objeto a ser colocado em substituição
	 * @param posicao local onde o elemento deve ser colocado na lista
	 * @return
	 */
	public boolean substituir(T elemento, int posicao) {
		if(posicao < 0 || posicao > this.numElementos)
			return false;
		No<T> aux = this.primeiro;
		for(int i = 0; i < posicao - 1; i++) 
			aux = aux.proximo;
		aux.elemento = elemento;
		return true;
	}
	
	/**
	 * Retorna o elemento presente na posição indicada
	 * @param posicao
	 * @return
	 */
	public T obter(int posicao) {
		if(posicao < 0 || posicao >= this.numElementos)
			return null;
		No<T> aux = this.primeiro;
		for(int i = 0; i < posicao; i++) 
			aux = aux.proximo;
		return aux.elemento;		
	}
	
	/**
	 * Retorna a posição em que o elemento está presente na lista encadeda. Se não
	 * estiver, retornamos -1 (NAO_ESTA_PRESENTE)
	 * @param elemento
	 * @return
	 */
	public int posicaoDe(T elemento) {
		int pos = 0;
		No<T> aux = this.primeiro;
		while(aux != null) {
			if(aux.elemento == elemento)
				return pos;
			pos++;
			aux = aux.proximo;
		}
		return NAO_ESTA_PRESENTE;
	}
	
	public boolean remover(int posicao) {
		if(posicao < 0 || posicao >= this.numElementos)
			return false;
		if(posicao == 0) {
			this.primeiro = this.primeiro.proximo;
			if(this.numElementos == 1)
				this.ultimo = null;
		} 
		else {
			No<T> aux = this.primeiro;
			for(int i = 0; i < posicao-1; i++)
				aux = aux.proximo;
			aux.proximo = aux.proximo.proximo;
			if(posicao == this.numElementos-1)
				this.ultimo = aux;
		}
		this.numElementos--;
		return true;
	}
	
	public boolean remover(T elemento) {
		No<T> anterior = null;
		No<T> atual = this.primeiro;
		while(atual != null) {
			if(atual.elemento == elemento) {
				if(anterior != null)
					anterior.proximo = atual.proximo;
				else 
					this.primeiro = this.primeiro.proximo;
				if(atual == this.ultimo)
					this.ultimo = anterior;
				this.numElementos--;	
				return true;
			}
			anterior = atual;
			atual = atual.proximo;
		}
		return false;
	}
	
	public int obterNumElementos() {
		return this.numElementos;
	}
}
