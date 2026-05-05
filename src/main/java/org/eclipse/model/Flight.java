package org.eclipse.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
public class Flight {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "departure_destination_id", nullable = false)
	@NotNull
	private Destination departureDestination;

	@ManyToOne
	@JoinColumn(name = "arrival_destination_id", nullable = false)
	@NotNull
	private Destination arrivalDestination;

	@Column(name = "departure_date", nullable = false)
	@NotNull
	private LocalDateTime departureDate;

	@Column(name = "return_date")
	private LocalDateTime returnDate;

	@Column(nullable = false)
	@NotNull
	@DecimalMin(value = "0.0", inclusive = false)
	private BigDecimal price;

	@Column(name = "available_seats", nullable = false)
	@NotNull
	@Min(0)
	private Integer availableSeats;
	@Column(name = "image_url")
	private String imageUrl;

	public Flight() {
		super();
	}

	public Flight(Destination departureDestination, Destination arrivalDestination, LocalDateTime departureDate,
			LocalDateTime returnDate, BigDecimal price, Integer availableSeats, String imageUrl) {
		super();
		this.departureDestination = departureDestination;
		this.arrivalDestination = arrivalDestination;
		this.departureDate = departureDate;
		this.returnDate = returnDate;
		this.price = price;
		this.availableSeats = availableSeats;
		this.imageUrl = imageUrl;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Destination getDepartureDestination() {
		return departureDestination;
	}

	public void setDepartureDestination(Destination departureDestination) {
		this.departureDestination = departureDestination;
	}

	public Destination getArrivalDestination() {
		return arrivalDestination;
	}

	public void setArrivalDestination(Destination arrivalDestination) {
		this.arrivalDestination = arrivalDestination;
	}

	public LocalDateTime getDepartureDate() {
		return departureDate;
	}

	public void setDepartureDate(LocalDateTime departureDate) {
		this.departureDate = departureDate;
	}

	public LocalDateTime getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(LocalDateTime returnDate) {
		this.returnDate = returnDate;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Integer getAvailableSeats() {
		return availableSeats;
	}

	public void setAvailableSeats(Integer availableSeats) {
		this.availableSeats = availableSeats;
	}
	
	

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	@Override
	public String toString() {
		return "Flight [id=" + id + ", departureDestination=" + departureDestination.getCity() 
				+ ", arrivalDestination=" + arrivalDestination.getCity() + ", departureDate=" + departureDate
				+ ", returnDate=" + returnDate + ", price=" + price + ", availableSeats=" + availableSeats + "]";
	}

}
