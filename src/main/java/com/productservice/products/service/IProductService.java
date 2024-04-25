package com.productservice.products.service;

import com.productservice.products.exceptions.ProductNotPresentException;
import com.productservice.products.models.Product;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IProductService {


   Product getSingleProduct(Long id) throws ProductNotPresentException;

   List<Product> getAllProducts();

   Page<Product> getProductsContainingAName(String name, int pageSize, int startingElemIndex);
}
