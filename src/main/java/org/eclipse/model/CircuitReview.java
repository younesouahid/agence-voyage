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
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
public class CircuitReview {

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

	@Column(nullable = false)
	@NotNull
	@Min(1)
	@Max(5)
	private Integer rating;

	@Column(length = 1000)
	private String comment;

	@Column(name = "review_date", nullable = false)
	private Instant reviewDate;

	@PrePersist
	protected void onCreate() {
		if (reviewDate == null) {
			reviewDate = Instant.now();
		}
	}

	public CircuitReview() {
		super();
	}

	public CircuitReview(User user, Circuit circuit, Integer rating, String comment) {
		super();
		this.user = user;
		this.circuit = circuit;
		this.rating = rating;
		this.comment = comment;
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

	public Integer getRating() {
		return rating;
	}

	public void setRating(Integer rating) {
		this.rating = rating;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public Instant getReviewDate() {
		return reviewDate;
	}

	public void setReviewDate(Instant reviewDate) {
		this.reviewDate = reviewDate;
	}

	@Override
	public String toString() {
		return "CircuitReview [id=" + id + ", user=" + user.getEmail() + ", circuit=" + circuit.getName() + ", rating="
				+ rating + ", reviewDate=" + reviewDate + "]";
	}
}