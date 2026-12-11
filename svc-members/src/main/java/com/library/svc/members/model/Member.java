package com.library.svc.members.model;

import java.io.Serializable;

public class Member implements Serializable {

    private String id;
    private String name;
    private String email;
    private String memberType;
    private String registrationDate;
    private Integer activeLoans;

    public Member() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMemberType() { return memberType; }
    public void setMemberType(String memberType) { this.memberType = memberType; }

    public String getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(String registrationDate) { this.registrationDate = registrationDate; }

    public Integer getActiveLoans() { return activeLoans; }
    public void setActiveLoans(Integer activeLoans) { this.activeLoans = activeLoans; }
}