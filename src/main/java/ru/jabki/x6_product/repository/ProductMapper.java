package ru.jabki.x6_product.repository;

import org.springframework.stereotype.Component;
import ru.jabki.x6_product.model.Product;
import org.springframework.jdbc.core.RowMapper;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class ProductMapper implements RowMapper<Product> {

    @Override
    public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
        return Product.builder()
                .id(rs.getLong("id"))
                .name(rs.getString("name"))
                .price(BigDecimal.valueOf(rs.getDouble("price")))
                .article(rs.getString("article"))
                .length(rs.getInt("length"))
                .width(rs.getInt("width"))
                .height(rs.getInt("height"))
                .weight(rs.getInt("weight"))
                .build();
    }
}
