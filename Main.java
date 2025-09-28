package Company;

public class Main {
    public static void main(String[] args) {
        Department qa = new Department("QA", 3);

        Employee e1 = new Employee();
        e1.id = 1;
        e1.Name = "Nuray";
        e1.Surname = "Sabri";
        e1.age = 29;
        e1.email = "nuraysabritest@mail.com";
        e1.phone = "+90 535 999 88 77";
        e1.city = "Bursa";
        e1.district = "Nilüfer";
        e1.country = "Turkey";
        e1.department = "QA";
        e1.salary = 50000;

        Employee e2 = new Employee();
        e2.id = 2;
        e2.Name = "Ayşe";
        e2.Surname = "Fatma";
        e2.age = 25;
        e2.email = "aysefatma@mail.com";
        e2.phone = "+90 535 111 22 33";
        e2.city = "Bursa";
        e2.district = "Yıldırım";
        e2.country = "Turkey";
        e2.department = "QA";
        e2.salary = 35000;

        Employee e3 = new Employee();
        e3.id = 3;
        e3.Name = "Ahmet";
        e3.Surname = "Mehmet";
        e3.age = 20;
        e3.email = "ahmetmehmet@mail.com";
        e3.phone = "+90 535 444 55 66";
        e3.city = "Bursa";
        e3.district = "Osmangazi";
        e3.country = "Turkey";
        e3.department = "QA";
        e3.salary = 30000;

        qa.addEmployee(e1);
        qa.addEmployee(e2);
        qa.addEmployee(e3);

        qa.listEmployees();

        System.out.println("\nSalary:");
        System.out.println(e1.Name + " " + e1.Surname + " Salary= " +
                String.format("%,.0f TL", e1.calculateSalary(19)));
        System.out.println(e2.Name + " " + e2.Surname + " Salary= " +
                String.format("%,.0f TL", e2.calculateSalary(22)));
        System.out.println(e3.Name + " " + e3.Surname + " Salary= " +
                String.format("%,.0f TL", e3.calculateSalary(28)));

        //25ten fazla günler için 25e kadar 1k 25ten sonra 3k ekleyerek hesaplama

    }
}
