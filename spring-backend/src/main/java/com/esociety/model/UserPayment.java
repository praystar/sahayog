package com.esociety.model;

import lombok.Data;

import java.time.Instant;

@Data
public class UserPayment {
    private Instant date;
    private Integer amount;
    private String invoice;
}





