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
@Document(collection = "societies")
public class Society {
    @Id
    private String id;
    private String societyName;
    private SocietyAddress societyAddress;
    private String admin;
    private List<SocietyNotice> noticeboard = new ArrayList<>();
    private SocietyContacts emergencyContacts = new SocietyContacts();
    private SocietyMaintenance maintenanceBill = new SocietyMaintenance();

    @CreatedDate
    private Instant createdAt;
    @LastModifiedDate
    private Instant updatedAt;
}





