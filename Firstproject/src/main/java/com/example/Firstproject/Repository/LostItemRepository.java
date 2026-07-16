package com.example.Firstproject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Firstproject.entity.LostItem;

public interface LostItemRepository extends JpaRepository<LostItem, Long> {

}
