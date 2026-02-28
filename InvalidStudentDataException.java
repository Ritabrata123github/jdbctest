package exception;

import model.Student;

public class InvalidStudentDataException extends Exception {
public InvalidStudentDataException(String message) {
	super(message);
}
public static void validate(Student s) throws InvalidStudentDataException{

    if(s.getName().isEmpty() ||
            s.getName().matches("[0-9]+"))
        throw new InvalidStudentDataException(
                "Invalid Name\n");

    if(!s.getEmail().contains("@"))
        throw new InvalidStudentDataException(
                "Invalid Email\n");

    if(s.getAge()<=0)
        throw new InvalidStudentDataException(
                "Invalid Age\n");

    if(s.getMobile()>9999999999L||s.getMobile()<1000000000L) {
    	throw new InvalidStudentDataException(
           "Mobile number can only contain 10 digits\n");
    }
}
}
