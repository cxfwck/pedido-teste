package cotiinformatica.interfaces;

import cotiinformatica.entities.Pedido;

public interface PedidoService {

    /*
        Método abstrato
     */
    void salvarPedido(Pedido pedido) throws Exception;
}
