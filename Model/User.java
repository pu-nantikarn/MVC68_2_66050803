package Model;

public class User {
    //รหัสผู้ใช้, ชื่อ, บทบาท
    private String id;
    private String name;
    private String role; // "User" or "Auditor"

    public User(String id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }
    // Getters
    public String getUserId() { return id; }
    public String getName() { return name; }
    public String getRole() { return role; }
}
