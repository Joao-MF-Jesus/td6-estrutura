//João marcelo ferreira de jesus
package util;

public interface ILista<T> {
	final public static int NAO_ESTA_PRESENTE = -1;
	
	public abstract boolean adicionar(T elemento);	
	public abstract T obter(int posicao);
	public abstract int posicaoDe(T elemento);
	public abstract boolean remover(int posicao);
	public abstract boolean remover(T elemento);
	public abstract int obterNumElementos();
}
