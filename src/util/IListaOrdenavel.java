//João marcelo ferreira de jesus
package util;

public interface IListaOrdenavel<T extends Comparable<T>> extends IListaAleatoria<T> {
	
	public abstract void ordenar();

}
