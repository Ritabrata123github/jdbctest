
	package dao;

	import model.Student;
	import java.sql.*;
	import java.util.*;

	public class MySQLStudentDAO implements StudentDAO {

	    Connection con;

	    public MySQLStudentDAO(){

	        try{
	            con=DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/student_management_system",
	                    "root",
	                    "Ritabrata@123");
	        }
	        catch(Exception e){
	            System.out.println(e);
	        }
	    }

	    public void addStudent(Student s){

	        try{

	            String insert="insert into student values(?,?,?,?,?)";

	            PreparedStatement ps=con.prepareStatement(insert);

	            ps.setInt(1,s.getId());
	            ps.setString(2,s.getName());
	            ps.setString(3,s.getEmail());
	            ps.setInt(4,s.getAge());
	            ps.setLong(5,s.getMobile());

	            ps.executeUpdate();

	            System.out.println("Student Added Successfully\n");

	        }catch(Exception e){
	            System.out.println(e);
	        }
	    }

	    public List<Student> viewStudents(){

	        List<Student> list=new ArrayList<>();

	        try{

	            String select="select * from student";

	            PreparedStatement ps=con.prepareStatement(select);

	            ResultSet rs=ps.executeQuery();

	            while(rs.next()){

	                Student s=new Student(
	                        rs.getInt(1),
	                        rs.getString(2),
	                        rs.getString(3),
	                        rs.getInt(4),
	                        rs.getLong(5));

	                list.add(s);
	            }
	            System.out.println();

	        }catch(Exception e){
	            System.out.println(e);
	        }

	        return list;
	    }

	    public void updateStudentByMobile(long mobile,String email){

	        try{

	            String update="update student set email=? where mobile=?";

	            PreparedStatement ps=con.prepareStatement(update);

	            ps.setString(1,email);
	            ps.setLong(2,mobile);

	            ps.executeUpdate();

	            System.out.println("Student Updated\n");

	        }catch(Exception e){
	            System.out.println(e);
	        }
	    }

	    public void deleteStudentById(int id){

	        try{

	            String delete="delete from student where id=?";

	            PreparedStatement ps=con.prepareStatement(delete);

	            ps.setInt(1,id);

	            ps.executeUpdate();

	            System.out.println("Student Deleted\n");

	        }catch(Exception e){
	            System.out.println(e);
	        }
	    }
	}
