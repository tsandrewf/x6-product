package ru.jabki.x6_product.service;

import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import ru.jabki.x6_product.exception.ProductException;
import ru.jabki.x6_product.repository.ProductRepository;
import ru.jabki.x6_product.model.Product;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Set;

@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional(rollbackFor = Exception.class)
    public Product create(final Product product) {
        validate(product);
        return productRepository.insert(product);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "product", key = "#id")
    public Product getById(final long id) {
        return productRepository.getById(id);
    }

    @Transactional(readOnly = true)
    public HashMap<Long, Boolean> exist(final Set<Long> ids) {
        return productRepository.exist(ids);
    }

    @Transactional(rollbackFor = Exception.class)
    @CachePut(value = "product", key = "#product.id()")
    public Product update(final Product product) {
        validate(product);
        final Product existProduct = getById(product.getId());
        existProduct.setName(product.getName());
        existProduct.setPrice(product.getPrice());
        existProduct.setArticle(product.getArticle());
        existProduct.setLength(product.getLength());
        existProduct.setWidth(product.getWidth());
        existProduct.setHeight(product.getHeight());
        existProduct.setWeight(product.getWeight());
        productRepository.update(existProduct);
        return existProduct;
    }

    private void validate(final Product product) {
        if (product == null) {
            throw new ProductException("Продукт не задан");
        }
        if (!StringUtils.hasText(product.getArticle())) {
            throw new ProductException("Артикул продукта не задан");
        }
        if (!StringUtils.hasText(product.getName())) {
            throw new ProductException("Название продукта не задано");
        }

        if (product.getPrice() == null) {
            throw new ProductException("Цена продукта не задана");
        }
        if (product.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ProductException("Цена продукта должна быть больше нуля");
        }

        if (product.getLength() != null && product.getLength() <= 0) {
            throw new ProductException("Длина продукта должна быть больше нуля");
        }

        if (product.getWidth() != null && product.getWidth() <= 0) {
            throw new ProductException("Ширина продукта должна быть больше нуля");
        }

        if (product.getHeight() != null && product.getHeight() <= 0) {
            throw new ProductException("Высота продукта должна быть больше нуля");
        }

        if (product.getWeight() != null && product.getWeight() <= 0) {
            throw new ProductException("Вес продукта должен быть больше нуля");
        }
    }
}
