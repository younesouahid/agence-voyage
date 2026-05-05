package org.eclipse.model;

import java.math.BigDecimal;
import java.time.Instant;

import org.eclipse.enums.PaymentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

@Entity
public class HotelPayment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@OneToOne
	@JoinColumn(name = "hotel_reservation_id", nullable = false, unique = true)
	@NotNull
	private HotelReservation hotelReservation;

	@Column(nullable = false, precision = 10, scale = 2)
	@NotNull
	@DecimalMin(value = "0.0", inclusive = false)
	private BigDecimal amount;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	@NotNull
	private PaymentStatus status;

	@Column(name = "payment_date", nullable = false)
	private Instant paymentDate;

	@Column(name = "payment_method")
	private String paymentMethod;

	@Column(name = "transaction_id")
	private String transactionId;

	@PrePersist
	protected void onCreate() {
		if (paymentDate == null) {
			paymentDate = Instant.now();
		}
		if (status == null) {
			status = PaymentStatus.PENDING;
		}
	}

	public HotelPayment() {
		super();
	}

	public HotelPayment(HotelReservation hotelReservation, BigDecimal amount, PaymentStatus status) {
		super();
		this.hotelReservation = hotelReservation;
		this.amount = amount;
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public HotelReservation getHotelReservation() {
		return hotelReservation;
	}

	public void setHotelReservation(HotelReservation hotelReservation) {
		this.hotelReservation = hotelReservation;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public PaymentStatus getStatus() {
		return status;
	}

	public void setStatus(PaymentStatus status) {
		this.status = status;
	}

	public Instant getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(Instant paymentDate) {
		this.paymentDate = paymentDate;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	@Override
	public String toString() {
		return "HotelPayment [id=" + id + ", hotelReservation=" + hotelReservation.getId() + ", amount=" + amount
				+ ", status=" + status + ", paymentDate=" + paymentDate + ", paymentMethod=" + paymentMethod
				+ ", transactionId=" + transactionId + "]";
	}
}