package com.tka.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.StudentDao;
import com.tka.entity.Student;

@Service
public class StudentService {
	@Autowired
	StudentDao d;
	
	public String insertData(Student s) {
		
	   String msg = 	d.insertData(s);
	   return msg;
		
	}
	
	public String deleteData(int stud_id)
	{
		
		String msg = d.deleteData(stud_id);
		return msg;
	}
     public String updateData(Student s , int stud_id) 
     {
	    String msg = d.updateData( s ,stud_id);
	    return msg;
	 }
     
     public Student getSingleRecord(int stud_id) 
      {
    	    Student s = d.getSingleRecord(stud_id);
    	    return s;
      }
     
     public List<Student> getAllData()
     {
    	    List<Student> list = d.getAllData();
    	    return list;
    	 }
}
