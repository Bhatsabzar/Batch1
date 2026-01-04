package com.batch1.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Usage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;

    private int callUsage;
    private int dataUsage;
    private int smsUsage;
}
