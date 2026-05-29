public class PayrollDemo {

    public static void main(String[] args) {

        System.out.println("========== PAYROLL SYSTEM ==========");


        Employee emp1 = new FullTimeEmployee(
                "E001", "Alice Chen", "Engineering", 5000.0);

        Employee emp2 = new PartTimeEmployee(
                "E002", "Bob Rivera", "Support", 20.0, 80);

        Employee emp3 = new FullTimeEmployee(
                "E003", "Carol Diaz", "Marketing", 4200.0);

        // Step 2 - Polymorphic array
        Employee[] employees = {emp1, emp2, emp3};

        System.out.println("\n--- All Employees ---");

        for (Employee e : employees) {
            e.displayInfo();
        }

        System.out.println("\n--- Monthly Payroll ---");

        for (Employee e : employees) {
            System.out.println(
                    e.getName() + ": $" + e.calculateMonthlyPay());
        }

        // Step 3 - Method overloading demo
        System.out.println("\n--- Method Overloading Demo ---");

        emp1.displayInfo();
        emp1.displayInfo("[OVERLOADED]");

        // Step 4 - Total payroll
        double totalPayroll = 0;

        for (Employee e : employees) {
            totalPayroll += e.calculateMonthlyPay();
        }

        System.out.println("\nTOTAL PAYROLL: $" + totalPayroll);
    }
}