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

@Entity
public class CircuitReservation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	@NotNull
	private User user;

	@ManyToOne
	@JoinColumn(name = "circuit_id", nullable = false)
	@NotNull
	private Circuit circuit;

	@Column(name = "reservation_date", nullable = false)
	private Instant reservationDate;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	@NotNull
	private ReservationStatus status;

	@OneToMany(mappedBy = "circuitReservation", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<CircuitTicket> tickets = new ArrayList<>();

	@OneToOne(mappedBy = "circuitReservation", cascade = CascadeType.ALL, orphanRemoval = true)
	private CircuitPayment payment;

	@PrePersist
	protected void onCreate() {
		if (reservationDate == null) {
			reservationDate = Instant.now();
		}
		if (status == null) {
			status = ReservationStatus.CONFIRMED;
		}
	}

	public CircuitReservation() {
		super();
	}

	public CircuitReservation(User user, Circuit circuit) {
		super();
		this.user = user;
		this.circuit = circuit;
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

	public Circuit getCircuit() {
		return circuit;
	}

	public void setCircuit(Circuit circuit) {
		this.circuit = circuit;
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

	public List<CircuitTicket> getTickets() {
		return tickets;
	}

	public void setTickets(List<CircuitTicket> tickets) {
		this.tickets = tickets;
	}

	public CircuitPayment getPayment() {
		return payment;
	}

	public void setPayment(CircuitPayment payment) {
		this.payment = payment;
	}

	@Override
	public String toString() {
		return "CircuitReservation [id=" + id + ", user=" + user + ", circuit=" + circuit + ", reservationDate="
				+ reservationDate + ", status=" + status + "]";
	}


	
}