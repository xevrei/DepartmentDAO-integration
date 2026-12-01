package app;

import models.Department;
import models.Personnel;
import java.time.LocalDate;

import dao.DepartmentDAO;
import dao.PersonnelDAO;

import java.sql.Connection;
import java.sql.SQLException;
import database.DatabaseConnection;
import database.DatabaseInitializer;

/**
 * Main entry point.
 *
 * <p>
 * Sample usage of Personnel class.
 * </p>
 *
 * @author CSCC 20 class of 2026-2027 // DAO of Dept. made by Xavier Llosa
 * @version 1.0
 */
public class Main {

    public static void main(String[] args) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            DatabaseInitializer.initialize(conn);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }


        DepartmentDAO dao = new DepartmentDAO();

        Department itDepartment = new Department("IT", "Information Technology");
        Department hrDepartment = new Department("HR", "Human Resources");
        Department financDepartment = new Department("Finance", "Finance");
        Department sixseven = new Department("sixseven", "hehe");
        
        Department[] departmentarray = {itDepartment, hrDepartment, financDepartment, sixseven};
    


    }
}