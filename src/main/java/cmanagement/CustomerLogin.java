package cmanagement;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named
@SessionScoped
public class CustomerLogin implements Serializable {
	private static final long serialVersionUID = 1L;

	private boolean loginStatus;
	private String currentUser;
	// just a placeholder, you can use a table instead
	// or inside httpsession for testing
	private Map<String, String> userMap = new HashMap<>();

	@PostConstruct
	public void init() {
		this.loginStatus = false;
		this.currentUser = null;
		userMap.put("user", "password");
	}

	public boolean login(String username, String password) {
		if (userMap.containsKey(username)) {
			if (userMap.get(username).equals(password)) {
				loginStatus = true;
				currentUser = username;
				return loginStatus;
			} else {
				/*
				 * FacesContext.getCurrentInstance().addMessage(null, new
				 * FacesMessage(FacesMessage.SEVERITY_INFO, "Wrong Password",
				 * "Please enter correct password"));
				 */
				return loginStatus;
			}
		} /*
			 * else { FacesContext.getCurrentInstance().addMessage(null, new
			 * FacesMessage(FacesMessage.SEVERITY_INFO, "Invalid username",
			 * "Please enter correct username")); }
			 */
		return loginStatus;
	}

	public String logout() {
		loginStatus = false;
		currentUser = null;
		FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
		return "index.xhtml?faces-redirect=true";
	}

	public void addUser(String username, String password) {
		userMap.put(username, password);
	}

	public boolean getLoginStatus() {
		return loginStatus;
	}

	public String getCurrentUser() {
		return currentUser;
	}

}
