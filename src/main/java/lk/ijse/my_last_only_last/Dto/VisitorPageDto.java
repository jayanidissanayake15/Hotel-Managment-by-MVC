package lk.ijse.my_last_only_last.Dto;

import java.time.LocalDateTime;

public class VisitorPageDto {
    private String id;
    private String name;
    private String contact;
    private String nic;
    private String email;
    private String address;
    private LocalDateTime dateCreated;

    public VisitorPageDto() {}

    public VisitorPageDto(String id, String name, String contact, String nic, String email, String address, LocalDateTime dateCreated) {
        this.id = id;
        this.name = name;
        this.contact = contact;
        this.nic = nic;
        this.email = email;
        this.address = address;
        this.dateCreated = dateCreated;
    }

    public VisitorPageDto(String name, String contact, String nic, String email, String address) {
        this.name = name;
        this.contact = contact;
        this.nic = nic;
        this.email = email;
        this.address = address;
        this.dateCreated = LocalDateTime.now();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public String getNic() { return nic; }
    public void setNic(String nic) { this.nic = nic; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
}