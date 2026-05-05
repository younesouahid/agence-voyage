package org.eclipse.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Hotel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	@NotBlank
	private String name;

	@ManyToOne
	@JoinColumn(name = "destination_id", nullable = false)
	@NotNull
	private Destination destination;

	@Column(name = "price_per_night", nullable = false)
	@NotNull
	@DecimalMin(value = "0.0", inclusive = false)
	private BigDecimal pricePerNight;

	@Column(name = "available_rooms", nullable = false)
	@NotNull
	@Min(0)
	private Integer availableRooms;

	@Column(length = 1000)
	private String description;
	@Column(name = "image_url")
	private String imageUrl;

	public Hotel() {
		super();
	}

	public Hotel(String name, Destination destination, BigDecimal pricePerNight, Integer availableRooms,
			String description, String imageUrl) {
		super();
		this.name = name;
		this.destination = destination;
		this.pricePerNight = pricePerNight;
		this.availableRooms = availableRooms;
		this.description = description;
		this.imageUrl = imageUrl;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Destination getDestination() {
		return destination;
	}

	public void setDestination(Destination destination) {
		this.destination = destination;
	}

	public BigDecimal getPricePerNight() {
		return pricePerNight;
	}

	public void setPricePerNight(BigDecimal pricePerNight) {
		this.pricePerNight = pricePerNight;
	}

	public Integer getAvailableRooms() {
		return availableRooms;
	}

	public void setAvailableRooms(Integer availableRooms) {
		this.availableRooms = availableRooms;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	@Override
	public String toString() {
		return "Hotel [id=" + id + ", name=" + name + ", destination=" + destination.getCity() 
				+ ", pricePerNight=" + pricePerNight + ", availableRooms=" + availableRooms + ", description="
				+ description + "]";
	}

}