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

public class HotelDAO {

	private EntityManagerFactory emf;

	public HotelDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	public HotelDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// CREATE
	public Hotel save(Hotel hotel) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			em.persist(hotel);
			transaction.commit();
			return hotel;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error saving hotel: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// READ
	public Optional<Hotel> findById(Long id) {
		EntityManager em = emf.createEntityManager();
		try {
			Hotel hotel = em.find(Hotel.class, id);
			return Optional.ofNullable(hotel);
		} finally {
			em.close();
		}
	}

	public List<Hotel> findAll() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT h FROM Hotel h ORDER BY h.name", Hotel.class)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Hotel> findByCity(String city) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT h FROM Hotel h WHERE LOWER(h.destination.city) LIKE LOWER(:city) ORDER BY h.pricePerNight", 
					Hotel.class)
					.setParameter("city", "%" + city + "%")
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Hotel> findByName(String name) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT h FROM Hotel h WHERE LOWER(h.name) LIKE LOWER(:name)", 
					Hotel.class)
					.setParameter("name", "%" + name + "%")
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Hotel> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT h FROM Hotel h WHERE h.pricePerNight BETWEEN :min AND :max ORDER BY h.pricePerNight", 
					Hotel.class)
					.setParameter("min", minPrice)
					.setParameter("max", maxPrice)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Hotel> findAvailableHotels(int minRooms) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT h FROM Hotel h WHERE h.availableRooms >= :minRooms ORDER BY h.pricePerNight", 
					Hotel.class)
					.setParameter("minRooms", minRooms)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Hotel> search(String keyword) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT h FROM Hotel h WHERE LOWER(h.name) LIKE LOWER(:keyword) OR LOWER(h.description) LIKE LOWER(:keyword)", 
					Hotel.class)
					.setParameter("keyword", "%" + keyword + "%")
					.getResultList();
		} finally {
			em.close();
		}
	}

	public long count() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT COUNT(h) FROM Hotel h", Long.class)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByDestination(Destination destination) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(h) FROM Hotel h WHERE h.destination = :dest", Long.class)
					.setParameter("dest", destination)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	// UPDATE
	public Hotel update(Hotel hotel) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			Hotel updated = em.merge(hotel);
			transaction.commit();
			return updated;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating hotel: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	public void updateAvailableRooms(Long hotelId, int newRooms) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			Hotel hotel = em.find(Hotel.class, hotelId);
			if (hotel != null) {
				hotel.setAvailableRooms(newRooms);
				em.merge(hotel);
			}

			transaction.commit();

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating rooms: " + e.getMessage(), e);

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

			Hotel hotel = em.find(Hotel.class, id);
			if (hotel != null) {
				em.remove(hotel);
				transaction.commit();
				return true;
			}

			transaction.commit();
			return false;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting hotel: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// UTILITY
	public List<Hotel> findPaginated(int pageNumber, int pageSize) {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<Hotel> query = em.createQuery(
					"SELECT h FROM Hotel h ORDER BY h.name", Hotel.class);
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