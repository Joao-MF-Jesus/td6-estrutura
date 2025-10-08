// João Marcelo Ferreira de Jesus

package util;

public class ListaEncadeadaCircular<T> implements IListaCircular<T> {
    private class No {
        T elemento;
        No proximo;
        No anterior;

        No(T elemento) {
            this.elemento = elemento;
        }
    }

    private No atual;
    private int tamanho;

    public ListaEncadeadaCircular() {
        atual = null;
        tamanho = 0;
    }

    @Override
    public boolean adicionar(T elemento) {
        if (elemento == null) return false;

        No novo = new No(elemento);
        if (atual == null) {
            novo.proximo = novo;
            novo.anterior = novo;
            atual = novo;
        } else {
            No anterior = atual.anterior;
            anterior.proximo = novo;
            novo.anterior = anterior;
            novo.proximo = atual;
            atual.anterior = novo;
        }
        tamanho++;
        return true;
    }

    @Override
    public T obter() {
        return (atual != null) ? atual.elemento : null;
    }

    @Override
    public T remover() {
        if (atual == null) return null;

        T elementoRemovido = atual.elemento;

        if (tamanho == 1) {
            atual = null;
        } else {
            No anterior = atual.anterior;
            No proximo = atual.proximo;
            anterior.proximo = proximo;
            proximo.anterior = anterior;
            atual = proximo;
        }

        tamanho--;
        return elementoRemovido;
    }

    @Override
    public int obterNumElementos() {
        return tamanho;
    }

    @Override
    public String toString() {
        if (atual == null) return "[]";

        StringBuilder sb = new StringBuilder("[");
        No temp = atual;
        for (int i = 0; i < tamanho; i++) {
            sb.append(temp.elemento);
            if (i < tamanho - 1) sb.append(", ");
            temp = temp.proximo;
        }
        sb.append("]");
        return sb.toString();
    }
}
