package com.example.Firstproject.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Firstproject.Repository.LostItemRepository;
import com.example.Firstproject.entity.LostItem;

@Service
public class LostItemService {

    @Autowired
    private LostItemRepository lostItemRepo;

    public String addLostItem(LostItem lostItem) {
        lostItemRepo.save(lostItem);
        return "Lost Item Added Successfully";
    }

    public List<LostItem> getAllLostItems() {
        return lostItemRepo.findAll();
    }

    public String deleteLostItem(Long id) {
        lostItemRepo.deleteById(id);
        return "Lost Item Deleted Successfully";
    }
    public String updateLostItem(LostItem lostItem) {
        lostItemRepo.save(lostItem);
        return "Lost Item Updated Successfully";
    }
}