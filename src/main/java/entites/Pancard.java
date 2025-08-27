package entites;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Pancard {

	@Id
	private Integer pan_id;
	String pan_address;
	
	@OneToOne(mappedBy = "pan")
	Person person;

	public Pancard() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Pancard(Integer pan_id, String pan_address) {
		super();
		this.pan_id = pan_id;
		this.pan_address = pan_address;
	}

	public Integer getPan_id() {
		return pan_id;
	}

	public void setPan_id(Integer pan_id) {
		this.pan_id = pan_id;
	}

	public String getPan_address() {
		return pan_address;
	}

	public void setPan_address(String pan_address) {
		this.pan_address = pan_address;
	}

	public Person getPerson() {
		return person;
	}

	public void setPerson(Person person) {
		this.person = person;
	}

	@Override
	public String toString() {
		return "Pancard [pan_id=" + pan_id + ", pan_address=" + pan_address + "]";
	}
	
	
	
}
