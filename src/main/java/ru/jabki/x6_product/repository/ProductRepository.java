package ru.jabki.x6_product.repository;

import lombok.AllArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.jabki.x6_product.exception.BadRequestException;
import ru.jabki.x6_product.model.Product;

import java.util.*;

@Repository
@AllArgsConstructor
public class ProductRepository {

    private static final String INSERT = """
            INSERT INTO x6_product.product (article, name, price, length, width, height, weight)
            VALUES (:article, :name, :price, :length, :width, :height, :weight)
            RETURNING *;
            """;

    private static final String UPDATE = """
            UPDATE x6_product.product
            SET article = :article, name = :name, price = :price, length = :length, width = :width, height = :height, weight = :weight
            WHERE id = :id
            RETURNING *;
            """;

    private static final String GET_BY_ID = """
            SELECT *
            FROM x6_product.product
            WHERE id = :id
            """;

    private static final String GET_BY_IDS = """
            SELECT *
            FROM x6_product.product
            WHERE id IN (:ids)
            """;

    private final ProductMapper productMapper;
    private final NamedParameterJdbcTemplate jdbcTemplate;

    public Product insert(final Product product) {
        try {
            return jdbcTemplate.queryForObject(INSERT, productToSql(product), productMapper);
        } catch (DataAccessException e) {
            if (e.getMessage().contains("\"product_article_key\"")) {
                throw new BadRequestException(String.format("Продукт с артикулом '%s' уже существует", product.getArticle()));
            }

            throw e;
        }
    }

    public Product update(final Product product) {
        try {
            return jdbcTemplate.queryForObject(UPDATE, productToSql(product), productMapper);
        } catch (DataAccessException e) {
            if (e.getMessage().contains("\"product_article_key\"")) {
                throw new BadRequestException(String.format("Продукт с артикулом '%s' уже существует", product.getArticle()));
            }

            throw e;
        }
    }

    public Product getById(final Long id) {
        try {
            return jdbcTemplate.queryForObject(GET_BY_ID, new MapSqlParameterSource("id", id), productMapper);
        } catch (DataAccessException e) {
            throw new BadRequestException(String.format("Продукт с id %s не найден", id));
        }
    }

    public HashMap<Long, Boolean> exist(Set<Long> ids) {
        if (ids == null) {
            return null;
        }

        HashMap<Long, Boolean> idsExist = new HashMap<>();
        List<Long> productIds = jdbcTemplate.query(GET_BY_IDS, new MapSqlParameterSource("ids", ids), productMapper).stream().map(Product::getId).toList();
        for (Long id : ids) {
            idsExist.put(id, productIds.contains(id));
        }

        return idsExist;
    }

    public MapSqlParameterSource productToSql(final Product product) {
        final MapSqlParameterSource params = new MapSqlParameterSource();

        params.addValue("id", product.getId());
        params.addValue("article", product.getArticle());
        params.addValue("name", product.getName());
        params.addValue("price", product.getPrice());
        params.addValue("length", product.getLength());
        params.addValue("width", product.getWidth());
        params.addValue("height", product.getHeight());
        params.addValue("weight", product.getWeight());

        return params;
    }
}
