package com.esociety.model;

import lombok.Data;

@Data
public class UserComplaint {
    private String date; // store as string like original
    private String category;
    private String type;
    private String description;
    private String status; // open | close
}





