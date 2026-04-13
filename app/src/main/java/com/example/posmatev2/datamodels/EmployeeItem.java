package com.example.posmatev2.datamodels;

public class EmployeeItem {
    private int id;
    private String user;
    private String pass;
    private String role;

    public EmployeeItem(int id, String user, String pass, String role) {
        this.id = id;
        this.user = user;
        this.pass = pass;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public String getUser() {
        return user;
    }

    public String getPass() {
        return pass;
    }

    public String getRole() {
        return role;
    }
}
