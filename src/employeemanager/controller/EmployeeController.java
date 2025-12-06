package employeemanager.controller;

import employeemanager.model.Employee;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Gabote
 */
public class EmployeeController {

    private List<Employee> employeeList;

    public EmployeeController() {
        this.employeeList = new ArrayList<>();

        employeeList.add(new Employee(1, "Carlos", "Muñoz", 850000));
        employeeList.add(new Employee(2, "María", "Fernández", 920000));
        employeeList.add(new Employee(3, "Javier", "Soto", 780000));
        employeeList.add(new Employee(4, "Daniela", "Rivas", 1050000));
        employeeList.add(new Employee(5, "Andrés", "Pizarro", 660000));
    }

    public boolean addEmployee(Employee e) {
        return employeeList.add(e);
    }

    public Employee findById(int id) {
        for (Employee employee : employeeList) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    public List<Employee> findAll() {
        return employeeList;
    }

    public Employee updateEmployee(Employee updateEmployee) {
        Employee oldEmp = findById(updateEmployee.getId());

        if (oldEmp != null) {
            oldEmp.setFirstName(updateEmployee.getFirstName());
            oldEmp.setLastName(updateEmployee.getLastName());
            oldEmp.setSalary(updateEmployee.getSalary());

            return oldEmp;
        }

        return null;

    }

    public boolean deleteEmployee(int id) {
        Employee emp = null;
        for (Employee employee : employeeList) {
            if (employee.getId() == id) {
                emp = employee;
            }
        }

        if (emp != null) {
            return employeeList.remove(emp);
        }

        return false;
    }

    public void listarConsola() {
        for (Employee employee : employeeList) {
            System.out.println(employee);
        }
    }

}
