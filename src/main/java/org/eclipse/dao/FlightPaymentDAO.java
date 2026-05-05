package org.eclipse.dao;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.eclipse.enums.PaymentStatus;
import org.eclipse.model.FlightPayment;
import org.eclipse.model.FlightReservation;
import org.eclipse.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

// ========== FlightPaymentDAO ==========
public class FlightPaymentDAO {

	private EntityManagerFactory emf;

	public FlightPaymentDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	public FlightPaymentDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// CREATE
	public FlightPayment save(FlightPayment payment) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			em.persist(payment);
			transaction.commit();
			return payment;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error saving flight payment: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// READ
	public Optional<FlightPayment> findById(Long id) {
		EntityManager em = emf.createEntityManager();
		try {
			FlightPayment payment = em.find(FlightPayment.class, id);
			return Optional.ofNullable(payment);
		} finally {
			em.close();
		}
	}

	public List<FlightPayment> findAll() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fp FROM FlightPayment fp ORDER BY fp.paymentDate DESC", 
					FlightPayment.class)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public Optional<FlightPayment> findByReservation(FlightReservation reservation) {
		EntityManager em = emf.createEntityManager();
		try {
			List<FlightPayment> results = em.createQuery(
					"SELECT fp FROM FlightPayment fp WHERE fp.flightReservation = :reservation", 
					FlightPayment.class)
					.setParameter("reservation", reservation)
					.getResultList();
			return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
		} finally {
			em.close();
		}
	}

	public Optional<FlightPayment> findByReservationId(Long reservationId) {
		EntityManager em = emf.createEntityManager();
		try {
			List<FlightPayment> results = em.createQuery(
					"SELECT fp FROM FlightPayment fp WHERE fp.flightReservation.id = :reservationId", 
					FlightPayment.class)
					.setParameter("reservationId", reservationId)
					.getResultList();
			return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
		} finally {
			em.close();
		}
	}

	public List<FlightPayment> findByStatus(PaymentStatus status) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fp FROM FlightPayment fp WHERE fp.status = :status ORDER BY fp.paymentDate DESC", 
					FlightPayment.class)
					.setParameter("status", status)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightPayment> findByUser(User user) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fp FROM FlightPayment fp WHERE fp.flightReservation.user = :user ORDER BY fp.paymentDate DESC", 
					FlightPayment.class)
					.setParameter("user", user)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightPayment> findByUserId(Long userId) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fp FROM FlightPayment fp WHERE fp.flightReservation.user.id = :userId ORDER BY fp.paymentDate DESC", 
					FlightPayment.class)
					.setParameter("userId", userId)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightPayment> findByDateRange(Instant startDate, Instant endDate) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fp FROM FlightPayment fp WHERE fp.paymentDate BETWEEN :start AND :end ORDER BY fp.paymentDate DESC", 
					FlightPayment.class)
					.setParameter("start", startDate)
					.setParameter("end", endDate)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightPayment> findByAmountRange(BigDecimal minAmount, BigDecimal maxAmount) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fp FROM FlightPayment fp WHERE fp.amount BETWEEN :min AND :max ORDER BY fp.amount DESC", 
					FlightPayment.class)
					.setParameter("min", minAmount)
					.setParameter("max", maxAmount)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public Optional<FlightPayment> findByTransactionId(String transactionId) {
		EntityManager em = emf.createEntityManager();
		try {
			List<FlightPayment> results = em.createQuery(
					"SELECT fp FROM FlightPayment fp WHERE fp.transactionId = :transactionId", 
					FlightPayment.class)
					.setParameter("transactionId", transactionId)
					.getResultList();
			return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
		} finally {
			em.close();
		}
	}

	public List<FlightPayment> findByPaymentMethod(String paymentMethod) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fp FROM FlightPayment fp WHERE fp.paymentMethod = :method ORDER BY fp.paymentDate DESC", 
					FlightPayment.class)
					.setParameter("method", paymentMethod)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public long count() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT COUNT(fp) FROM FlightPayment fp", Long.class)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByStatus(PaymentStatus status) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(fp) FROM FlightPayment fp WHERE fp.status = :status", Long.class)
					.setParameter("status", status)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public BigDecimal getTotalAmountByStatus(PaymentStatus status) {
		EntityManager em = emf.createEntityManager();
		try {
			BigDecimal total = em.createQuery(
					"SELECT SUM(fp.amount) FROM FlightPayment fp WHERE fp.status = :status", BigDecimal.class)
					.setParameter("status", status)
					.getSingleResult();
			return total != null ? total : BigDecimal.ZERO;
		} finally {
			em.close();
		}
	}

	public BigDecimal getTotalAmountByUser(Long userId) {
		EntityManager em = emf.createEntityManager();
		try {
			BigDecimal total = em.createQuery(
					"SELECT SUM(fp.amount) FROM FlightPayment fp WHERE fp.flightReservation.user.id = :userId AND fp.status = :status", 
					BigDecimal.class)
					.setParameter("userId", userId)
					.setParameter("status", PaymentStatus.COMPLETED)
					.getSingleResult();
			return total != null ? total : BigDecimal.ZERO;
		} finally {
			em.close();
		}
	}

	// UPDATE
	public FlightPayment update(FlightPayment payment) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			FlightPayment updated = em.merge(payment);
			transaction.commit();
			return updated;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating flight payment: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	public void updateStatus(Long paymentId, PaymentStatus newStatus) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			FlightPayment payment = em.find(FlightPayment.class, paymentId);
			if (payment != null) {
				payment.setStatus(newStatus);
				em.merge(payment);
			}

			transaction.commit();

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating payment status: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	public void updateTransactionId(Long paymentId, String transactionId) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			FlightPayment payment = em.find(FlightPayment.class, paymentId);
			if (payment != null) {
				payment.setTransactionId(transactionId);
				em.merge(payment);
			}

			transaction.commit();

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating transaction ID: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// DELETE
	public boolean delete(Long id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			FlightPayment payment = em.find(FlightPayment.class, id);
			if (payment != null) {
				em.remove(payment);
				transaction.commit();
				return true;
			}

			transaction.commit();
			return false;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting flight payment: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// UTILITY
	public List<FlightPayment> findPaginated(int pageNumber, int pageSize) {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<FlightPayment> query = em.createQuery(
					"SELECT fp FROM FlightPayment fp ORDER BY fp.paymentDate DESC", FlightPayment.class);
			query.setFirstResult((pageNumber - 1) * pageSize);
			query.setMaxResults(pageSize);
			return query.getResultList();
		} finally {
			em.close();
		}
	}

	public void close() {
		if (emf != null && emf.isOpen()) {
			emf.close();
		}
	}
}
