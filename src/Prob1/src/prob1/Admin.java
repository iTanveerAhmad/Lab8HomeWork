package Prob1.src.prob1;
import java.util.*;
public class Admin {
	public static HashMap<Key, Student> processStudents(List<Student> students) {

        HashMap<Key, Student> hashMap = new HashMap<>();

        students.forEach((student -> {
            Key stdKey = new Key(student.getFirstName(), student.getLastName());
            hashMap.put(stdKey, student);

        } ));

		return hashMap;
	}
}
