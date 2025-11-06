package bck.prod.pe.bckprod.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bck.prod.pe.bckprod.entity.Product;
import bck.prod.pe.bckprod.repository.ProductRepository;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductController {
	
	@Autowired
    private ProductRepository repo;

    @GetMapping
    public List<Product> listar() {
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<Product> crear(@RequestBody Product p) {
        Product nuevo = repo.save(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> actualizar(@PathVariable Long id, @RequestBody Product p) {
        return repo.findById(id)
            .map(existente -> {
                existente.setNombre(p.getNombre());
                existente.setPrecio(p.getPrecio());
                return ResponseEntity.ok(repo.save(existente));
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> eliminar(@PathVariable Long id) {
        return repo.findById(id)
            .map(e -> {
                repo.delete(e);
                return ResponseEntity.noContent().build();
            })
            .orElse(ResponseEntity.notFound().build());
    }
}
