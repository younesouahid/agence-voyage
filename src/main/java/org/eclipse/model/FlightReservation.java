package org.eclipse.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.enums.ReservationStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

// ========== FlightReservation.java ==========
@Entity
public class FlightReservation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	@NotNull
	private User user;

	@ManyToOne
	@JoinColumn(name = "flight_id", nullable = false)
	@NotNull
	private Flight flight;

	@Column(name = "reservation_date", nullable = false)
	private Instant reservationDate;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	@NotNull
	private ReservationStatus status;

	@OneToMany(mappedBy = "flightReservation", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<FlightTicket> tickets = new ArrayList<>();

	@OneToOne(mappedBy = "flightReservation", cascade = CascadeType.ALL, orphanRemoval = true)
	private FlightPayment payment;


	@PrePersist
	protected void onCreate() {
		if (reservationDate == null) {
			reservationDate = Instant.now();
		}
		if (status == null) {
			status = ReservationStatus.CONFIRMED;
		}
	}

	public FlightReservation() {
		super();
	}

	public FlightReservation(User user, Flight flight) {
		super();
		this.user = user;
		this.flight = flight;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Flight getFlight() {
		return flight;
	}

	public void setFlight(Flight flight) {
		this.flight = flight;
	}

	public Instant getReservationDate() {
		return reservationDate;
	}

	public void setReservationDate(Instant reservationDate) {
		this.reservationDate = reservationDate;
	}

	public ReservationStatus getStatus() {
		return status;
	}

	public void setStatus(ReservationStatus status) {
		this.status = status;
	}

	public List<FlightTicket> getTickets() {
		return tickets;
	}

	public void setTickets(List<FlightTicket> tickets) {
		this.tickets = tickets;
	}

	public FlightPayment getPayment() {
		return payment;
	}

	public void setPayment(FlightPayment payment) {
		this.payment = payment;
	}

	@Override
	public String toString() {
		return "FlightReservation [id=" + id + ", user=" + user + ", flight=" + flight + ", reservationDate="
				+ reservationDate + ", status=" + status + "]";
	}


	
}