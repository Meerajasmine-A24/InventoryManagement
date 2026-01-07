package com.inventory.model;

public class Staff {
    private int id;
    private String username;
    private String password;
    private String category;

    public Staff() {}

    public Staff(int id, String username, String password, String category) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.category = category;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
