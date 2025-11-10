package com.esociety.model;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Data
@Document(collection = "users")
public class User {
    @Id
    private String id;

    private String validation = "applied"; // applied | approved | declined
    private boolean isAdmin = false;
    private String username; // email
    private String passwordHash; // placeholder; real auth to be added
    private String societyName;
    private String flatNumber;
    private String firstName;
    private String lastName;
    private Long phoneNumber;
    private List<UserComplaint> complaints = new ArrayList<>();
    private UserPayment lastPayment;
    private Integer makePayment;

    @CreatedDate
    private Instant createdAt;
    @LastModifiedDate
    private Instant updatedAt;
}





