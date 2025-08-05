package br.com.ufce.jdbc;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Calendar;

import br.com.ufce.jdbc.dao.ContatoDao;
import br.com.ufce.jdbc.modelo.Contato;

public class TestConnection {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		Connection connection = new ConnectionFactory().getConnection();
		System.out.println("Conexão aberta");
		
		Contato contato = new Contato();
		
		System.out.println("Gravando...");
		contato.setNome("Ada Lovelace");
		contato.setEmail("adalovalace@gmail.com");
		contato.setEndereco("Inglaterra");
		contato.setDataNascimento(Calendar.getInstance());
		
		ContatoDao dao = new ContatoDao();
		
		dao.adiciona(contato);
		
		System.out.println("Fechando conexão...");
		connection.close();
		System.out.println("Conexão fechada");
	}

}
