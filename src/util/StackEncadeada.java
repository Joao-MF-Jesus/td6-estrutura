//João marcelo ferreira de jesus
package util;

public class StackEncadeada<T> implements Stack<T> {
	//
	// ATRIBUTOS
	// 
	private int   numElementos;
	private No<T> topo;
	
	//
	// CLASSE INTERNA (No<T>)
	//
	private class No<T> {
		//
		// ATRIBUTOS
		//
		public No<T> anterior;
		public T elemento;
		
		//
		// CONSTRUTOR
		//
		public No(T elemento) {
			this.elemento = elemento;
			this.anterior = null;
		}
	}
	
	//
	// MÉTODOS
	//
	public StackEncadeada() {
		this.numElementos = 0;
		this.topo = null;
	}
	
	/**
	 * Adiciona o elemento no final da lista encadeada
	 * @param elemento objeto a ser adicionado
	 * @return sempre será true
	 */
	public boolean push(T elemento) {
		No<T> novoNo = new No(elemento);
		novoNo.anterior = this.topo;
		this.topo = novoNo;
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
		No<T> aux = this.topo;
		for(int i = this.numElementos-1; i >= 0; i--) 
			aux = aux.anterior;
		return aux.elemento;		
	}
	
	/**
	 * Retorna a posição em que o elemento está presente na lista encadeda. Se não
	 * estiver, retornamos -1 (NAO_ESTA_PRESENTE)
	 * @param elemento
	 * @return
	 */
	public int posicaoDe(T elemento) {
		int pos = this.numElementos-1;
		No<T> aux = this.topo;
		while(aux != null) {
			if(aux.elemento == elemento)
				return pos;
			pos--;
			aux = aux.anterior;
		}
		return NAO_ESTA_PRESENTE;
	}
	
	public T pop() {
		if(this.numElementos == 0)
			return null;
		Object retorno = this.topo.elemento;
		this.topo = this.topo.anterior;
		this.numElementos--;
		return (T)retorno;
	}
	
	
	public int obterNumElementos() {
		return this.numElementos;
	}
}
