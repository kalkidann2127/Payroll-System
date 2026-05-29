public class Employee {
    private String empId;
    private String name;
    private String department;

    public Employee(String empId,String name,String department){
        this.empId = empId;
        this.name = name;
        this.department = department;

    }

    public String getEmpId(){
        return empId;
    }

    public String getName(){
        return name;
    }

    public String getDepartment(){
        return department;
    }

    public void setName(String name){
        if(name != null && !name.trim().isEmpty()){
            this.name = name;
        }
        else{
            System.out.println("Name can not be empty");
        }
    }
    public double calculateMonthlyPay(){
        return 0.0;
    }

    public void displayInfo(){
        System.out.println("ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }

    public void displayInfo(String label) {
        System.out.println(label);
        displayInfo();
    }

}
