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
public class HotelReservation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	@NotNull
	private User user;

	@ManyToOne
	@JoinColumn(name = "hotel_id", nullable = false)
	@NotNull
	private Hotel hotel;

	@Column(name = "reservation_date", nullable = false)
	private Instant reservationDate;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	@NotNull
	private ReservationStatus status;

	@Column(name = "check_in_date", nullable = false)
	@NotNull
	private LocalDate checkInDate;

	@Column(name = "check_out_date", nullable = false)
	@NotNull
	private LocalDate checkOutDate;

	@OneToMany(mappedBy = "hotelReservation", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<HotelTicket> tickets = new ArrayList<>();

	@OneToOne(mappedBy = "hotelReservation", cascade = CascadeType.ALL, orphanRemoval = true)
	private HotelPayment payment;

	@PrePersist
	protected void onCreate() {
		if (reservationDate == null) {
			reservationDate = Instant.now();
		}
		if (status == null) {
			status = ReservationStatus.CONFIRMED;
		}
	}

	public HotelReservation() {
		super();
	}

	public HotelReservation(User user, Hotel hotel,  LocalDate checkInDate,
			LocalDate checkOutDate) {
		super();
		this.user = user;
		this.hotel = hotel;
		this.checkInDate = checkInDate;
		this.checkOutDate = checkOutDate;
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

	public Hotel getHotel() {
		return hotel;
	}

	public void setHotel(Hotel hotel) {
		this.hotel = hotel;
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

	public LocalDate getCheckInDate() {
		return checkInDate;
	}

	public void setCheckInDate(LocalDate checkInDate) {
		this.checkInDate = checkInDate;
	}

	public LocalDate getCheckOutDate() {
		return checkOutDate;
	}

	public void setCheckOutDate(LocalDate checkOutDate) {
		this.checkOutDate = checkOutDate;
	}

	public List<HotelTicket> getTickets() {
		return tickets;
	}

	public void setTickets(List<HotelTicket> tickets) {
		this.tickets = tickets;
	}

	public HotelPayment getPayment() {
		return payment;
	}

	public void setPayment(HotelPayment payment) {
		this.payment = payment;
	}

	@Override
	public String toString() {
		return "HotelReservation [id=" + id + ", user=" + user + ", hotel=" + hotel + ", reservationDate="
				+ reservationDate + ", status=" + status + ", checkInDate=" + checkInDate + ", checkOutDate="
				+ checkOutDate + "]";
	}

	
}