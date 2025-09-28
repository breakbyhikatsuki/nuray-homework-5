package Company;

public class Employee {
    int id;
    String Name;
    String Surname;
    int age;
    String email;
    String phone;
    String city;
    String district;
    String country;
    String department;
    double salary;

    public double calculateSalary(int workedDays) {
        double bonus = 0;

        if (workedDays < 20) {
            bonus = - (20 - workedDays) * 1000;
        } else if (workedDays > 25) {
            bonus = (5 * 1000) + ((workedDays - 25) * 3000);
        } else if (workedDays > 20) {
            bonus = (workedDays - 20) * 1000;
        }
        return this.salary + bonus;
    }
}