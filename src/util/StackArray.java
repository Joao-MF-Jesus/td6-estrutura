//João marcelo ferreira de jesus
package util;

/**
 * Política de Funcionamento (LIFO - Last In, First Out):
 *    incluir (push) : colocamos o elemento no final (topo)
 *    retirar (pop) : retiramos o elemento do final (topo)
 * @param <T>
 */
public class StackArray<T> implements Stack<T> {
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
	public StackArray() {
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
	
	public boolean push(T elemento) {
		this.verificarNecessidadeDeCrescimento();
		this.arrayInterno[this.numElementos] = elemento;
		this.numElementos++;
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
	
	public T pop() {
		if(numElementos == 0)
			return null;
		Object retorno = this.arrayInterno[this.numElementos-1];
		this.arrayInterno[this.numElementos-1] = null;
		this.numElementos--;
		return (T)retorno;		
	}
	
	public int obterNumElementos() {
		return this.numElementos;
	}
}
