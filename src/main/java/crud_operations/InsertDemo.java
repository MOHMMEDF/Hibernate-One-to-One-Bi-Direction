package crud_operations;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entites.Pancard;
import entites.Person;

public class InsertDemo {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("one_to_one_bi");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		//now we r inserting Pancard
		
		Pancard pan1=new Pancard(101, "Mumbai");
		Pancard pan2=new Pancard(102, "banglore");
		Pancard pan3=new Pancard(103, "Lucknow");
		Pancard pan4=new Pancard(104,"Pune");
		
		//now inserting Person
		
		Person per1=new Person(1, "Mohammed", pan3);
		Person per2=new Person(2, "Ahmed", pan1);
		Person per3=new Person(3, "Rehman", pan2);
		
		//now we are saving into database
		
		et.begin();
		
		em.persist(per1);
		em.persist(per2);
		em.persist(per3);
		
		em.persist(pan1);
		em.persist(pan2);
		em.persist(pan3);
		em.persist(pan4);
		
		et.commit();
	}
}
