package cmanagement;

import java.util.Map;

import jakarta.inject.Inject;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/login")
public class LoginEndpoint {

	@Inject
	private CustomerLogin cl;

	@SuppressWarnings("unused")
	@Inject
	private HttpSession session;

	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response login(Map<String, String> data) {

		boolean ok = cl.login(data.get("username"), data.get("password"));

		if (ok) {
			return Response.ok(Map.of("status", "ok")).build();
		} else {
			return Response.status(401).entity(Map.of("error", "Invalid login")).build();
		}
	}
}
