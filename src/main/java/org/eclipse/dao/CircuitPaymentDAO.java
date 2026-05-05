package org.eclipse.dao;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.eclipse.enums.PaymentStatus;
import org.eclipse.model.CircuitPayment;
import org.eclipse.model.CircuitReservation;
import org.eclipse.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

// ========== CircuitPaymentDAO ==========
public class CircuitPaymentDAO {

	private EntityManagerFactory emf;

	public CircuitPaymentDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	public CircuitPaymentDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// CREATE
	public CircuitPayment save(CircuitPayment payment) {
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
			throw new RuntimeException("Error saving circuit payment: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// READ
	public Optional<CircuitPayment> findById(Long id) {
		EntityManager em = emf.createEntityManager();
		try {
			CircuitPayment payment = em.find(CircuitPayment.class, id);
			return Optional.ofNullable(payment);
		} finally {
			em.close();
		}
	}

	public List<CircuitPayment> findAll() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cp FROM CircuitPayment cp ORDER BY cp.paymentDate DESC", 
					CircuitPayment.class)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public Optional<CircuitPayment> findByReservation(CircuitReservation reservation) {
		EntityManager em = emf.createEntityManager();
		try {
			List<CircuitPayment> results = em.createQuery(
					"SELECT cp FROM CircuitPayment cp WHERE cp.circuitReservation = :reservation", 
					CircuitPayment.class)
					.setParameter("reservation", reservation)
					.getResultList();
			return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
		} finally {
			em.close();
		}
	}

	public Optional<CircuitPayment> findByReservationId(Long reservationId) {
		EntityManager em = emf.createEntityManager();
		try {
			List<CircuitPayment> results = em.createQuery(
					"SELECT cp FROM CircuitPayment cp WHERE cp.circuitReservation.id = :reservationId", 
					CircuitPayment.class)
					.setParameter("reservationId", reservationId)
					.getResultList();
			return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
		} finally {
			em.close();
		}
	}

	public List<CircuitPayment> findByStatus(PaymentStatus status) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cp FROM CircuitPayment cp WHERE cp.status = :status ORDER BY cp.paymentDate DESC", 
					CircuitPayment.class)
					.setParameter("status", status)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitPayment> findByUser(User user) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cp FROM CircuitPayment cp WHERE cp.circuitReservation.user = :user ORDER BY cp.paymentDate DESC", 
					CircuitPayment.class)
					.setParameter("user", user)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitPayment> findByUserId(Long userId) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cp FROM CircuitPayment cp WHERE cp.circuitReservation.user.id = :userId ORDER BY cp.paymentDate DESC", 
					CircuitPayment.class)
					.setParameter("userId", userId)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitPayment> findByDateRange(Instant startDate, Instant endDate) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cp FROM CircuitPayment cp WHERE cp.paymentDate BETWEEN :start AND :end ORDER BY cp.paymentDate DESC", 
					CircuitPayment.class)
					.setParameter("start", startDate)
					.setParameter("end", endDate)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitPayment> findByAmountRange(BigDecimal minAmount, BigDecimal maxAmount) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cp FROM CircuitPayment cp WHERE cp.amount BETWEEN :min AND :max ORDER BY cp.amount DESC", 
					CircuitPayment.class)
					.setParameter("min", minAmount)
					.setParameter("max", maxAmount)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public Optional<CircuitPayment> findByTransactionId(String transactionId) {
		EntityManager em = emf.createEntityManager();
		try {
			List<CircuitPayment> results = em.createQuery(
					"SELECT cp FROM CircuitPayment cp WHERE cp.transactionId = :transactionId", 
					CircuitPayment.class)
					.setParameter("transactionId", transactionId)
					.getResultList();
			return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
		} finally {
			em.close();
		}
	}

	public List<CircuitPayment> findByPaymentMethod(String paymentMethod) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cp FROM CircuitPayment cp WHERE cp.paymentMethod = :method ORDER BY cp.paymentDate DESC", 
					CircuitPayment.class)
					.setParameter("method", paymentMethod)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public long count() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT COUNT(cp) FROM CircuitPayment cp", Long.class)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByStatus(PaymentStatus status) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(cp) FROM CircuitPayment cp WHERE cp.status = :status", Long.class)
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
					"SELECT SUM(cp.amount) FROM CircuitPayment cp WHERE cp.status = :status", BigDecimal.class)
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
					"SELECT SUM(cp.amount) FROM CircuitPayment cp WHERE cp.circuitReservation.user.id = :userId AND cp.status = :status", 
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
	public CircuitPayment update(CircuitPayment payment) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			CircuitPayment updated = em.merge(payment);
			transaction.commit();
			return updated;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating circuit payment: " + e.getMessage(), e);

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

			CircuitPayment payment = em.find(CircuitPayment.class, paymentId);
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

			CircuitPayment payment = em.find(CircuitPayment.class, paymentId);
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

			CircuitPayment payment = em.find(CircuitPayment.class, id);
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
			throw new RuntimeException("Error deleting circuit payment: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// UTILITY
	public List<CircuitPayment> findPaginated(int pageNumber, int pageSize) {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<CircuitPayment> query = em.createQuery(
					"SELECT cp FROM CircuitPayment cp ORDER BY cp.paymentDate DESC", CircuitPayment.class);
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
