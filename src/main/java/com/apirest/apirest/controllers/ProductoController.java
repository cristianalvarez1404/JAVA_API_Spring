package com.apirest.apirest.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.apirest.apirest.repositories.IProductoRepository;
import com.apirest.apirest.entities.Producto;;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private IProductoRepository productoRepository;

    @GetMapping("/")
    public List<Producto> getAllProductos(){
        return productoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Producto getProductById(@PathVariable Long id){
        return productoRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro producto con id " + id));
    }

    @PostMapping("/")
    public Producto createProducto(@RequestBody Producto producto){
        return productoRepository.save(producto);
    }

    @PutMapping("/{id}")
    public Producto updateProducto(@PathVariable Long id, @RequestBody Producto detallesProducto){
        Producto product = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro producto con id " + id));
    
        product.setNombre(detallesProducto.getNombre());
        product.setPrecio(detallesProducto.getPrecio());
        
        return productoRepository.save(product);
    }

    @DeleteMapping("/")
    public String deleteProduct(@PathVariable Long id){
        Producto product = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("No se encontro producto con id " + id));

        productoRepository.delete(product);
        return "El producto con id :" + id + " fue eliminado correctamente.";
    }

}
