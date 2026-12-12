package com.example.employee_backend;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class EmployeeController {

    private final List<Map<String, String>> employees = new ArrayList<>(
        List.of(
            Map.of(
                "id", "1",
                "firstName", "Sandip",
                "lastName", "Perera",
                "email", "sandip@example.com"
            ),
            Map.of(
                "id", "2",
                "firstName", "Navod",
                "lastName", "Gunasinghe",
                "email", "navod@example.com"
            ),
            Map.of(
                "id", "3",
                "firstName", "Amara",
                "lastName", "Senarath",
                "email", "amara@example.com"
            )
        )
    );

    @GetMapping("/api/employees")
    public List<Map<String, String>> getEmployees() {
        return employees;
    }

    @GetMapping("/api/employees/{id}")
    public Map<String, String> getEmployeeById(@PathVariable String id) {
        return employees.stream()
            .filter(employee -> employee.get("id").equals(id))
            .findFirst()
            .orElse(null);
    }

    @PostMapping("/api/employees")
    public Map<String, String> addEmployee(
            @RequestBody Map<String, String> employee) {

        Map<String, String> newEmployee = new HashMap<>(employee);
        newEmployee.put("id", String.valueOf(
            employees.stream()
                .mapToInt(e -> Integer.parseInt(e.get("id")))
                .max()
                .orElse(0) + 1
        ));

        employees.add(newEmployee);
        return newEmployee;
    }

    @PutMapping("/api/employees/{id}")
    public Map<String, String> updateEmployee(
            @PathVariable String id,
            @RequestBody Map<String, String> employee) {

        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).get("id").equals(id)) {
                Map<String, String> updatedEmployee =
                    new HashMap<>(employee);

                updatedEmployee.put("id", id);
                employees.set(i, updatedEmployee);

                return updatedEmployee;
            }
        }

        return null;
    }

    @DeleteMapping("/api/employees/{id}")
    public String deleteEmployee(@PathVariable String id) {
        boolean removed = employees.removeIf(
            employee -> employee.get("id").equals(id)
        );

        return removed ? "Employee deleted successfully"
                       : "Employee not found";
    }
}