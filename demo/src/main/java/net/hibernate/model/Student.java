package net.hibernate.model;
@Entity


public class Student {
	private long id;
	private String firstName;
	private String lastNamel;
	private String email;
	
	
	public Student(long id, String firstName, String lastNamel, String email) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastNamel = lastNamel;
		this.email = email;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public Student() {
		super();
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastNamel() {
		return lastNamel;
	}
	public void setLastNamel(String lastNamel) {
		this.lastNamel = lastNamel;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

}
