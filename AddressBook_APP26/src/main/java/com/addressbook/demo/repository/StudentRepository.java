package com.addressbook.demo.repository;

import org.springframework.data.jpa.repository.*;

import com.addressbook.demo.studentApi.copy.Student_table; 

public interface StudentRepository extends JpaRepository<Student_table,Integer>{

	

}
