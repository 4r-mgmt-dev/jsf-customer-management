package cmanagement;

import java.util.List;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@RequestScoped
public class CustomerBean {

	@Inject
	private CustomerDAO dao;

	private Customer customer;
	private List<Customer> customers;
	private String firstName;
	private String lastName;
	private Long customerId;

	public CustomerBean() {
	}

	@PostConstruct
	public void init() {

		this.customer = new Customer();
		this.customers = dao.getAllCustomers();
		this.customerId = getCustomerIdFromSession();
	}

	public void save() {
		dao.saveCustomer(customer);
		customer = new Customer();
		customers = dao.getAllCustomers();
		FacesContext.getCurrentInstance().addMessage(null,
				new FacesMessage(FacesMessage.SEVERITY_INFO, "Saved.", "The customer has been saved."));
	}

	/*
	 * - edit puts the id into the SessionMap and redirects, -
	 * getCustomerIdFromSession puts it inside the Bean, - saveRedirect uses it to
	 * save the customerform in the table, clear the id from the SessionMap and
	 * direct the user back
	 */
	public String saveRedirect() {
		try {
			Long cid = getCustomerId();
			if (cid == null) {
				dao.saveCustomer(customer);
				customer = new Customer();
				FacesContext.getCurrentInstance().addMessage(null,
						new FacesMessage(FacesMessage.SEVERITY_INFO, "Saved.", "The customer has been saved."));
			} else {
				customer.setId(cid);
				customer = dao.updateCustomer(customer);
				FacesContext.getCurrentInstance().addMessage(null,
						new FacesMessage(FacesMessage.SEVERITY_INFO, "Edited.", "The customer has been edited."));
			}
		} catch (DuplicateEmailException e) {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
					"Email already exists", "Please choose a different email"));
			return null;
		} finally {
			clearCustomerIdFromSession();
		}
		return "customerpage?faces-redirect=true";
	}

	public void remove(Long id) {
		dao.removeCustomer(id);
		customers = dao.getAllCustomers();
		FacesContext.getCurrentInstance().addMessage(null,
				new FacesMessage(FacesMessage.SEVERITY_INFO, "Removed.", "Customer has been removed successfully."));
	}

	public void load() {
		if (FacesContext.getCurrentInstance().isPostback()) {
			return;
		}
		Long id = getCustomerId();
		if (id == null) {
			customer = new Customer();
		} else {
			customer = dao.getCustomerById(id);
		}
	}

	private Long getCustomerIdFromSession() {
		Object idObject = FacesContext.getCurrentInstance().getExternalContext().getSessionMap().get("customerId");
		if (idObject instanceof String) {
			customerId = Long.parseLong((String) idObject);
			return customerId;
		} else if (idObject instanceof Long) {
			customerId = (Long) idObject;
			return customerId;
		} else {
			return null;
		}
	}

	private void clearCustomerIdFromSession() {
		FacesContext.getCurrentInstance().getExternalContext().getSessionMap().remove("customerId");
	}

	public String edit(Long id) {
		FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("customerId", id);
		return "customerform?faces-redirect=true&id=" + id;
	}

	public void search() {
		customers = dao.getCustomersByName(firstName, lastName);
		if (customers == null) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_INFO, "No result.", "No Customers have been found."));
		} else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
					"Search complete.", "Search has been completed successfully."));
		}
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public List<Customer> getCustomers() {
		return customers;
	}

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
}