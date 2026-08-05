package cotiinformatica.services;

import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import cotiinformatica.entities.Pedido;
import cotiinformatica.interfaces.PedidoService;

import java.nio.file.Files;
import java.nio.file.Paths;

public class PedidoXmlService implements PedidoService {

    @Override
    public void salvarPedido(Pedido pedido) throws Exception {

        var xmlMapper = new XmlMapper();

        xmlMapper.registerModule(new JavaTimeModule());
        xmlMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        xmlMapper.enable(SerializationFeature.INDENT_OUTPUT);

        var diretorio = Paths.get("dados", "xml");
        Files.createDirectories(diretorio);

        var arquivo = diretorio.resolve("pedido_" + pedido.getItensPedido() + ".xml");

        xmlMapper.writeValue(arquivo.toFile(), pedido);
    }
}
