package br.com.ufce.jdbc;

import java.util.List;

import br.com.ufce.jdbc.dao.ContatoDao;
import br.com.ufce.jdbc.modelo.Contato;

public class TestaLista {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ContatoDao dao = new ContatoDao();
		
		List<Contato> contatos = dao.getContatos();

		for (Contato contato: contatos) {
			System.out.println(contato.getId());
			System.out.println("Nome: " + contato.getNome());
			System.out.println("Email: " + contato.getEmail());
			System.out.println("Endereço: " + contato.getEndereco());
			System.out.println("Data de Nascimento: " + contato.getDataNascimento().getTime() + "\n");
		}
	
	}

}
