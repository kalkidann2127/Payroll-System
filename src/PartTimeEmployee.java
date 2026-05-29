class PartTimeEmployee extends Employee{
    private double hourlyRate;
    private int hoursWorked;

    PartTimeEmployee(String empId, String name, String department,
                     double hourlyRate, int hoursWorked){
        super(empId,name,department);
        this.hourlyRate =hourlyRate;
        this.hoursWorked =hoursWorked;


    }

    public double getHourlyRate(){

        return hourlyRate;
    }

    public int getHoursWorked(){
        return hoursWorked;

    }

    @Override
    public double calculateMonthlyPay() {
        return hoursWorked * hourlyRate;
    }

    @Override
    public void displayInfo() {
        System.out.println("PART TIME");
        System.out.println("ID: " + getEmpId());
        System.out.println("Name: " + getName());
        System.out.println("Department: " + getDepartment());
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Calculated Pay " + calculateMonthlyPay());
    }
}