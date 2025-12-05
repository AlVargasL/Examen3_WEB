package mx.edu.utez.Examen_3_WEB.service;

import mx.edu.utez.Examen_3_WEB.dto.OrdenCompraDto;
import mx.edu.utez.Examen_3_WEB.model.OrdenCompra;
import mx.edu.utez.Examen_3_WEB.repository.OrdenCompraRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class OrdenCompraService {

    OrdenCompraRepository ordenCompraRepository;

    public OrdenCompraService(OrdenCompraRepository ordenCompraRepository){
        this.ordenCompraRepository = ordenCompraRepository
    }

    public Map<String, Object> createOrdenCompra(OrdenCompraDto dto){
        Map<String, Object> mapResponse = new HashMap<>();

        OrdenCompra orden1 = new OrdenCompra();
        orden1.setMontoTotal(dto.getMontoTotal());
        orden1.setClienteEmail(dto.getClienteEmail());
        orden1.setFechaCreacion(dto.getFechaCreacion());
        ordenCompraRepository.save(orden1);

        mapResponse.put("mensaje", "Orden de compra creada con exito");
        mapResponse.put("code", 201);

        return mapResponse;
    }

    public Map<String, Object> getOrdenCompraById(Integer id){
        Map<String, Object> mapResponse = new HashMap<>();
        ordenCompraRepository.findById(id);

        Optional<OrdenCompra> optOrdenCompra = ordenCompraRepository.findById(id);
        if(optOrdenCompra.isPresent()){
            mapResponse.put("ordenCompra", optOrdenCompra.get());
            mapResponse.put("mensaje", "Orden de compra encontrada");
            mapResponse.put("code", 200);
        }
        else {
            mapResponse.put("mensaje", "Orden de compra no encontrado");
            mapResponse.put("code", 404);
        }
        return mapResponse;
    }

    public Map<String, Object> deleteOrdenCompra(Integer id){
        Map<String, Object> mapResponse = new HashMap<>();

        Optional<OrdenCompra> optOrdenCompra = ordenCompraRepository.findById(id);
        if(optOrdenCompra.isPresent()){
            OrdenCompra ordenExistente = optOrdenCompra.get();
            ordenCompraRepository.delete(ordenExistente);
            mapResponse.put("mensaje", "Orden de compra eliminada con exito");
            mapResponse.put("code", 200);
            mapResponse.put("ordenCompra", ordenExistente);
        }
        else {
            mapResponse.put("mensaje", "Orden de compra no encontrada");
            mapResponse.put("code", 404);
        }
        return mapResponse;
    }
}
