import java.util.*;

interface Payable{
    int processSalary();
}
abstract class Employee {
    private int id;
    private String name;
    private int salary;
    public int getSalary(){
        return salary;
    }
    public void setSalary(int esalary){
        salary = esalary;
    }
    public void setId(int eid){
        id = eid;
    }
    public void setName(String ename){
        name = ename;
    }

    void displaydetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        int totalSalary = this.processSalary();
        System.out.println("Total Salary: " + totalSalary);
    }

    abstract int calculateBonus();
    abstract int processSalary();
}

class FullTimeEmployee extends Employee implements Payable{
    int bonusPercentage;
    FullTimeEmployee(int bonusPercentage) {
        this.bonusPercentage = bonusPercentage;
    }
    public int calculateBonus() {
        int bonus = (getSalary() * bonusPercentage) / 100;
        return bonus;
    }
    
    public int processSalary() {
        int salary = getSalary();
        int totalSalary = salary + calculateBonus();
        return totalSalary;
    }

}

class PartTimeEmployee extends Employee implements Payable{
    int hoursWorked;
    int hourlyRate;
    PartTimeEmployee(int hoursWorked, int hourlyRate) {
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }
    public int calculateBonus() {
        int bonus = hoursWorked * hourlyRate;
        return bonus;
    }

    public int processSalary() {
        int salary = getSalary();
        int totalSalary = salary + calculateBonus();
        return totalSalary;
    }
}

class Main {
    public static void main(String[] args) {
        FullTimeEmployee fteObj = new FullTimeEmployee(20);
        PartTimeEmployee pteObj = new PartTimeEmployee(20, 100);
        List<Employee> employees = new ArrayList<>();
        employees.add(fteObj);
        employees.add(pteObj);
        fteObj.setId(123);
        fteObj.setName("Ajay");
        fteObj.setSalary(20000);
        fteObj.displaydetails();
        pteObj.setId(796);
        pteObj.setName("Rukshith");
        pteObj.setSalary(52399);
        pteObj.displaydetails();
    }
}