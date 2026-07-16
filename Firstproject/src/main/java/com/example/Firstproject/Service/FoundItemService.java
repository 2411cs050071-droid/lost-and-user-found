package com.example.Firstproject.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Firstproject.Repository.FoundItemRepository;
import com.example.Firstproject.entity.FoundItem;

@Service
public class FoundItemService {

    @Autowired
    private FoundItemRepository foundItemRepo;

    public String addFoundItem(FoundItem foundItem) {
        foundItemRepo.save(foundItem);
        return "Found Item Added Successfully";
    }

    public List<FoundItem> getAllFoundItems() {
        return foundItemRepo.findAll();
    }

    public String deleteFoundItem(Long id) {
        foundItemRepo.deleteById(id);
        return "Found Item Deleted Successfully";
    }
    public String updateFoundItem(FoundItem foundItem) {
        foundItemRepo.save(foundItem);
        return "Found Item Updated Successfully";
    }
}