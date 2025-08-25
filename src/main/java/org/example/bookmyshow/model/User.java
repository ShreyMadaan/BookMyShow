package org.example.bookmyshow.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
public class User extends BaseModel{
    private String userName;
    private String email;
    private List<Booking> bookings;
}
