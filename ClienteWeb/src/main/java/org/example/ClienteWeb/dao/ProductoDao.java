package org.example.ClienteWeb.dao;

import org.example.ClienteWeb.entity.Product;
import org.example.ClienteWeb.entity.ProductDto;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Component
public class ProductoDao {

    public List<Product> listar() {
        // 1. Crear un RestTemplate con autenticación básica

        RestTemplate restTemplate = new RestTemplateBuilder()
                .basicAuthentication( "oscar.diaz@gmail.com", "oscar.diaz")
        .build();

        // 2. Ejecutar la petición GET y recibir la respuesta
        ResponseEntity<Product[]> response = restTemplate.getForEntity(
                "http://localhost:8080/api/product", Product[].class);

        // 3. Devolver la lista de productos del cuerpo de la respuesta
        return Arrays.asList(response.getBody());
    }



    public Product buscarPorId(int id){

        Product product = null;
        RestTemplate restTemplate = new RestTemplate();
        String url = "http://localhost:8080/product/" + id;
        ResponseEntity<ProductDto> forEntity = restTemplate.getForEntity(url, ProductDto.class);

        if(forEntity.getStatusCode().is2xxSuccessful()){
            ProductDto productDto = forEntity.getBody();
            product = productDto.getProducto();
        }
        return product;
    }

    public void deleteProductById(int id){
        RestTemplate restTemplate = new RestTemplate();
        restTemplate.delete("http://localhost:8080/product?id="+id);
    }

}