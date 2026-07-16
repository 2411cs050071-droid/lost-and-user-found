package com.example.Firstproject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Firstproject.entity.FoundItem;

public interface FoundItemRepository extends JpaRepository<FoundItem, Long> {

}
