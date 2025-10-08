//João marcelo ferreira de jesus
package model;

import java.text.Normalizer;

/**
 * Estamos indicando que a classe Pessoa é uma REALIZAÇÃO (implementação) da 
 * interface Comparable; assim podemos ter listas de pessoas e ordená-las
 */
public class Pessoa implements Comparable<Pessoa> {
	//
	// ATRIBUTOS
	//
	private String cpf;
	private String nome;
	private int    idade;

	//
	// MÉTODOS
	//
	public Pessoa(String cpf, String nome, int idade) throws ModelException {
		super();
		this.setCpf(cpf);
		this.setNome(nome);
		this.setIdade(idade);
	}

	public String getCpf() {
		return this.cpf;
	}

	public void setCpf(String cpf) throws ModelException {
		Pessoa.validarCpf(cpf);
		this.cpf = cpf;
	}

	public String getNome() {
		return this.nome;
	}

	public void setNome(String nome) throws ModelException {
		Pessoa.validarNome(nome);
		this.nome = nome;
	}

	public int getIdade() {
		return this.idade;
	}

	public void setIdade(int idade) throws ModelException {
		Pessoa.validarIdade(idade);
		this.idade = idade;
	}

	public static void validarCpf(String cpf) throws ModelException {
		if (cpf == null || cpf.length() == 0)
			throw new ModelException("O CPF não pode ser nulo!");
		/*if (cpf.length() != 14)
			throw new ModelException("O CPF deve conter 14 caracteres!");
		for (int i = 0; i < 14; i++) {
			char c = cpf.charAt(i);
			switch (i) {
			case 3:
			case 7:
				if (c != '.')
					throw new ModelException("O caracter na posição " + i + " deve ser '.'");
				break;
			case 11:
				if (c != '-')
					throw new ModelException("O caracter na posição 11 deve ser '-'");
				break;
			default:
				if (!Character.isDigit(c))
					throw new ModelException("O caracter na posição " + i + " deve ser dígito");
			}
		}*/
	}

	public static void validarNome(String nome) throws ModelException {
		if (nome == null || nome.length() == 0)
			throw new ModelException("O nome não pode ser nulo!");
		if(nome == null || nome.length() == 0)
			throw new ModelException("O nome não pode ser nulo!");
		String regex = "[A-Za-zÀ-ÿ ]{5,40}";
		if(!nome.matches(regex))
			throw new ModelException("Nome inválido!");		
	}

	public static void validarIdade(int idade) throws ModelException {
		if (idade < 0 || idade > 150)
			throw new ModelException("O valor passado para a idade é inválido: " + idade);
	}

    @Override
    public int compareTo(Pessoa outra) {
        if (outra == null)
            return 1;
        String nome1 = normalizar(nome);
        String nome2 = normalizar(outra.getNome());
        return nome1.compareTo(nome2);
    }

    private String normalizar(String texto) {
        if (texto == null)
            return "";
        String normalizado = Normalizer.normalize(texto, Normalizer.Form.NFD);

        return normalizado.replaceAll("[^\\p{ASCII}]", "").toLowerCase();

    }

    @Override
    public String toString() {
        return nome + " (" + idade + ")";
    }
}