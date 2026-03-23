package com.libraflow.model;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "member_id", unique = true, nullable = false, length = 20)
    private String memberId;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "email", unique = true, length = 150)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "address", length = 300)
    private String address;

    @Column(name = "membership_type", length = 50)
    private String membershipType;

    @Column(name = "join_date")
    private LocalDate joinDate;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(name = "active")
    private boolean active;

    @OneToMany(mappedBy = "member", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<IssuedBook> issuedBooks = new ArrayList<>();

    // Constructors
    public Member() {
        this.joinDate = LocalDate.now();
        this.expiryDate = LocalDate.now().plusYears(1);
        this.active = true;
        this.membershipType = "Standard";
    }

    public Member(String memberId, String name, String email, String phone, String address) {
        this();
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getMembershipType() { return membershipType; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType; }

    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public List<IssuedBook> getIssuedBooks() { return issuedBooks; }
    public void setIssuedBooks(List<IssuedBook> issuedBooks) { this.issuedBooks = issuedBooks; }

    public int getActiveIssuedCount() {
        return (int) issuedBooks.stream().filter(ib -> !ib.isReturned()).count();
    }

    @Override
    public String toString() {
        return String.format("Member{id='%s', name='%s', email='%s', active=%b}",
                memberId, name, email, active);
    }
}
