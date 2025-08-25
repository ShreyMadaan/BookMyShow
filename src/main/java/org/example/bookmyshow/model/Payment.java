package org.example.bookmyshow.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
public class Payment extends BaseModel{
    private Date date;
    private int amount;
    private int referenceNumber;
    @Enumerated
    private PaymentMode mode;
    @Enumerated
    private PaymentStatus status;
    @ManyToOne
    private Booking booking;
}
