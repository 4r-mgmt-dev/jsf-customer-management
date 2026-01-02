package cmanagement;

import java.util.List;

import org.jboss.logging.Logger;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;
import jakarta.validation.ConstraintViolationException;

@Stateless
public class CustomerDAO {

	private static final Logger LOG = Logger.getLogger(CustomerDAO.class);

	@PersistenceContext(unitName = "admin-jta")
	private EntityManager em;

	public void saveCustomer(Customer customer) {
		try {
			LOG.debug("Saving customer, id = " + customer.getId());
			em.persist(customer);
			em.flush();
		} catch (PersistenceException | ConstraintViolationException e) {
			LOG.error("Error saving customer with id: " + customer.getId(), e);
		}
	}

	public List<Customer> getAllCustomers() {
		TypedQuery<Customer> query = em.createQuery("SELECT k FROM Customer k", Customer.class);
		return query.getResultList();
	}

	public Customer getCustomerById(Long id) {
		return em.find(Customer.class, id);
	}

	public void removeCustomer(Long id) {
		Customer customer = em.find(Customer.class, id);
		if (customer != null) {
			em.remove(customer);
		}
	}

	public Customer updateCustomer(Customer detachedCustomer) {
		LOG.debug("Merge customer, id = " + detachedCustomer.getId());
		return em.merge(detachedCustomer);
	}

	public List<Customer> getCustomersByName(String firstName, String lastName) {
		TypedQuery<Customer> query = em.createQuery(
				"SELECT k FROM Customer k " + "WHERE (:first IS NULL OR LOWER(k.firstName) LIKE LOWER(:first)) "
						+ "AND (:last IS NULL OR LOWER(k.lastName) LIKE LOWER(:last))",
				Customer.class);

		query.setParameter("first", firstName == null || firstName.isBlank() ? null : "%" + firstName + "%");
		query.setParameter("last", lastName == null || lastName.isBlank() ? null : "%" + lastName + "%");

		return query.getResultList();
	}
}
