package br.com.ufce.jdbc;

import java.util.List;

import br.com.ufce.jdbc.dao.ContatoDao;
import br.com.ufce.jdbc.modelo.Contato;

public class ApagaRegistro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ContatoDao dao = new ContatoDao();
		
		List<Contato> contatos = dao.getContatos();
		if (!contatos.isEmpty()) {
			Contato contatoParaRemover = contatos.get(2);
			dao.removeContato(contatoParaRemover);
			System.out.println("Contato removido");
		}
	}

}
