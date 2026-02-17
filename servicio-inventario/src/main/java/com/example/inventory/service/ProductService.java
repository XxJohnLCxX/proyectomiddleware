package com.example.inventory.service;

import com.example.inventory.model.Product;
import com.example.inventory.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    /**
     * Obtiene todos los productos
     */
    @Transactional(readOnly = true)
    public List<Product> obtenerTodos() {
        return productRepository.findAll();
    }

    /**
     * Obtiene un producto por su ID
     */
    @Transactional(readOnly = true)
    public Optional<Product> obtenerPorId(Long id) {
        return productRepository.findById(id);
    }

    /**
     * Crea un nuevo producto
     */
    public Product crear(Product product) {
        return productRepository.save(product);
    }

    /**
     * Actualiza un producto existente
     */
    public Product actualizar(Long id, Product productDetails) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setNombre(productDetails.getNombre());
                    product.setCantidad(productDetails.getCantidad());
                    product.setPrecio(productDetails.getPrecio());
                    product.setDescripcion(productDetails.getDescripcion());
                    return productRepository.save(product);
                })
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
    }

    /**
     * Elimina un producto por su ID
     */
    public void eliminar(Long id) {
        productRepository.deleteById(id);
    }

    /**
     * Verifica si un producto existe
     */
    @Transactional(readOnly = true)
    public boolean existe(Long id) {
        return productRepository.existsById(id);
    }
}
