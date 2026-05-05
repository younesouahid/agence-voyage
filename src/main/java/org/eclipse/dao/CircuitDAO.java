package org.eclipse.dao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.eclipse.model.Circuit;
import org.eclipse.model.Destination;
import org.eclipse.model.Flight;
import org.eclipse.model.Hotel;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;


public class CircuitDAO {

	private EntityManagerFactory emf;

	public CircuitDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	public CircuitDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// CREATE
	public Circuit save(Circuit circuit) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			em.persist(circuit);
			transaction.commit();
			return circuit;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error saving circuit: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// READ
	public Optional<Circuit> findById(Long id) {
		EntityManager em = emf.createEntityManager();
		try {
			Circuit circuit = em.find(Circuit.class, id);
			
			return Optional.ofNullable(circuit);
		} finally {
			em.close();
		}
	}

	public List<Circuit> findAll() {
		EntityManager em = emf.createEntityManager();
		try {
			List<Circuit> circuits = em.createQuery(
					"SELECT c FROM Circuit c", 
					Circuit.class)
					.getResultList();
			return circuits;
		} finally {
			em.close();
		}
	}

	public List<Circuit> findByName(String name) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT c FROM Circuit c WHERE LOWER(c.name) LIKE LOWER(:name)", 
					Circuit.class)
					.setParameter("name", "%" + name + "%")
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Circuit> findByDuration(int minDays, int maxDays) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT c FROM Circuit c WHERE c.duration BETWEEN :min AND :max ORDER BY c.duration", 
					Circuit.class)
					.setParameter("min", minDays)
					.setParameter("max", maxDays)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Circuit> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT c FROM Circuit c WHERE c.price BETWEEN :min AND :max ORDER BY c.price", 
					Circuit.class)
					.setParameter("min", minPrice)
					.setParameter("max", maxPrice)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Circuit> findByDestination(Destination destination) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT DISTINCT c FROM Circuit c JOIN c.destinations d WHERE d = :dest", 
					Circuit.class)
					.setParameter("dest", destination)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Circuit> findByStartDateRange(LocalDate startDate, LocalDate endDate) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT c FROM Circuit c WHERE c.startDate BETWEEN :start AND :end ORDER BY c.startDate", 
					Circuit.class)
					.setParameter("start", startDate)
					.setParameter("end", endDate)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Circuit> search(String keyword) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT c FROM Circuit c WHERE LOWER(c.name) LIKE LOWER(:keyword) OR LOWER(c.description) LIKE LOWER(:keyword)", 
					Circuit.class)
					.setParameter("keyword", "%" + keyword + "%")
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Circuit> findByCountry(String country) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT c FROM Circuit c WHERE LOWER(c.country) LIKE LOWER(:country) ORDER BY c.startDate", 
					Circuit.class)
					.setParameter("country", "%" + country + "%")
					.getResultList();
		} finally {
			em.close();
		}
	}

	public long count() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT COUNT(c) FROM Circuit c", Long.class)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	// UPDATE
	public Circuit update(Circuit circuit) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			Circuit updated = em.merge(circuit);
			transaction.commit();
			return updated;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating circuit: " + e.getMessage(), e);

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

			Circuit circuit = em.find(Circuit.class, id);
			if (circuit != null) {
				em.remove(circuit);
				transaction.commit();
				return true;
			}

			transaction.commit();
			return false;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting circuit: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// UTILITY
	public List<Circuit> findPaginated(int pageNumber, int pageSize) {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<Circuit> query = em.createQuery(
					"SELECT c FROM Circuit c ORDER BY c.startDate", Circuit.class);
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