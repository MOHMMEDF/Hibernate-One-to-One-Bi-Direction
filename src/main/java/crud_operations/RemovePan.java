package crud_operations;

import java.util.Iterator;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import entites.Pancard;
import entites.Person;

public class RemovePan {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("one_to_one_bi");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		//let say if we want to remove Pancard with id 103
		
		Pancard remObj=em.find(Pancard.class, 103);
		
		//so we can not remove directly pancard is associated with person 
		//so we need to terminate this relation set as null
		
		Person p=remObj.getPerson();
		p.setPan(null);
		
		
		et.begin();
		em.merge(p);
		em.remove(remObj);
		et.commit();
	}
}
