package Company;

class Department {
    String name;
    Employee[] employees;
    int count = 0;

    Department(String name, int size) {
        this.name = name;
        this.employees = new Employee[size];
    }

    void addEmployee(Employee e) {
        employees[count] = e;
        count++;
    }

    void listEmployees() {
        System.out.println(name + " Department Employees:");
        for (int i = 0; i < count; i++) {
            Employee e = employees[i];
            String fullName = e.Name.toUpperCase() + " " + e.Surname.toUpperCase();
            String emailLower = e.email.toLowerCase();
            String address = e.city + "/" + e.district + "/" + e.country;
            String salaryFormatted = String.format("%,.0f TL", e.salary);

            System.out.println(
                    e.id + ": " + fullName +
                            ", Age: " + e.age +
                            ", Email: " + emailLower +
                            ", Phone: " + e.phone +
                            ", Address: " + address +
                            ", Department: " + e.department +
                            ", Salary: " + salaryFormatted
            );
        }
    }
}