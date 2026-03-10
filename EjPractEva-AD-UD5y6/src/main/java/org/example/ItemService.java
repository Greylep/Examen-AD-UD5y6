// src/main/java/com/tienda/services/ItemService.java
package org.example;

import org.example.EstadisticasDTO;
import org.example.ItemDTO;
import org.example.Item;
import org.example.ItemNotFoundException;
import org.example.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository repository;
    private static final int LIMITE_BAJO_STOCK = 100;

    public Item save(ItemDTO dto) {
        Item item = new Item();
        item.setNombre(dto.getNombre());
        item.setCategoria(dto.getCategoria());
        item.setStock(dto.getStock());
        item.setPrecio(dto.getPrecio());
        return repository.save(item);
    }

    public void deleteById(String id) {
        if (!repository.existsById(id)) throw new ItemNotFoundException(id);
        repository.deleteById(id);
    }

    public Item findById(String id) {
        return repository.findById(id).orElseThrow(() -> new ItemNotFoundException(id));
    }

    public List<Item> findByCategoria(String categoria) {
        return repository.findByCategoria(categoria);
    }

    public void actualizarCategoria(String categoriaAntigua, String categoriaNueva) {
        List<Item> items = repository.findByCategoria(categoriaAntigua);
        for (Item item : items) {
            item.setCategoria(categoriaNueva);
        }
        repository.saveAll(items);
    }

    public EstadisticasDTO obtenerEstadisticas() {
        EstadisticasDTO stats = new EstadisticasDTO();
        stats.setTotalItems(repository.count());
        stats.setItemsBajoStock(repository.countByStockLessThan(LIMITE_BAJO_STOCK));
        return stats;
    }
}