package Model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "Reservation")
public class Reservation implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ReservationID")
    private int reservationId;

    @ManyToOne
    @JoinColumn(name = "CustomerID")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "TableID")
    private Tables table;

    @Column(name = "ReservationTime")
    private LocalDateTime reservationTime;

    public Reservation() {}

    public Reservation(Customer customer, Tables table, LocalDateTime reservationTime) {
        this.customer = customer;
        this.table = table;
        this.reservationTime = reservationTime;
    }

    // Getters & Setters
    public int getReservationId() { return reservationId; }
    public void setReservationId(int reservationId) { this.reservationId = reservationId; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Tables getTable() { return table; }
    public void setTable(Tables table) { this.table = table; }

    public LocalDateTime getReservationTime() { return reservationTime; }
    public void setReservationTime(LocalDateTime reservationTime) { this.reservationTime = reservationTime; }
}
