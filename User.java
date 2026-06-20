package in.crud.operation;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table
public class User {
	@Id
	@Column
	private long id; 
	@Column
	private String name;
	@Column
	private String email;
	@Column
	private String password;
	@Column
	private String gender;
	@Column
	private String city;
	
	public long getId() {
		return id;
	}
	public void setId() {
		this.id = id;
	}
	public String gePassword(){
		return password;
	}
	public void setPassword() {
		this.password=password;
	}
	public String getGender() {
		return gender;
	}
	public void setGender() {
		this.gender=gender;
	}
	public String getCity(){
		return city;
	}
	public void setCity() {
		this.city=city;
	}
}
