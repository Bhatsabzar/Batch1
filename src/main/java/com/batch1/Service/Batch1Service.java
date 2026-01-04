package com.batch1.Service;


import com.batch1.Entity.Usage;
import com.batch1.Repository.Batch1Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Batch1Service {

    @Autowired
    Batch1Repository repository;

    public List<Usage>getAll(){
        return repository.findAll();
    }
}
