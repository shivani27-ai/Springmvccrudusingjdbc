package com.cdac.spring.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.cdac.spring.model.Item;


/*
 * this Annotation implements DAO Layers means DAO interface
 * implementing actual business logic for any resource .
 */
@Repository
public class ItemDAOImpl implements ItemDAO {
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	@Override
	public ArrayList<Item> getItemList() {
		
		 String sql = "SELECT * FROM item";

		    return (ArrayList<Item>) jdbcTemplate.query(sql, new RowMapper<Item>() {

		        @Override
		        public Item mapRow(ResultSet rs, int rowNum) throws SQLException {

		            Item item = new Item();
		            item.setId(rs.getInt("id"));
		            item.setCategory(rs.getString("category"));
		            item.setName(rs.getString("name"));
		            item.setRate(rs.getInt("rate"));
		            item.setQty(rs.getInt("qty"));
		            return item;
		        }
		    });
	}

	@Override
	public int saveItem(Item item) {
		
		String sql = "INSERT INTO item(category, name, rate, qty) VALUES (?, ?, ?, ?)";

	    return jdbcTemplate.update(
	            sql,
	            item.getCategory(),
	            item.getName(),
	            item.getRate(),
	            item.getQty()
	    );
	}

	
	@Override
	public Item findItemById(int id) {
		
		 String sql = "SELECT * FROM item WHERE id = ?";
		 return jdbcTemplate.queryForObject(
		            sql,
		            new RowMapper<Item>() {
						@Override
						public Item mapRow(ResultSet rs, int rowNum) throws SQLException {
						    Item item = new Item();
						    item.setId(rs.getInt("id"));
						    item.setCategory(rs.getString("category"));
						    item.setName(rs.getString("name"));
						    item.setRate(rs.getInt("rate"));
						    item.setQty(rs.getInt("qty"));
						    return item;
						}
					},
		          id
		    );
		 
	}

	@Override
	public int updateItem(Item item) {
		 String sql = "UPDATE item SET category=?, name=?, rate=?, qty=? WHERE id=?";
		
		 return jdbcTemplate.update(
		            sql,
		            item.getCategory(),
		            item.getName(),
		            item.getRate(),
		            item.getQty(),
		            item.getId()
		    );
	}

	@Override
	public int delItem(int id) {
		 String sql = "DELETE FROM item WHERE id = ?";
		 return jdbcTemplate.update(sql, id);
	}

}
