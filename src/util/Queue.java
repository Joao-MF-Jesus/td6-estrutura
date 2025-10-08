//João marcelo ferreira de jesus
package util;

public interface Queue<T> {
	final public static int NAO_ESTA_PRESENTE = -1;
	
	boolean push(T elemento);
	T pop(); 
	T obter(int posicao);
	int posicaoDe(T elemento);
	int obterNumElementos(); 
}
