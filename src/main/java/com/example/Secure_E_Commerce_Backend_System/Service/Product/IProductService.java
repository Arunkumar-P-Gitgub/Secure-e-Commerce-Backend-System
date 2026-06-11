package com.example.Secure_E_Commerce_Backend_System.Service.Product;

import com.example.Secure_E_Commerce_Backend_System.DTO.ProductDto;
import com.example.Secure_E_Commerce_Backend_System.Model.Product;
import com.example.Secure_E_Commerce_Backend_System.Request.AddProductRequest;
import com.example.Secure_E_Commerce_Backend_System.Request.ProductUpdateRequest;

import java.util.List;

public interface IProductService {
    Product addProduct(AddProductRequest product);
    Product getProductById(Long id);
    void deleteProductById(Long id);
    Product updateProduct(ProductUpdateRequest product, Long productId);

    List<Product> getAllProducts();
    List<Product> getProductsByCategory(String category);
    List<Product> getProductsByBrand(String brand);
    List<Product> getProductsByCategoryAndBrand(String category, String brand);
    List<Product> getProductsByName(String name);
    List<Product> getProductsByBrandAndName(String brand, String name);
    Long countProductsByBrandAndName( String brand,String name);

    ProductDto convertToDto(Product product);

    List<ProductDto> getConvertedProducts(List<Product> products);
}
