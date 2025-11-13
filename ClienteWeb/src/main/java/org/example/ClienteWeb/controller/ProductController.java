package org.example.ClienteWeb.controller;

import org.example.ClienteWeb.dao.ProductoDao;
import org.example.ClienteWeb.entity.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping(value = "/product")
public class ProductController {

    final ProductoDao productoDao;

    public ProductController(ProductoDao productoDao) {
        this.productoDao = productoDao;
    }

    @GetMapping({"/list", "", "/"})
    public String listarProductos(Model model) {
        model.addAttribute("listaProductos", productoDao.listar());
        return "product/list";
    }

    // Para la busqueda
    @GetMapping("/buscar")
    public String buscarProductoPorId(@RequestParam("id") int id, Model model) {
        try {
            // Buscar el producto por ID usando tu ProductoDao
            Product productoEncontrado = productoDao.buscarPorId(id);

            if (productoEncontrado != null) {
                // Producto encontrado
                model.addAttribute("productoBuscado", productoEncontrado);
                model.addAttribute("errorBusqueda", null);
            } else {
                // Producto no encontrado
                model.addAttribute("productoBuscado", null);
                model.addAttribute("errorBusqueda", " No se encontró ningún producto con ID: " + id);
            }

        } catch (Exception e) {
            // Error en la búsqueda
            model.addAttribute("productoBuscado", null);
            model.addAttribute("errorBusqueda", "Error al buscar el producto: " + e.getMessage());
        }

        // También cargamos la lista completa para mostrar ambas cosas
        model.addAttribute("listaProductos", productoDao.listar());
        return "product/list";
    }

    
}