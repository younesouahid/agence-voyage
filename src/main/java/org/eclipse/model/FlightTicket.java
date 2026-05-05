package org.eclipse.model;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class FlightTicket {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "flight_reservation_id", nullable = false)
	@NotNull
	private FlightReservation flightReservation;
	
	@Column(name = "first_name", nullable = false)
	@NotBlank
	private String firstName;
	
	@Column(name = "last_name", nullable = false)
	@NotBlank
	private String lastName;
	
	@Column(name = "phone_number")
	private String phoneNumber;
	
	@NotBlank
	@Email
	@Column(nullable = false)
	private String email;
	
	private Instant createdAt;
	
	@PrePersist
	protected void onCreate() {
		createdAt = Instant.now();
	}
	
	public FlightTicket() {
		super();
	}

	public FlightTicket(FlightReservation flightReservation, String firstName, String lastName, 
						String phoneNumber, String email) {
		super();
		this.flightReservation = flightReservation;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phoneNumber = phoneNumber;
		this.email = email;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public FlightReservation getFlightReservation() {
		return flightReservation;
	}

	public void setFlightReservation(FlightReservation flightReservation) {
		this.flightReservation = flightReservation;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}

	@Override
	public String toString() {
		return "FlightTicket [id=" + id + ", flightReservationId=" + 
				(flightReservation != null ? flightReservation.getId() : null) + 
				", firstName=" + firstName + ", lastName=" + lastName + 
				", phoneNumber=" + phoneNumber + ", email=" + email + 
				", createdAt=" + createdAt + "]";
	}
}
