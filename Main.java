package org;

	import dao.*;
	import model.Student;
	import exception.InvalidStudentDataException;

	import java.util.*;

	public class Main {

	    public static void main(String[] args){

	        Scanner sc=new Scanner(System.in);

	        StudentDAO dao=new MySQLStudentDAO();
	        // Runtime Polymorphism

	        while(true){
	        	System.out.println("Welcome to Student Details Menu");
	        	System.out.println("Please do any of the following operations:");
	            System.out.println("1 Add Student");
	            System.out.println("2 View Students");
	            System.out.println("3 Update Student");
	            System.out.println("4 Delete Student");
	            System.out.println("5 Exit");

	            int ch=sc.nextInt();

	            switch(ch){

	                case 1:

	                    try{

	                        Student s=new Student();

	                        System.out.println("Enter id");
	                        s.setId(sc.nextInt());

	                        System.out.println("Enter name");
	                        s.setName(sc.next());

	                        System.out.println("Enter email");
	                        s.setEmail(sc.next());

	                        System.out.println("Enter age");
	                        s.setAge(sc.nextInt());

	                        System.out.println("Enter mobile");
	                        s.setMobile(sc.nextLong());

	                        InvalidStudentDataException.validate(s);

	                        dao.addStudent(s);

	                    }
	                    catch(InvalidStudentDataException e){
	                        System.out.println(e.getMessage());
	                    }

	                    break;

	                case 2:

	                    List<Student> list=dao.viewStudents();

	                    for(Student s:list){

	                        System.out.println(
	                                s.getId()+" "
	                                        +s.getName()+" "
	                                        +s.getEmail()+" "
	                                        +s.getAge()+" "
	                                        +s.getMobile());
	                    }

	                    break;

	                case 3:

	                    System.out.println("Enter Mobile");

	                    long mobile=sc.nextLong();

	                    System.out.println("Enter New Email");

	                    String email=sc.next();

	                    dao.updateStudentByMobile(mobile,email);

	                    break;

	                case 4:

	                    System.out.println("Enter id");

	                    int id=sc.nextInt();

	                    dao.deleteStudentById(id);

	                    break;

	                case 5:
	                	System.out.println("Thank you for visiting....");
	                    System.exit(0);
	            }
	        }
	    }
	}
