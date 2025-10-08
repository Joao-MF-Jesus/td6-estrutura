//João marcelo ferreira de jesus
package util;

public interface IListaAleatoria<T> extends ILista<T> {
	public abstract boolean adicionar(T elemento, int posicao);
	public abstract boolean substituir(T elemento, int posicao);
}
