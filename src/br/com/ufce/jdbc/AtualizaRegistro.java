package br.com.ufce.jdbc;

import java.util.Calendar;
import java.util.List;

import br.com.ufce.jdbc.dao.ContatoDao;
import br.com.ufce.jdbc.modelo.Contato;

public class AtualizaRegistro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ContatoDao dao = new ContatoDao();
		
		// Listar os contatos existentes
		List<Contato> contatos = dao.getContatos();
		if (contatos.isEmpty()) {
			System.out.println("Nenhum contato disponível para atualizar");
			return;
		}
		
		Contato contatoParaAtualizar = contatos.get(1);
		System.out.println("\nContato antes da atualização:");
		System.out.println("ID: " + contatoParaAtualizar.getId());
        System.out.println("Nome: " + contatoParaAtualizar.getNome());
        System.out.println("Email: " + contatoParaAtualizar.getEmail());
        System.out.println("Endereço: " + contatoParaAtualizar.getEndereco());
        System.out.println("Data de Nascimento: " + contatoParaAtualizar.getDataNascimento().getTime());
        
        contatoParaAtualizar.setNome("Mary Kenneth Keller");
        contatoParaAtualizar.setEmail("mary.kenneth.keller@gmail.com");
        contatoParaAtualizar.setEndereco("EUA");
        Calendar novaData = Calendar.getInstance();
        novaData.set(1965, Calendar.JANUARY, 1);
        
        dao.alteraContato(contatoParaAtualizar);
	}

}
