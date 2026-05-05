package org.eclipse.dao;

import java.util.List;
import java.util.Optional;

import org.eclipse.model.Destination;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class DestinationDAO {

	private EntityManagerFactory emf;

	// Constructor
	public DestinationDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	// Constructor with custom persistence unit
	public DestinationDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// ========== CREATE ==========

	/**
	 * Save a new destination to the database
	 */
	public Destination save(Destination destination) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			em.persist(destination);

			transaction.commit();
			return destination;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error saving destination: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// ========== READ ==========

	/**
	 * Find destination by ID
	 */
	public Optional<Destination> findById(Long id) {
		EntityManager em = emf.createEntityManager();

		try {
			Destination destination = em.find(Destination.class, id);
			return Optional.ofNullable(destination);

		} finally {
			em.close();
		}
	}

	/**
	 * Find destination by country and city (unique constraint)
	 */
	public Optional<Destination> findByCountryAndCity(String country, String city) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<Destination> query = em.createQuery(
					"SELECT d FROM Destination d WHERE d.country = :country AND d.city = :city", 
					Destination.class);
			query.setParameter("country", country);
			query.setParameter("city", city);

			Destination destination = query.getSingleResult();
			return Optional.of(destination);

		} catch (NoResultException e) {
			return Optional.empty();

		} finally {
			em.close();
		}
	}

	/**
	 * Find all destinations
	 */
	public List<Destination> findAll() {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<Destination> query = em.createQuery(
					"SELECT d FROM Destination d ORDER BY d.country, d.city", 
					Destination.class);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Find destinations by country
	 */
	public List<Destination> findByCountry(String country) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<Destination> query = em.createQuery(
					"SELECT d FROM Destination d WHERE d.country = :country ORDER BY d.city", 
					Destination.class);
			query.setParameter("country", country);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Find destinations by city
	 */
	public List<Destination> findByCity(String city) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<Destination> query = em.createQuery(
					"SELECT d FROM Destination d WHERE d.city = :city ORDER BY d.country", 
					Destination.class);
			query.setParameter("city", city);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Search destinations by keyword (in country, city, or description)
	 */
	public List<Destination> searchDestination(String keyword) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<Destination> query = em.createQuery(
					"SELECT d FROM Destination d WHERE " +
					"LOWER(d.country) LIKE LOWER(:keyword) OR " +
					"LOWER(d.city) LIKE LOWER(:keyword) OR " +
					"LOWER(d.description) LIKE LOWER(:keyword)", 
					Destination.class);
			query.setParameter("keyword", "%" + keyword + "%");
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Get all unique countries
	 */
	public List<String> getAllCountries() {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<String> query = em.createQuery(
					"SELECT DISTINCT d.country FROM Destination d ORDER BY d.country", 
					String.class);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Get all cities in a specific country
	 */
	public List<String> getCitiesByCountry(String country) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<String> query = em.createQuery(
					"SELECT d.city FROM Destination d WHERE d.country = :country ORDER BY d.city", 
					String.class);
			query.setParameter("country", country);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Check if destination exists (by country and city)
	 */
	public boolean exists(String country, String city) {
		EntityManager em = emf.createEntityManager();

		try {
			Long count = em.createQuery(
					"SELECT COUNT(d) FROM Destination d WHERE d.country = :country AND d.city = :city", 
					Long.class)
					.setParameter("country", country)
					.setParameter("city", city)
					.getSingleResult();

			return count > 0;

		} finally {
			em.close();
		}
	}

	/**
	 * Count all destinations
	 */
	public long count() {
		EntityManager em = emf.createEntityManager();

		try {
			return em.createQuery("SELECT COUNT(d) FROM Destination d", Long.class)
					.getSingleResult();

		} finally {
			em.close();
		}
	}

	/**
	 * Count destinations by country
	 */
	public long countByCountry(String country) {
		EntityManager em = emf.createEntityManager();

		try {
			return em.createQuery(
					"SELECT COUNT(d) FROM Destination d WHERE d.country = :country", Long.class)
					.setParameter("country", country)
					.getSingleResult();

		} finally {
			em.close();
		}
	}

	// ========== UPDATE ==========

	/**
	 * Update an existing destination
	 */
	public Destination update(Destination destination) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			Destination updatedDestination = em.merge(destination);

			transaction.commit();
			return updatedDestination;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating destination: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Update destination description
	 */
	public void updateDescription(Long destinationId, String newDescription) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			Destination destination = em.find(Destination.class, destinationId);
			if (destination != null) {
				destination.setDescription(newDescription);
				em.merge(destination);
			}

			transaction.commit();

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating description: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}



	// ========== DELETE ==========

	/**
	 * Delete destination by ID
	 */
	public boolean delete(Long id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			Destination destination = em.find(Destination.class, id);
			if (destination != null) {
				em.remove(destination);
				transaction.commit();
				return true;
			}

			transaction.commit();
			return false;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting destination: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Delete destination by country and city
	 */
	public boolean deleteByCountryAndCity(String country, String city) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			int deletedCount = em.createQuery(
					"DELETE FROM Destination d WHERE d.country = :country AND d.city = :city")
					.setParameter("country", country)
					.setParameter("city", city)
					.executeUpdate();

			transaction.commit();
			return deletedCount > 0;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting destination: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Delete all destinations in a country
	 */
	public int deleteByCountry(String country) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			int deletedCount = em.createQuery(
					"DELETE FROM Destination d WHERE d.country = :country")
					.setParameter("country", country)
					.executeUpdate();

			transaction.commit();
			return deletedCount;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting destinations by country: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// ========== UTILITY METHODS ==========

	/**
	 * Get paginated destinations
	 */
	public List<Destination> findPaginated(int pageNumber, int pageSize) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<Destination> query = em.createQuery(
					"SELECT d FROM Destination d ORDER BY d.country, d.city", 
					Destination.class);
			query.setFirstResult((pageNumber - 1) * pageSize);
			query.setMaxResults(pageSize);

			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Get popular destinations (this could be based on bookings, ratings, etc.)
	 * For now, just returns all destinations - implement your own logic
	 */
	public List<Destination> getPopularDestinations(int limit) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<Destination> query = em.createQuery(
					"SELECT d FROM Destination d ORDER BY d.country, d.city", 
					Destination.class);
			query.setMaxResults(limit);

			return query.getResultList();

		} finally {
			em.close();
		}
	}

	// ========== RESOURCE MANAGEMENT ==========

	/**
	 * Close EntityManagerFactory (call when application shuts down)
	 */
	public void close() {
		if (emf != null && emf.isOpen()) {
			emf.close();
		}
	}
}