//João marcelo ferreira de jesus
package util;

public class QueueEncadeada<T> implements Queue<T> {
	//
	// ATRIBUTOS
	// 
	private int   numElementos;
	private No<T> primeiro;
	private No<T> ultimo;
	
	//
	// CLASSE INTERNA (No<T>)
	//
	private class No<T> {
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
	public QueueEncadeada() {
		this.numElementos = 0;
		this.primeiro = null;
		this.ultimo = null;
	}
	
	/**
	 * Adiciona o elemento no final da fila encadeada
	 * @param elemento objeto a ser adicionado
	 * @return sempre será true
	 */
	public boolean push(T elemento) {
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
	
	public T pop() {
		if(this.numElementos == 0)
			return null;
		Object retorno = this.primeiro.elemento;
		this.primeiro = this.primeiro.proximo;
		if(this.numElementos == 1)
			this.ultimo = null;
		this.numElementos--;
		return (T)retorno;
	}
		
	public int obterNumElementos() {
		return this.numElementos;
	}
}
