package com.cdac.spring.dao;

import java.util.ArrayList;

import org.springframework.stereotype.Repository;

import com.cdac.spring.model.Item;

public interface ItemDAO {
	
	public ArrayList<Item> getItemList();
	public int saveItem(Item item);
	public Item findItemById(int id);
	public int updateItem(Item item);
	public int delItem(int id);

}
