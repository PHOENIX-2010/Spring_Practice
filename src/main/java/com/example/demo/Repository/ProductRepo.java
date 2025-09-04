package com.example.demo.Repository;

import com.example.demo.Entity.Product;
import com.example.demo.SqlConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ProductRepo {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public List<Product> getAllProducts() {
        RowMapper<Product> rowMapper = new RowMapper() {

            @Override
            public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
                Product product = new Product();
                product.setProductId(rs.getInt("product_id"));
                product.setProductName(rs.getString("product_name"));
                product.setProductDesc(rs.getString("product_desc"));
                return product;
            }
        };
        List<Product> products = jdbcTemplate.query(SqlConstants.FETCH_PRODUCT, rowMapper);
            return products;
    }
    public List<Product> getAllProductsWithBeanPropertyRM(){
        List<Product> products = jdbcTemplate.query(SqlConstants.FETCH_PRODUCT, new BeanPropertyRowMapper<>(Product.class));
        return products;
    }

}

