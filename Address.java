package com.tut;

import java.util.Date;

import javax.persistence.*;

@Entity
@Table(name = "student_address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_id")
    private int addessId;

    @Column(length = 50, name = "street")
    private String street;

    @Column(length = 100, name = "city")
    private String city;

    @Column(name = "is_open")
    private boolean open;

    @Transient
    private double x;

    @Column(name = "added_date")
    @Temporal(TemporalType.DATE)
    private Date addedDate;

    @Lob
    private byte[] image;

    public Address() {}

    public Address(int addessId, String street, String city,
                   boolean open, double x, Date addedDate, byte[] image) {
        this.addessId = addessId;
        this.street = street;
        this.city = city;
        this.open = open;
        this.x = x;
        this.addedDate = addedDate;
        this.image = image;
    }

    public int getAddessId() {
        return addessId;
    }

    public void setAddessId(int addessId) {
        this.addessId = addessId;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public Date getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(Date addedDate) {
        this.addedDate = addedDate;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }
}
