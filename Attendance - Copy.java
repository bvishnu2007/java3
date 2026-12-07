public 
abstract class Attendance {

    String employeeName;
    int employeeId;

    Attendance(String employeeName, int employeeId) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
    }

    abstract double calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Working Hours: " + calculateWorkingHours());
    }
}

class OfficeAttendance extends Attendance {

    double loginTime;
    double logoutTime;
    double breakHours;

    OfficeAttendance(String employeeName, int employeeId,
                     double loginTime, double logoutTime,
                     double breakHours) {

        super(employeeName, employeeId);
        this.loginTime = loginTime;
        this.logoutTime = logoutTime;
        this.breakHours = breakHours;
    }

    double calculateWorkingHours() {
        return (logoutTime - loginTime) - breakHours;
    }
}

class RemoteAttendance extends Attendance {
    double startTime;
    double endTime;
    RemoteAttendance(String employeeName, int employeeId,
                     double startTime, double endTime) {
        super(employeeName, employeeId);
        this.startTime = startTime;
        this.endTime = endTime;
    }
    double calculateWorkingHours() {
        return endTime - startTime;
    }
}
class Main {

    public static void main(String[] args) {
        OfficeAttendance office = new OfficeAttendance(
            "Ramesh", 101, 9.0, 18.0, 1.0);
        RemoteAttendance remote = new RemoteAttendance(
            "Suresh", 102, 10.0, 17.0);
        System.out.println("Office Attendance Report");
        office.displayAttendance();
        System.out.println();
        System.out.println("Remote Attendance Report");
        remote.displayAttendance();
    }
}
 {
    
}
