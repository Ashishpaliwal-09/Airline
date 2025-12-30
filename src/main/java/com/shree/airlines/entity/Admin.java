package com.shree.airlines.entity;
import java.io.Serializable;

import java.util.List;
import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "admins")
public class Admin implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long adminId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    @JsonIgnore
    private String password;

    @ManyToOne
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    @OneToMany(mappedBy = "admin", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Flight> flightsManaged;

    @OneToMany(mappedBy = "admin",fetch = FetchType.LAZY)
    private List<CharterRequest> charterRequestsManaged;

    public Admin() {}

    public Admin(String name, String email, String password, Role role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Getters and Setters
    public Long getAdminId() {
        return adminId;
    }

    public void setAdminId(Long adminId) {
        this.adminId = adminId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public List<Flight> getFlightsManaged() {
        return flightsManaged;
    }

    public void setFlightsManaged(List<Flight> flightsManaged) {
        this.flightsManaged = flightsManaged;
    }

    public List<CharterRequest> getCharterRequestsManaged() {
        return charterRequestsManaged;
    }

    public void setCharterRequestsManaged(List<CharterRequest> charterRequestsManaged) {
        this.charterRequestsManaged = charterRequestsManaged;
    }
}
