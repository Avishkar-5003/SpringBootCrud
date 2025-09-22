package com.tka.dao;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.Student;

import jakarta.persistence.Query;


@Repository
public class StudentDao {
	@Autowired
	SessionFactory sf;
	
	public String insertData(Student s) {
		
		Session ss =  sf.openSession(); 
		Transaction tr =  ss.beginTransaction();
		ss.persist(s);
		tr.commit();
		ss.close();
		
		return "Data is inserted";
	}
	
	public String deleteData( int stud_id) {
		
		 Session ss =  sf.openSession();
		 Transaction tr =  ss.beginTransaction();
		 Student stud =  ss.get(Student.class,stud_id );
		 ss.remove(stud);
		 
		 tr.commit();
		 ss.close();
		 
		 return "Data is Deleted..";
	}
    
	
	public String updateData(Student s, int stud_id) {
		
		 Session ss =  sf.openSession();
		 Transaction tr =  ss.beginTransaction();
		 Student stud =  ss.get(Student.class,stud_id );
		 stud.setCity(s.getCity());
		 stud.setName(s.getName());
		 
		 ss.merge(stud);
		 
		 tr.commit();
		 ss.close();
		 
		 return "Data is Updated..";
	}
	public Student getSingleRecord(int stud_id) {
		
		Session ss =  	sf.openSession();
		Transaction tr =  ss.beginTransaction();
	    
		String  hqlQuery  = " from Student where stud_id =: stud_id";
	    Query query =  ss.createQuery(hqlQuery,Student.class);
	    query.setParameter("stud_id", stud_id);
	    Student s =  (Student) query.getSingleResult();
	    System.out.println(s);
	    tr.commit();
	    ss.close();
	   return s;
	   
	}
	
	public List<Student> getAllData(){
		
	  Session ss = 	sf.openSession();
	  Transaction tr =  ss.beginTransaction();
	  
	  String hqlquery = "from Student";
	  Query query =    ss.createQuery(hqlquery,Student.class);
	  List<Student> list =  query.getResultList();
	 
	  tr.commit();
	  ss.close();
	  return list;
	  
	  
	  
	}

}
