abstract class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    public abstract String getType();
    public abstract int calculateSalary();
    public abstract int calculateBonus();

    public int getTotalPay() {
        return calculateSalary() + calculateBonus();
    }

    public void printPayslip() {
        System.out.println("=== PAYSLIP ===");
        System.out.println("Name: " + name);
        System.out.println("Type: " + getType());
        System.out.println("Base Salary: Rp " + format(calculateSalary()));
        System.out.println("Bonus: Rp " + format(calculateBonus()));
        System.out.println("Total: Rp " + format(getTotalPay()));
        System.out.println();
    }

    protected String format(int value) {
        return String.format("%,d", value).replace(',', '.');
    }
}

// Full-time Employee
class FullTimeEmployee extends Employee {
    private int baseSalary;
    private int allowance;

    public FullTimeEmployee(String name, int baseSalary, int allowance) {
        super(name);
        this.baseSalary = baseSalary;
        this.allowance = allowance;
    }

    @Override
    public String getType() {
        return "Full-Time Employee";
    }

    @Override
    public int calculateSalary() {
        return baseSalary + allowance;
    }

    @Override
    public int calculateBonus() {
        return (int) (baseSalary * 0.10); // 10%
    }
}

// Part-time Employee
class PartTimeEmployee extends Employee {
    private int wagePerHour;
    private int workedHours;

    public PartTimeEmployee(String name, int wagePerHour, int workedHours) {
        super(name);
        this.wagePerHour = wagePerHour;
        this.workedHours = workedHours;
    }

    @Override
    public String getType() {
        return "Part-Time Employee";
    }

    @Override
    public int calculateSalary() {
        return wagePerHour * workedHours;
    }

    @Override
    public int calculateBonus() {
        return 500_000; // bonus tetap
    }
}

// Contract Employee
class ContractEmployee extends Employee {
    private int contractSalary;
    private int durationMonths;

    public ContractEmployee(String name, int contractSalary, int durationMonths) {
        super(name);
        this.contractSalary = contractSalary;
        this.durationMonths = durationMonths;
    }

    @Override
    public String getType() {
        return "Contract Employee";
    }

    @Override
    public int calculateSalary() {
        return contractSalary;
    }

    @Override
    public int calculateBonus() {
        return 0; // tidak ada bonus
    }
}

public class EmployeePayrollSystem {
    public static void main(String[] args) {

        System.out.println("=== EMPLOYEE PAYROLL SYSTEM ===\n");

        // Latihan 1
        FullTimeEmployee e1 = new FullTimeEmployee("John", 8000000, 2000000);
        PartTimeEmployee e2 = new PartTimeEmployee("Sarah", 50000, 120);
        ContractEmployee e3 = new ContractEmployee("Mike", 15000000, 6);

        Employee[] employees = {e1, e2, e3};

        System.out.println("3 employees created\n");

        // Latihan 2
        System.out.println("John (Full-Time): Rp " + e1.format(e1.calculateSalary()));
        System.out.println("Sarah (Part-Time): Rp " + e2.format(e2.calculateSalary()));
        System.out.println("Mike (Contract): Rp " + e3.format(e3.calculateSalary()) + "\n");

        // Latihan 3
        System.out.println("John total dengan bonus: Rp " + e1.format(e1.getTotalPay()));
        System.out.println("Sarah total dengan bonus: Rp " + e2.format(e2.getTotalPay()));
        System.out.println("Mike total dengan bonus: Rp " + e3.format(e3.getTotalPay()) + "\n");

        // Latihan 4
        int totalPayroll = 0;
        for (Employee emp : employees) {
            totalPayroll += emp.getTotalPay();
        }

        System.out.println("Total Payroll: Rp "
                + String.format("%,d", totalPayroll).replace(',', '.') + "\n");

        // Latihan 5
        e1.printPayslip();
        e2.printPayslip();
        e3.printPayslip();
    }
}
