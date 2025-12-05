package mx.edu.utez.Examen_3_WEB.controller;

import mx.edu.utez.Examen_3_WEB.dto.OrdenCompraDto;
import mx.edu.utez.Examen_3_WEB.service.OrdenCompraService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/orden-compra")
@CrossOrigin(origins = "*")
public class OrdenCompraController {

    OrdenCompraService ordenCompraService;

    public OrdenCompraController(OrdenCompraService ordenCompraService){
        this.ordenCompraService = ordenCompraService;
    }

    @GetMapping
    public ResponseEntity<Object> getById(Integer id){
        Map<String, Object> mapResponse = ordenCompraService.getOrdenCompraById(id);

        return new ResponseEntity<>(mapResponse, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Object> create(@RequestBody OrdenCompraDto dto){
        Map<String, Object> mapResponse = ordenCompraService.createOrdenCompra(dto);

        return new ResponseEntity<>(mapResponse, HttpStatus.CREATED);
    }

    @DeleteMapping
}
