//João marcelo ferreira de jesus
package util;

public class ListaArrayCircular<T> implements IListaCircular<T> {
	//
	// CONSTANTES
	// 
	public final static int ATUAL_NULO = -1;
	public final static int TAMANHO_INICIAL = 3;
	public final static int FATOR_CRESCIMENTO = 5;
	
	//
	// ATRIBUTOS
	//
	private Object[] arrayInterno;
	private int      numElementos;
	private int      atual;
	
	//
	// MÉTODOS
	//
	public ListaArrayCircular() {
		this.atual = ATUAL_NULO;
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
		if(this.numElementos == 0) {
			this.arrayInterno[0] = elemento;
			this.atual = 0;
		} else {
			// Avanço uma posição todos os elementos que estão 
			// da posição atual até o final
			for(int i = this.numElementos; i > this.atual; i--)
				this.arrayInterno[i] = this.arrayInterno[i-1];
			this.arrayInterno[this.atual] = elemento;
			this.atual++;
		}
		this.numElementos++;		
		return true;
	}

	public T obter() {
		if(this.numElementos == 0)		
			return null;
		Object retorno = this.arrayInterno[this.atual];
		this.atual++;
		if(this.atual == this.numElementos)
			this.atual = 0;
		return (T)retorno;
	}
	
	public T remover() {
		if(this.numElementos == 0)		
			return null;
		Object retorno = this.arrayInterno[this.atual];
		// Retrocedo uma posição todos os elementos que estão 
		// do final até a posição atual  
		for(int i = this.atual; i < this.numElementos-1; i++)
			this.arrayInterno[i] = this.arrayInterno[i+1];
		this.arrayInterno[this.numElementos-1] = null;
		this.numElementos--;		
		if(this.numElementos == 0)
			this.atual = ATUAL_NULO;
		return (T)retorno;		
	}
		
	public int obterNumElementos() {
		return this.numElementos;
	}
}
