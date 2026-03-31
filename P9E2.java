import java.util.*;

abstract class OrganizationComponent {
    protected String name;

    public OrganizationComponent(String name) {
        this.name = name;
    }

    public abstract void display(String indent);
    public abstract int getEmployeeCount();
    public abstract double getBudget();

    public String getName() {
        return name;
    }

    public OrganizationComponent search(String name) {
        return null;
    }
}

class Employee extends OrganizationComponent {
    private String position;
    private double salary;
    private boolean isContractor;

    public Employee(String name, String position, double salary) {
        super(name);
        this.position = position;
        this.salary = salary;
        this.isContractor = false;
    }

    public void setContractor(boolean contractor) {
        this.isContractor = contractor;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Employee: " + name +
                " | " + position +
                " | salary: " + salary +
                (isContractor ? " (contractor)" : ""));
    }

    @Override
    public int getEmployeeCount() {
        return 1;
    }

    @Override
    public double getBudget() {
        return isContractor ? 0 : salary;
    }

    @Override
    public OrganizationComponent search(String name) {
        return this.name.equalsIgnoreCase(name) ? this : null;
    }
}

class Department extends OrganizationComponent {
    private List<OrganizationComponent> children = new ArrayList<>();

    public Department(String name) {
        super(name);
    }

    public void add(OrganizationComponent component) {
        if (!children.contains(component)) {
            children.add(component);
        } else {
            System.out.println("Already exists: " + component.getName());
        }
    }

    public void remove(OrganizationComponent component) {
        if (children.contains(component)) {
            children.remove(component);
        } else {
            System.out.println("Not found: " + component.getName());
        }
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Department: " + name);

        for (OrganizationComponent c : children) {
            c.display(indent + "   ");
        }
    }

    @Override
    public int getEmployeeCount() {
        int count = 0;

        for (OrganizationComponent c : children) {
            count += c.getEmployeeCount();
        }

        return count;
    }

    @Override
    public double getBudget() {
        double total = 0;

        for (OrganizationComponent c : children) {
            total += c.getBudget();
        }

        return total;
    }

    @Override
    public OrganizationComponent search(String name) {
        if (this.name.equalsIgnoreCase(name)) {
            return this;
        }

        for (OrganizationComponent c : children) {
            OrganizationComponent result = c.search(name);
            if (result != null) {
                return result;
            }
        }

        return null;
    }

    public void listAllEmployees() {
        for (OrganizationComponent c : children) {
            if (c instanceof Employee) {
                c.display("");
            } else if (c instanceof Department) {
                ((Department) c).listAllEmployees();
            }
        }
    }
}

public class P9E2 {
    public static void main(String[] args) {

        Employee e1 = new Employee("Alice", "Developer", 1000);
        Employee e2 = new Employee("Bob", "Designer", 800);
        Employee e3 = new Employee("Charlie", "Manager", 1500);
        Employee e4 = new Employee("Dave", "Contractor", 1200);

        e4.setContractor(true);

        Department dev = new Department("Development");
        Department design = new Department("Design");
        Department company = new Department("Company");

        dev.add(e1);
        dev.add(e2);

        design.add(e4);

        company.add(dev);
        company.add(design);
        company.add(e3);

        System.out.println("=== Organization Structure ===");
        company.display("");

        System.out.println("\nTotal budget: " + company.getBudget());

        System.out.println("Total employees: " + company.getEmployeeCount());

        System.out.println("\n=== Search ===");
        OrganizationComponent found = company.search("Alice");
        if (found != null) {
            found.display("");
        }

        e1.setSalary(1200);

        System.out.println("\n=== After salary change ===");
        System.out.println("New budget: " + company.getBudget());

        System.out.println("\n=== All employees ===");
        company.listAllEmployees();
    }
}