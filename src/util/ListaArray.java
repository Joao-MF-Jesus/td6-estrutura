//João marcelo ferreira de jesus
package util;

public class ListaArray<T> implements IListaAleatoria<T> {
	//
	// CONSTANTES
	// 
	public final static int TAMANHO_INICIAL = 3;
	public final static int FATOR_CRESCIMENTO = 5;
	
	//
	// ATRIBUTOS
	//
	private Object[] arrayInterno;
	private int numElementos;
	
	//
	// MÉTODOS
	//
	public ListaArray() {
		this.numElementos = 0;
		this.arrayInterno = new Object[TAMANHO_INICIAL];
	}

	private void verificarNecessidadeDeCrescimento() {
		int tamanho = this.arrayInterno.length;
		if(tamanho == this.numElementos) {
			Object[] novoArray = new Object[tamanho + FATOR_CRESCIMENTO];
			for(int i = 0; i < tamanho; i++)
				novoArray[i] = this.arrayInterno[i];
			this.arrayInterno = novoArray;
		}
	}
	
	public boolean adicionar(T elemento) {
		this.verificarNecessidadeDeCrescimento();
		this.arrayInterno[this.numElementos] = elemento;
		this.numElementos++;
		return true;
	}

	public boolean adicionar(T elemento, int posicao) {
		if(posicao < 0 || posicao > this.numElementos)
			return false;
		this.verificarNecessidadeDeCrescimento();
		for(int i = this.numElementos; i > posicao; i--)
			this.arrayInterno[i] = this.arrayInterno[i-1];
		this.arrayInterno[posicao] = elemento;
		this.numElementos++;
		return true;
	}
	
	public boolean substituir(T elemento, int posicao) {
		if(posicao < 0 || posicao > this.numElementos)
			return false;
		this.arrayInterno[posicao] = elemento;
		return true;
	}

	public T obter(int posicao) {
		if(posicao < 0 || posicao >= this.numElementos)
			return null;
		return (T)this.arrayInterno[posicao];
	}
	
	public int posicaoDe(T elemento) {
		for(int i = 0; i < this.numElementos; i++) 
			if(this.arrayInterno[i] == elemento)
				return i;		
		return NAO_ESTA_PRESENTE;
	}
	
	public boolean remover(int posicao) {
		if(posicao < 0 || posicao >= this.numElementos)
			return false;
		for(int i = posicao; i < this.numElementos-1; i++)
			this.arrayInterno[i] = this.arrayInterno[i+1];
		this.arrayInterno[this.numElementos-1] = null;
		this.numElementos--;
		return true;		
	}
	
	public boolean remover(T elemento) {
		int posicao = this.posicaoDe(elemento);
		return this.remover(posicao);		
	}
	
	public int obterNumElementos() {
		return this.numElementos;
	}
}
