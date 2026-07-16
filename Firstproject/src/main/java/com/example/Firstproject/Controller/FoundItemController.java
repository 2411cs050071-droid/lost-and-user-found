package com.example.Firstproject.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Firstproject.Service.FoundItemService;
import com.example.Firstproject.entity.FoundItem;

@RestController
public class FoundItemController {

    @Autowired
    private FoundItemService foundItemService;

    @PostMapping("/found")
    public String addFoundItem(@RequestBody FoundItem foundItem) {
        foundItemService.addFoundItem(foundItem);
        return "Found Item Added Successfully";
    }

    @GetMapping("/found")
    public List<FoundItem> getAllFoundItems() {
        return foundItemService.getAllFoundItems();
    }

    @DeleteMapping("/found/{id}")
    public String deleteFoundItem(@PathVariable Long id) {
        return foundItemService.deleteFoundItem(id);
    }
    @PutMapping("/found")
    public String updateFoundItem(@RequestBody FoundItem foundItem) {
        return foundItemService.updateFoundItem(foundItem);
    }
}