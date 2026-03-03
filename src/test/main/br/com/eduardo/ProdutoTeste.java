package br.com.eduardo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;

import br.com.eduardo.dao.ProdutoDAO;
import br.com.eduardo.dao.IProdutoDAO;
import br.com.eduardo.domain.Produto;

public class ProdutoTeste {

    @Test
    public void cadastrarTeste() throws Exception {

        IProdutoDAO dao = new ProdutoDAO();

        Produto produto = new Produto();
        produto.setCodigo("10");
        produto.setNome("Notebook");
        produto.setPreco(2500.50);

        Integer qtd = dao.cadastrar(produto);
        assertTrue(qtd == 1);

        Produto produtoBD = dao.consultar(produto.getCodigo());
        assertNotNull(produtoBD);
        assertNotNull(produtoBD.getId());
        assertEquals(produto.getCodigo(), produtoBD.getCodigo());
        assertEquals(produto.getNome(), produtoBD.getNome());
        assertEquals(produto.getPreco(), produtoBD.getPreco(), 0.001);

        produtoBD.setNome("Notebook Atualizado");
        produtoBD.setPreco(3000.00);
        Integer qtdAtualizar = dao.atualizar(produtoBD);
        assertTrue(qtdAtualizar == 1);

        Produto produtoAtualizado = dao.consultar(produto.getCodigo());
        assertEquals("Notebook Atualizado", produtoAtualizado.getNome());
        assertEquals(3000.00, produtoAtualizado.getPreco(), 0.001);

        Produto produto2 = new Produto();
        produto2.setCodigo("11");
        produto2.setNome("Mouse");
        produto2.setPreco(50.00);
        dao.cadastrar(produto2);

        List<Produto> list = dao.buscarTodos();
        assertNotNull(list);
        assertTrue(list.size() >= 2);

        Integer qtdDel = dao.excluir(produtoBD);
        assertNotNull(qtdDel);

        Integer qtdDel2 = dao.excluir(produto2);
        assertNotNull(qtdDel2);
    }
}
