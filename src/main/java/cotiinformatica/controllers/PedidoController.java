package cotiinformatica.controllers;

import cotiinformatica.entities.Cliente;
import cotiinformatica.entities.ItemPedido;
import cotiinformatica.entities.Pedido;
import cotiinformatica.entities.Produto;
import cotiinformatica.services.PedidoJsonService;
import cotiinformatica.services.PedidoXmlService;

public class PedidoController {

    public void cadastrarPedido() {

        System.out.println("\n*** CADASTRO DE PEDIDO ***\n");

        var produto1 = new Produto();
        produto1.setNome("Notebook Asus");
        produto1.setPreco(4000.0);

        var produto2 = new Produto();
        produto2.setNome("Monitor Acer");
        produto2.setPreco(1000.0);

        var cliente = new Cliente();
        cliente.setNome("Matheus Magalhães");
        cliente.setCpf("123.456.789-00");

        var itemPedido1 = new ItemPedido();
        itemPedido1.setProduto(produto1);
        itemPedido1.setQuantidade(10);
        itemPedido1.setTotal(produto1.getPreco() * itemPedido1.getQuantidade());


        var itemPedido2 = new ItemPedido();
        itemPedido2.setProduto(produto2);
        itemPedido2.setQuantidade(10);
        itemPedido2.setTotal(produto2.getPreco() * itemPedido2.getQuantidade());


        var pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setValor(itemPedido1.getTotal() + itemPedido1.getTotal());
        pedido.getItensPedido().add (itemPedido1);
        pedido.getItensPedido().add (itemPedido2);

        try{
            var pedidoXmlService = new PedidoXmlService();
            pedidoXmlService.salvarPedido(pedido);

            System.out.println("\nPedido XML gerado com sucesso!");

            var pedidoJsonService = new PedidoJsonService();
            pedidoJsonService.salvarPedido(pedido);

            System.out.println("\nPedido JSON gerado com sucesso!");
        }
        catch(Exception e){
            System.out.println("\nErro : " + e.getMessage());
        }

    }
}
