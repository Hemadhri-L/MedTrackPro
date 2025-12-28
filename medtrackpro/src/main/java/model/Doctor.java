package model;

public class Doctor {
    private int id;
    private String username;
    private String password;

    public Doctor(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    public Doctor(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
}
