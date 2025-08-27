package crud_operations;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entites.Person;

public class RemovePerson {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("one_to_one_bi");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		
		//let say we want to remove Person with id 2
		Person p=em.find(Person.class, 2);
		if(p!=null) {
			et.begin();
			em.remove(p);
			
			et.commit();
		}
		else {
			System.out.println("NOT FOUND!.....");
		}
		
	}
}
