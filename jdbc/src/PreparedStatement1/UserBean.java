package PreparedStatement1;

import java.sql.Date;

public class UserBean {

	private int id;
	private String firsttName;
	private String password;
	private Date dob;
	private String lastName;
	private String login;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFirsttName() {
		return firsttName;
	}
	public void setFirsttName(String firsttName) {
		this.firsttName = firsttName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getLogin() {
		return login;
	}
	public void setLogin(String login) {
		this.login = login;
	}
	
	

	
}
