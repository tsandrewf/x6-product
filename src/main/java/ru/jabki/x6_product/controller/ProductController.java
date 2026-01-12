package ru.jabki.x6_product.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.jabki.x6_product.model.Product;
import ru.jabki.x6_product.service.ProductService;

import java.util.HashMap;
import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
@Tag(name = "Продукты")
public class ProductController {

    public final ProductService productService;

    @PostMapping
    @Operation(summary = "Создать продукт")
    public Product create(@RequestBody final Product product) {
        return productService.create(product);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить продукт по id")
    public Product getById(@PathVariable("id") Long id) {
        return productService.getById(id);
    }

    @PostMapping("exist/{id}")
    @Operation(summary = "Проверить существуют ли продукты по списку id")
    public HashMap<Long, Boolean> exist(@PathVariable("id") Set<Long> ids) {
        return productService.exist(ids);
    }

    @PatchMapping
    @Operation(summary = "Обновление продукта")
    public Product update(@RequestBody final Product product) {
        return productService.update(product);
    }
}
