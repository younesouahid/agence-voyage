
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

// ========== FlightDAO ==========
public class FlightDAO {

	private EntityManagerFactory emf;

	public FlightDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	public FlightDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// CREATE
	public Flight save(Flight flight) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			em.persist(flight);
			transaction.commit();
			return flight;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error saving flight: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// READ
	public Optional<Flight> findById(Long id) {
		EntityManager em = emf.createEntityManager();
		try {
			Flight flight = em.find(Flight.class, id);
			return Optional.ofNullable(flight);
		} finally {
			em.close();
		}
	}

	public List<Flight> findAll() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT f FROM Flight f ORDER BY f.departureDate", Flight.class)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Flight> findByDepartureDestination(Destination destination) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT f FROM Flight f WHERE f.departureDestination = :dest ORDER BY f.departureDate", 
					Flight.class)
					.setParameter("dest", destination)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Flight> findByArrivalDestination(Destination destination) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT f FROM Flight f WHERE f.arrivalDestination = :dest ORDER BY f.departureDate", 
					Flight.class)
					.setParameter("dest", destination)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Flight> findByRoute(Destination departure, Destination arrival) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT f FROM Flight f WHERE f.departureDestination = :dep AND f.arrivalDestination = :arr ORDER BY f.departureDate", 
					Flight.class)
					.setParameter("dep", departure)
					.setParameter("arr", arrival)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Flight> findByRouteAndDepartureDate(String departure, String arrival, 
			LocalDateTime departureDate) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT f FROM Flight f WHERE f.departureDestination.city = :dep " +
					"AND f.arrivalDestination.city = :arr " +
					"AND f.departureDate = :depDate " +
					"ORDER BY f.departureDate", 
					Flight.class)
					.setParameter("dep", departure)
					.setParameter("arr", arrival)
					.setParameter("depDate", departureDate)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Flight> findByRouteAndDates(String departure, String arrival, 
			LocalDateTime departureDate, LocalDateTime returnDate) {
		EntityManager em = emf.createEntityManager();
		try {
			LocalDateTime depStartOfDay = departureDate.toLocalDate().atStartOfDay();
			LocalDateTime depEndOfDay = depStartOfDay.plusDays(1).minusNanos(1);
			LocalDateTime retStartOfDay = returnDate.toLocalDate().atStartOfDay();
			LocalDateTime retEndOfDay = retStartOfDay.plusDays(1).minusNanos(1);
			
			return em.createQuery(
					"SELECT f FROM Flight f WHERE LOWER(f.departureDestination.city) LIKE LOWER(:dep) " +
					"AND LOWER(f.arrivalDestination.city) LIKE LOWER(:arr) " +
					"AND f.departureDate >= :depStartDate " +
					"AND f.departureDate <= :depEndDate " +
					"AND f.returnDate >= :retStartDate " +
					"AND f.returnDate <= :retEndDate " +
					"ORDER BY f.departureDate", 
					Flight.class)
					.setParameter("dep", "%" + departure + "%")
					.setParameter("arr", "%" + arrival + "%")
					.setParameter("depStartDate", depStartOfDay)
					.setParameter("depEndDate", depEndOfDay)
					.setParameter("retStartDate", retStartOfDay)
					.setParameter("retEndDate", retEndOfDay)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Flight> findByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT f FROM Flight f WHERE f.departureDate BETWEEN :start AND :end ORDER BY f.departureDate", 
					Flight.class)
					.setParameter("start", startDate)
					.setParameter("end", endDate)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Flight> findAvailableFlights(int minSeats) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT f FROM Flight f WHERE f.availableSeats >= :minSeats ORDER BY f.departureDate", 
					Flight.class)
					.setParameter("minSeats", minSeats)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Flight> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT f FROM Flight f WHERE f.price BETWEEN :min AND :max ORDER BY f.price", 
					Flight.class)
					.setParameter("min", minPrice)
					.setParameter("max", maxPrice)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public long count() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT COUNT(f) FROM Flight f", Long.class)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	// UPDATE
	public Flight update(Flight flight) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			Flight updated = em.merge(flight);
			transaction.commit();
			return updated;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating flight: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	public void updateAvailableSeats(Long flightId, int newSeats) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			Flight flight = em.find(Flight.class, flightId);
			if (flight != null) {
				flight.setAvailableSeats(newSeats);
				em.merge(flight);
			}

			transaction.commit();

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating seats: " + e.getMessage(), e);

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

			Flight flight = em.find(Flight.class, id);
			if (flight != null) {
				em.remove(flight);
				transaction.commit();
				return true;
			}

			transaction.commit();
			return false;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting flight: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// UTILITY
	public List<Flight> findPaginated(int pageNumber, int pageSize) {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<Flight> query = em.createQuery(
					"SELECT f FROM Flight f ORDER BY f.departureDate", Flight.class);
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