package dao;

	import model.Student;
	import java.util.List;

	public interface StudentDAO {

	    void addStudent(Student s);

	    List<Student> viewStudents();

	    void updateStudentByMobile(long mobile,String email);

	    void deleteStudentById(int id);
	}
