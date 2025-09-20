package Prob2.prob2;

import Prob1.src.prob1.Student;

import java.util.*;

public class EmployeeAdmin {
	
	/**
		
	Your method prepareReport should return a list of all Employees in the input table 
	whose social security number is in the input list socSecNums and whose salary is greater than $80,000. 
	In addition, this list of Employees must be sorted by social security number, in ascending order (from numerically smallest to numerically largest).
	*/
	public static List<Employee> prepareReport(HashMap<String, Employee> table, List<String> socSecNums) {
		//IMPLEMENT

        List<Employee> lstEMployee = new ArrayList<>();

        for(String soc : socSecNums){

            Employee emp = table.get(soc);
            if( (emp != null) && soc.equals(emp.getSsn()) && emp.getSalary() > 80000){
                lstEMployee.add(table.get(soc));
            }
        }

        Collections.sort(lstEMployee, new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {

                if(o1 == null && o2 == null) return 0;
                if(o1 == null) return 1;
                if(o2 == null) return -1;
                return o1.getSsn().compareTo(o2.getSsn());
            }
        });

		return lstEMployee;
		
	}
	
}
