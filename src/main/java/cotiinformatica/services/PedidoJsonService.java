package cotiinformatica.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import cotiinformatica.entities.Pedido;
import cotiinformatica.interfaces.PedidoService;

import java.nio.file.Files;
import java.nio.file.Paths;

public class PedidoJsonService implements PedidoService {

    @Override
    public void salvarPedido(Pedido pedido) throws Exception {

        var objectMapper = new ObjectMapper();

        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

        var diretorio = Paths.get("dados", "json"); //dados/json/
        Files.createDirectories(diretorio);

        var arquivo = diretorio.resolve("pedido_" + pedido.getItensPedido() + ".json");

        objectMapper.writeValue(arquivo.toFile(), pedido);
    }
}