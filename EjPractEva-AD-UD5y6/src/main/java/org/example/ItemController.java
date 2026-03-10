package org.example;

import org.example.EstadisticasDTO;
import org.example.ItemDTO;
import org.example.Item;
import org.example.ItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService service;

    @PostMapping
    public ResponseEntity<Item> create(@Valid @RequestBody ItemDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Item> getOne(@PathVariable String id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Item>> getByCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(service.findByCategoria(categoria));
    }

    @PutMapping("/categoria/{categoriaAntigua}")
    public ResponseEntity<Void> updateCategoria(@PathVariable String categoriaAntigua, @RequestParam String categoriaNueva) {
        service.actualizarCategoria(categoriaAntigua, categoriaNueva);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/estadisticas")
    public ResponseEntity<EstadisticasDTO> getEstadisticas() {
        return ResponseEntity.ok(service.obtenerEstadisticas());
    }
}