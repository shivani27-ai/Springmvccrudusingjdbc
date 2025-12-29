package com.cdac.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cdac.spring.model.Item;
import com.cdac.spring.service.ItemService;

@Controller
@RequestMapping("/item")
public class ItemController {

    @Autowired
    private ItemService service;

    @GetMapping("/list")
    public String getAllItems(Model model) {
        model.addAttribute("itemList", service.getItemList());
        return "item-list";
    }

    @GetMapping("/add")
    public String showAddForm() {
        return "item-form";
    }

    @PostMapping("/save")
    public String saveItem(@ModelAttribute Item item) {
        service.saveItem(item);
        return "redirect:/item/list";
    }

    @GetMapping("/edit/{id}")
    public String editItem(@PathVariable int id, Model model) {
        model.addAttribute("item", service.findItemById(id));
        return "item-edit";
    }

    @PostMapping("/update")
    public String updateItem(@ModelAttribute Item item) {
        service.updateItem(item);
        return "redirect:/item/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteItem(@PathVariable int id) {
        service.delItem(id);
        return "redirect:/item/list";
    }
}
