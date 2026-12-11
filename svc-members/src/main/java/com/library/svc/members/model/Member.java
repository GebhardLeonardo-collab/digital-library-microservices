package com.library.svc.members.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "members")
public class Member {
    @Id
    private String id;
    private String name;
    private String email;
    private String memberType;
    private String registrationDate;
    private Integer activeLoans;
}
