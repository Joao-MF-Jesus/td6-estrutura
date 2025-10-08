//João marcelo ferreira de jesus
package util;

public interface IListaCircular<T> {
    public abstract boolean adicionar(T elemento);
    public abstract T obter();
    public abstract T remover();
    public abstract int obterNumElementos();
}
