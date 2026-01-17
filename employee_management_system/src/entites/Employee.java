package entites;

import enums.Role;
import enums.Status;

public class Employee {
	private Integer id;
	private String name;
	private Role role;
	private Status status;
	
	
	public Employee() {
	}


	public Employee(Integer id, String name, Role role, Status status) {
		this.id = id;
		this.name = name;
		this.role = role;
		this.status = status;
	}


	public Integer getId() {
		return id;
	}




	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public Role getRole() {
		return role;
	}


	public void setRole(Role role) {
		this.role = role;
	}


	public Status getStatus() {
		return status;
	}


	public void setStatus(Status status) {
		this.status = status;
	}
	

	
	
	

}

