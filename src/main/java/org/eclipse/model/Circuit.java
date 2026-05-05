package org.eclipse.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Circuit {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	@NotBlank
	private String country;

	@Column(nullable = false)
	@NotBlank
	private String name;

	@Column(length = 2000)
	private String description;

	@Column(nullable = false)
	@NotNull
	@Min(1)
	private Integer duration; // in days
	
	@Column(name = "start_date", nullable = false)
    @NotNull
    private LocalDate startDate;

	@Column(nullable = false)
	@NotNull
	@DecimalMin(value = "0.0", inclusive = false)
	private BigDecimal price;
	@Column(name = "image_url")
	private String imageUrl;

	public Circuit() {
		super();
	}

	public Circuit(String name, String description, Integer duration, BigDecimal price, LocalDate startDate, String imageUrl, String country) {
		super();
		this.name = name;
		this.description = description;
		this.duration = duration;
		this.price = price;
		this.startDate = startDate;
		this.imageUrl = imageUrl;
		this.country = country;
	}
	
	public LocalDate getStartDate() {
		return startDate;
	}
	
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getDuration() {
		return duration;
	}

	public void setDuration(Integer duration) {
		this.duration = duration;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	
	public String getCountry() {
		return country;
	}
	
	public void setCountry(String country) {
		this.country = country;
	}

	@Override
	public String toString() {
		return "Circuit [id=" + id + ", country=" + country + ", name=" + name + ", description=" + description
				+ ", duration=" + duration + ", startDate=" + startDate + ", price=" + price + ", imageUrl=" + imageUrl
				+ "]";
	}

	

}