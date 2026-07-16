package com.example.Firstproject.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;

import com.example.Firstproject.Service.LostItemService;
import com.example.Firstproject.entity.LostItem;

@RestController
public class LostItemController {

    @Autowired
    private LostItemService lostItemService;

    @PostMapping("/lost")
    public String addLostItem(@RequestBody LostItem lostItem) {
        lostItemService.addLostItem(lostItem);
        return "Lost Item Added Successfully";
    }

    @GetMapping("/lost")
    public List<LostItem> getAllLostItems() {
        return lostItemService.getAllLostItems();
    }

    @DeleteMapping("/lost/{id}")
    public String deleteLostItem(@PathVariable Long id) {
        return lostItemService.deleteLostItem(id);
    }
    @PutMapping("/lost")
    public String updateLostItem(@RequestBody LostItem lostItem) {
        return lostItemService.updateLostItem(lostItem);
    }
    
}