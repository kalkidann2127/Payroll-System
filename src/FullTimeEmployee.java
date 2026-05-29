class FullTimeEmployee extends Employee {

    private double monthlySalary;

    public FullTimeEmployee(String empId, String name, String department, double monthlySalary) {

        super(empId,name,department);
        this.monthlySalary = monthlySalary;
    }

    public double getMonthlySalary(){
        return monthlySalary;

    }

    @Override
    public double calculateMonthlyPay() {
        return getMonthlySalary();
    }

    @Override
    public void displayInfo() {
        System.out.println("Full-Time");
        System.out.println("ID: "+ getEmpId());
        System.out.println("Name: " + getName());
        System.out.println("Department: "+ getDepartment());
    }
}
