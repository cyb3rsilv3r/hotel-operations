package com.pluralsight;

import java.time.LocalDateTime;

public class Employee {
    //
//    The Employee class is used to store and calculate payroll information about and employecane.
//            It should manage the following information using private variables:
//    employeeId, name, department, payRate, hoursWorked.
    private int employeeId;
    private String name;
    private String department;
    private double payRate;
    private double hoursWorked;

    //    Include the following derived getters (you may also include others as necessary):

//            getRegularHours
    double getRegularHours(){
        if (hoursWorked <= 40) {
            return hoursWorked;
        } else {
            return 40;
        }
    }
//    getOvertimeHours
    double getOvertimeHours (){
        if (hoursWorked > 40) {
            return hoursWorked - 40;
        } else {
            return 0;
        }
    }

//    getTotalPay
double getTotalPay(){
   double regularPay = getRegularHours() * payRate;
    double overtimePay = getOvertimeHours() * payRate * 1.5;
    return regularPay + overtimePay;
}
//EXERCISE 3 STARTS HERE
//Modify the Employee class and create overloaded methods for

// punchIn()
public void punchIn(int time) {
    LocalDateTime now = LocalDateTime.now();
    int hour = now.getHour();
    int minute = now.getMinute();
    time = hour * 100 + minute;
    punchIn(time);
}

    public void punchIn() {

    }

    //punchOut().
    public void punchOut(int time){
        LocalDateTime now = LocalDateTime.now();
        int hour = now.getHour();
        int minute = now.getMinute();
         time = hour * 100 + minute;
        punchOut(time);
    }
    public void punchOut(){}
//These overloaded methods should not accept any input parameters but should
//determine what the time and minutes are based on the current time.
//HINT: Use Java's LocalDateTime object to get access to the current time, and to
//determine what hour and minute the employee clocked in/out

}//END OF PUBLIC CLASS EMPLOYEE
