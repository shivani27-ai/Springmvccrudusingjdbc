package com.cdac.spring.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdac.spring.dao.ItemDAO;
import com.cdac.spring.model.Item;


/*
 * this Annotation works like @component beans register into IOC container means 
 * ApplicationContext .
 * This annotation describe service layer in N-Tier .
 * This layers responsible for calling DAO layer to implements actual business logic.
 */
@Service
public class ItemServiceImpl implements ItemService {
	@Autowired
	private ItemDAO itemDAO;

	@Override
	public ArrayList<Item> getItemList() {
		// TODO Auto-generated method stub
		return itemDAO.getItemList();
	}

	@Override
	public int saveItem(Item item) {
		// TODO Auto-generated method stub
		return itemDAO.saveItem(item);
	}

	@Override
	public Item findItemById(int id) {
		// TODO Auto-generated method stub
		return itemDAO.findItemById(id);
	}

	@Override
	public int updateItem(Item item) {
		// TODO Auto-generated method stub
		return itemDAO.updateItem(item);
	}

	@Override
	public int delItem(int id) {
		// TODO Auto-generated method stub
		return itemDAO.delItem(id);
	}

	/*
	 * autowired with StudentDAOImpl class which finds IoC in during scanning of
	 * packages .
	 */
	

}
