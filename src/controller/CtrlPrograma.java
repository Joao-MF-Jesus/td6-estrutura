//João marcelo ferreira de jesus
package controller;

import model.ModelException;
import model.Pessoa;
import util.IListaCircular;
import util.IListaOrdenavel;
import util.ListaArrayOrdenavel;
import util.ListaEncadeadaCircular;

public class CtrlPrograma {

	public static void main(String[] args) throws ModelException {
		// Polimorfismo com Interface
		IListaOrdenavel<Pessoa>  minhaLista = new ListaArrayOrdenavel<>();
		
		minhaLista.adicionar(new Pessoa("333-3","José da Silva",23));
		minhaLista.adicionar(new Pessoa("555-5","Maria de Souza",21));
		minhaLista.adicionar(new Pessoa("222-2","Pedro Pedrosa",28));
		minhaLista.adicionar(new Pessoa("444-4","Cláudia Barbosa",25));
		minhaLista.adicionar(new Pessoa("111-1","Luís Gouvea",33));
		minhaLista.adicionar(new Pessoa("012-3","Tânia Moreira",23));
					
		for(int i = 0; i < minhaLista.obterNumElementos(); i++)
			System.out.println(minhaLista.obter(i));
		System.out.println();
		
		minhaLista.ordenar();
		
		for(int i = 0; i < minhaLista.obterNumElementos(); i++)
			System.out.println(minhaLista.obter(i));
		System.out.println();
	}
	
	public static void main2(String[] args) {
		IListaCircular<String> circulo = new ListaEncadeadaCircular<>();
		
		circulo.adicionar("primeiro");
		circulo.adicionar("segundo");
		circulo.adicionar("terceiro");
		circulo.adicionar("quarto");
		
		for(int i = 0; i < 15; i++)
			System.out.println(circulo.obter());
	}
}
