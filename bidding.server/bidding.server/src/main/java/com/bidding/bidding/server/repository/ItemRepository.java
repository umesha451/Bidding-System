package com.bidding.bidding.server.repository;

import com.bidding.bidding.server.model.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ItemRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Item> getAllItems() {

        String sql = "SELECT * FROM items";

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Item(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getDouble("price"),
                        rs.getString("image_url")
                ));
    }
    public int createItem(Item item) {

        String sql = """
                INSERT INTO items(title, description, price, image_url)
                VALUES (?, ?, ?, ?)
                """;

        return jdbcTemplate.update(
                sql,
                item.getTitle(),
                item.getDescription(),
                item.getPrice(),
                item.getImageUrl()
        );
    }

    public Item getItemById(Long id){
        String sql = "SELECT * FROM items WHERE id = ?";

        return jdbcTemplate.queryForObject(
                sql,
                new Object[]{id},
                (rs, rowNum) ->
                        new Item(
                                rs.getLong("id"),
                                rs.getString("title"),
                                rs.getString("description"),
                                rs.getDouble("price"),
                                rs.getString("image_url")
                        )
        );
    }

    public int updateItem(Long id, Item item){
        String sql = """
                UPDATE items
                SET title = ?,
                    description = ?,
                    price = ?,
                    image_url = ?,
                WHERE id = ?    
                """;

        return jdbcTemplate.update(
                sql,
                item.getTitle(),
                item.getDescription(),
                item.getPrice(),
                item.getImageUrl(),
                id
        );
    }

    public int deleteItem(Long id){
        String sql = """
                DELETE FROM items
                WHERE id = ?
                """;

        return jdbcTemplate.update(sql, id);
    }


}