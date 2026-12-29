package com.debuggeandoideas.optional;

import java.util.Optional;

public class OptionalDemo {


    record Employee(String name, String email) {}

    record Email(String address) {}


    static Optional<Email> findEmail(Employee employee) {
        if (employee.email() == null || employee.email().isBlank()) {
            return Optional.empty();
        }
        return Optional.of(new Email(employee.email()));
    }


    public static void main(String[] args) {
        Optional<Employee> employeeOpt =
                Optional.of(new Employee("Carmen", "carmen@example.com"));

        // Obtener nombre
        String name = employeeOpt.map(Employee::name).get();
        System.out.println(name);

        // Obtener email
        String email = employeeOpt.map(Employee::email).get();
        System.out.println(email);


    }
}
