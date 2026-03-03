package br.com.eduardo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;

import br.com.eduardo.dao.ClienteDAO;
import br.com.eduardo.dao.IClienteDAO;
import br.com.eduardo.domain.Cliente;

public class ClienteTeste {

	@Test
	public void cadastrarTeste() throws Exception {

		IClienteDAO dao = new ClienteDAO();

		Cliente cliente = new Cliente();
		cliente.setCodigo("01");
		cliente.setNome("Luiz Eduardo");

		Integer qtd = dao.cadastrar(cliente);
		assertTrue(qtd == 1);

		Cliente clienteBD = dao.consultar(cliente.getCodigo());
		assertNotNull(clienteBD);
		assertNotNull(clienteBD.getId());
		assertEquals(cliente.getCodigo(), clienteBD.getCodigo());
		assertEquals(cliente.getNome(), clienteBD.getNome());

		clienteBD.setNome("Luiz Atualizado");
		Integer qtdAtualizar = dao.atualizar(clienteBD);
		assertTrue(qtdAtualizar == 1);

		Cliente clienteAtualizado = dao.consultar(cliente.getCodigo());
		assertEquals("Luiz Atualizado", clienteAtualizado.getNome());

		Cliente cliente2 = new Cliente();
		cliente2.setCodigo("02");
		cliente2.setNome("Maria Silva");
		dao.cadastrar(cliente2);

		List<Cliente> list = dao.buscarTodos();
		assertNotNull(list);
		assertTrue(list.size() >= 2);

		Integer qtdDel = dao.excluir(clienteBD);
		assertNotNull(qtdDel);

		Integer qtdDel2 = dao.excluir(cliente2);
		assertNotNull(qtdDel2);
	}
}
