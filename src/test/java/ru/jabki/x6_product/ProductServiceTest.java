package ru.jabki.x6_product;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.jabki.x6_product.exception.ProductException;
import ru.jabki.x6_product.model.Product;
import ru.jabki.x6_product.repository.ProductRepository;
import ru.jabki.x6_product.service.ProductService;

import java.math.BigDecimal;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void createProduct_valid() {
        final Product product = getProduct();

        Mockito.when(productRepository.insert(product)).thenReturn(product);

        Product result = productService.create(product);

        assertThat(result).isEqualTo(product);
        verify(productRepository).insert(product);
    }

    @Test
    void createProduct_nullArticle_throwsProductException() {
        final Product product = getProduct();
        product.setArticle(null);

        final ProductException exception = assertThrows(
                ProductException.class,
                () -> productService.create(product)
        );

        assertEquals(exception.getMessage(), "Артикул продукта не задан");

        verify(productRepository, never()).insert(any());
    }

    @Test
    void createProduct_nullName_throwsProductException() {
        final Product product = getProduct();
        product.setName(null);

        final ProductException exception = assertThrows(
                ProductException.class,
                () -> productService.create(product)
        );

        assertEquals(exception.getMessage(), "Название продукта не задано");

        verify(productRepository, never()).insert(any());
    }

    @Test
    void createProduct_nullPrice_throwsProductException() {
        final Product product = getProduct();
        product.setPrice(null);

        final ProductException exception = assertThrows(
                ProductException.class,
                () -> productService.create(product)
        );

        assertEquals(exception.getMessage(), "Цена продукта не задана");

        verify(productRepository, never()).insert(any());
    }

    @Test
    void createProduct_notPositivePrice_throwsProductException() {
        final Product product = getProduct();
        product.setPrice(BigDecimal.valueOf(-1));

        final ProductException exception = assertThrows(
                ProductException.class,
                () -> productService.create(product)
        );

        assertEquals(exception.getMessage(), "Цена продукта должна быть больше нуля");

        verify(productRepository, never()).insert(any());
    }

    @Test
    void createProduct_notPositiveLength_throwsProductException() {
        final Product product = getProduct();
        product.setLength(-1);

        final ProductException exception = assertThrows(
                ProductException.class,
                () -> productService.create(product)
        );

        assertEquals(exception.getMessage(), "Длина продукта должна быть больше нуля");

        verify(productRepository, never()).insert(any());
    }

    @Test
    void createProduct_notPositiveWidth_throwsProductException() {
        final Product product = getProduct();
        product.setWidth(-1);

        final ProductException exception = assertThrows(
                ProductException.class,
                () -> productService.create(product)
        );

        assertEquals(exception.getMessage(), "Ширина продукта должна быть больше нуля");

        verify(productRepository, never()).insert(any());
    }

    @Test
    void createProduct_notPositiveHeight_throwsProductException() {
        final Product product = getProduct();
        product.setHeight(-1);

        final ProductException exception = assertThrows(
                ProductException.class,
                () -> productService.create(product)
        );

        assertEquals(exception.getMessage(), "Высота продукта должна быть больше нуля");

        verify(productRepository, never()).insert(any());
    }

    @Test
    void createProduct_notPositiveWeight_throwsProductException() {
        final Product product = getProduct();
        product.setWeight(-1);

        final ProductException exception = assertThrows(
                ProductException.class,
                () -> productService.create(product)
        );

        assertEquals(exception.getMessage(), "Вес продукта должен быть больше нуля");

        verify(productRepository, never()).insert(any());
    }

    private Product getProduct() {
        return Product.builder()
                .id(1L)
                .name("Test Name")
                .price(BigDecimal.valueOf(10.00))
                .article("Test Article")
                .length(1)
                .width(2)
                .height(3)
                .weight(4)
                .build();
    }
}
