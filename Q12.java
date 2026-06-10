interface TaxPayer {
    double calculateTax();
    String getName();
}

class SalariedEmployee implements TaxPayer {
    private String name;
    private double annualSalary;

    SalariedEmployee(String name, double annualSalary) {
        this.name = name;
        this.annualSalary = annualSalary;
    }

    public double calculateTax() {
        return annualSalary * 0.10; // 10% tax
    }

    public String getName() {
        return name;
    }
}

class Freelancer implements TaxPayer {
    private String name;
    private double annualIncome;

    Freelancer(String name, double annualIncome) {
        this.name = name;
        this.annualIncome = annualIncome;
    }

    public double calculateTax() {
        return annualIncome * 0.15; // 15% tax
    }

    public String getName() {
        return name;
    }
}

class TaxReportGenerator {
    public static void generateReport(TaxPayer taxpayer) {
        System.out.println("Tax Report");
        System.out.println("Name : " + taxpayer.getName());
        System.out.println("Tax  : ₹" + taxpayer.calculateTax());
    }
}

public class Q12{
    public static void main(String[] args) {
        TaxPayer t1 = new SalariedEmployee("Arun", 600000);
        TaxPayer t2 = new Freelancer("Kumar", 500000);

        TaxReportGenerator.generateReport(t1);
        System.out.println();

        TaxReportGenerator.generateReport(t2);
    }
}