package com.cdac.spring.service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.cdac.spring.model.Item;




public interface ItemService {
	public ArrayList<Item> getItemList();
	public int saveItem(Item item);
	public Item findItemById(int id);
	public int updateItem(Item item);
	public int delItem(int id);

}
