package org.eclipse.dao;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.eclipse.enums.PaymentStatus;
import org.eclipse.model.HotelPayment;
import org.eclipse.model.HotelReservation;
import org.eclipse.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

// ========== HotelPaymentDAO ==========
public class HotelPaymentDAO {

	private EntityManagerFactory emf;

	public HotelPaymentDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	public HotelPaymentDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// CREATE
	public HotelPayment save(HotelPayment payment) {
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
			throw new RuntimeException("Error saving hotel payment: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// READ
	public Optional<HotelPayment> findById(Long id) {
		EntityManager em = emf.createEntityManager();
		try {
			HotelPayment payment = em.find(HotelPayment.class, id);
			return Optional.ofNullable(payment);
		} finally {
			em.close();
		}
	}

	public List<HotelPayment> findAll() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hp FROM HotelPayment hp ORDER BY hp.paymentDate DESC", 
					HotelPayment.class)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public Optional<HotelPayment> findByReservation(HotelReservation reservation) {
		EntityManager em = emf.createEntityManager();
		try {
			List<HotelPayment> results = em.createQuery(
					"SELECT hp FROM HotelPayment hp WHERE hp.hotelReservation = :reservation", 
					HotelPayment.class)
					.setParameter("reservation", reservation)
					.getResultList();
			return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
		} finally {
			em.close();
		}
	}

	public Optional<HotelPayment> findByReservationId(Long reservationId) {
		EntityManager em = emf.createEntityManager();
		try {
			List<HotelPayment> results = em.createQuery(
					"SELECT hp FROM HotelPayment hp WHERE hp.hotelReservation.id = :reservationId", 
					HotelPayment.class)
					.setParameter("reservationId", reservationId)
					.getResultList();
			return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
		} finally {
			em.close();
		}
	}

	public List<HotelPayment> findByStatus(PaymentStatus status) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hp FROM HotelPayment hp WHERE hp.status = :status ORDER BY hp.paymentDate DESC", 
					HotelPayment.class)
					.setParameter("status", status)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelPayment> findByUser(User user) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hp FROM HotelPayment hp WHERE hp.hotelReservation.user = :user ORDER BY hp.paymentDate DESC", 
					HotelPayment.class)
					.setParameter("user", user)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelPayment> findByUserId(Long userId) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hp FROM HotelPayment hp WHERE hp.hotelReservation.user.id = :userId ORDER BY hp.paymentDate DESC", 
					HotelPayment.class)
					.setParameter("userId", userId)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelPayment> findByDateRange(Instant startDate, Instant endDate) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hp FROM HotelPayment hp WHERE hp.paymentDate BETWEEN :start AND :end ORDER BY hp.paymentDate DESC", 
					HotelPayment.class)
					.setParameter("start", startDate)
					.setParameter("end", endDate)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelPayment> findByAmountRange(BigDecimal minAmount, BigDecimal maxAmount) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hp FROM HotelPayment hp WHERE hp.amount BETWEEN :min AND :max ORDER BY hp.amount DESC", 
					HotelPayment.class)
					.setParameter("min", minAmount)
					.setParameter("max", maxAmount)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public Optional<HotelPayment> findByTransactionId(String transactionId) {
		EntityManager em = emf.createEntityManager();
		try {
			List<HotelPayment> results = em.createQuery(
					"SELECT hp FROM HotelPayment hp WHERE hp.transactionId = :transactionId", 
					HotelPayment.class)
					.setParameter("transactionId", transactionId)
					.getResultList();
			return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
		} finally {
			em.close();
		}
	}

	public List<HotelPayment> findByPaymentMethod(String paymentMethod) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hp FROM HotelPayment hp WHERE hp.paymentMethod = :method ORDER BY hp.paymentDate DESC", 
					HotelPayment.class)
					.setParameter("method", paymentMethod)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public long count() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT COUNT(hp) FROM HotelPayment hp", Long.class)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByStatus(PaymentStatus status) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(hp) FROM HotelPayment hp WHERE hp.status = :status", Long.class)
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
					"SELECT SUM(hp.amount) FROM HotelPayment hp WHERE hp.status = :status", BigDecimal.class)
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
					"SELECT SUM(hp.amount) FROM HotelPayment hp WHERE hp.hotelReservation.user.id = :userId AND hp.status = :status", 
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
	public HotelPayment update(HotelPayment payment) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			HotelPayment updated = em.merge(payment);
			transaction.commit();
			return updated;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating hotel payment: " + e.getMessage(), e);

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

			HotelPayment payment = em.find(HotelPayment.class, paymentId);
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

			HotelPayment payment = em.find(HotelPayment.class, paymentId);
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

			HotelPayment payment = em.find(HotelPayment.class, id);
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
			throw new RuntimeException("Error deleting hotel payment: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// UTILITY
	public List<HotelPayment> findPaginated(int pageNumber, int pageSize) {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<HotelPayment> query = em.createQuery(
					"SELECT hp FROM HotelPayment hp ORDER BY hp.paymentDate DESC", HotelPayment.class);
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
