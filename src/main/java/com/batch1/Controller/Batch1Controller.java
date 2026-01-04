package com.batch1.Controller;

import com.batch1.Entity.Usage;
import com.batch1.Service.Batch1Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/batch1")
public class Batch1Controller {

    @Autowired
    Batch1Service service;


    @GetMapping("/get")
    public List<Usage> getAll(){
        return service.getAll();
    }
}
