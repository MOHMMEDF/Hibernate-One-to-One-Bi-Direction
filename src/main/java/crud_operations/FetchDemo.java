package crud_operations;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entites.Pancard;
import entites.Person;

public class FetchDemo {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("one_to_one_bi");
		EntityManager em=emf.createEntityManager();
		
		//let say if we want to fetch the Pancard with id 103
		
		Pancard pan=em.find(Pancard.class, 103);
		System.out.println(pan);
		
		System.out.println("===========WITH PANCARD WE CAN ALSO FETCH PERSON OBJECT ");
		System.out.println();
		Person person=pan.getPerson();
		
		System.out.println(person);
		
		
		System.out.println("================FROM PERSON WE CAN FETCH BOTH ALSO SINCE IT IS BI========");
		System.out.println();
		
		Person p=em.find(Person.class, 2);
		System.out.println("==========FETCH PERSON WITH PERSON CLASS=============");
		System.out.println(p);
		
		System.out.println("=============FROM PERSON WE R FETCHING PANCARD ALSO=============");
		System.out.println();
		
		Pancard pan2=p.getPan();
		System.out.println(pan2);
	}
}
