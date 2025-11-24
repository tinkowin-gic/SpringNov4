package com.my.test4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.my.test4.model.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item,Long>{
    
}
