package edu.sjsu.cmpe172.starterdemo.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "phone_number", nullable = false)
    private String phoneNumber;

    @Column(name = "email_address", nullable = false)
    private String emailAddress;

    @Column(name = "city", nullable = false)
    private String city;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "appt_date", nullable = false)
    private LocalDate date;

    @Column(name = "appt_time", nullable = false)
    private LocalTime time;

    @Column(name = "duration_minutes", nullable = false)
    private int durationMinutes;

    // JPA requires a no-args constructor
    public Appointment() {}

    public Appointment(String fullName,
                       String phoneNumber,
                       String emailAddress,
                       String city,
                       String description,
                       LocalTime time,
                       LocalDate date,
                       int durationMinutes) {
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
        this.city = city;
        this.description = description;
        this.time = time;
        this.date = date; // IMPORTANT: don't forget this
        this.durationMinutes = durationMinutes;
    }

    public Long getId() { return id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getEmailAddress() { return emailAddress; }
    public void setEmailAddress(String emailAddress) { this.emailAddress = emailAddress; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
}
