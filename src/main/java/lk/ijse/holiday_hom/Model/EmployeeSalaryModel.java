package lk.ijse.holiday_hom.Model;

import lk.ijse.holiday_hom.Db.DbConnection;
import lk.ijse.holiday_hom.Dto.EmployeeSalaryDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeSalaryModel {
    public boolean saveSalary(EmployeeSalaryDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "INSERT INTO employee_salary VALUES(?,?,?,?,?,?,?,?)";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, dto.getSalaryId());
        pstm.setString(2, dto.getEmployeeId());
        pstm.setString(3, dto.getEmployeeName());
        pstm.setDouble(4, dto.getBasicSalary());
        pstm.setDouble(5, dto.getAllowances());
        pstm.setDouble(6, dto.getDeductions());
        pstm.setDouble(7, dto.getNetSalary());
        pstm.setTimestamp(8, Timestamp.valueOf(dto.getPaymentDate()));

        return pstm.executeUpdate() > 0;
    }

    public boolean updateSalary(EmployeeSalaryDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "UPDATE employee_salary SET emp_id=?, employee_name=?, basic_salary=?, allowances=?, deductions=?, net_salary=? WHERE salary_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, dto.getEmployeeId());
        pstm.setString(2, dto.getEmployeeName());
        pstm.setDouble(3, dto.getBasicSalary());
        pstm.setDouble(4, dto.getAllowances());
        pstm.setDouble(5, dto.getDeductions());
        pstm.setDouble(6, dto.getNetSalary());
        pstm.setString(7, dto.getSalaryId());

        return pstm.executeUpdate() > 0;
    }

    public boolean deleteSalary(String salaryId) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "DELETE FROM employee_salary WHERE salary_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, salaryId);

        return pstm.executeUpdate() > 0;
    }

    public EmployeeSalaryDto searchSalary(String salaryId) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM employee_salary WHERE salary_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, salaryId);

        ResultSet resultSet = pstm.executeQuery();

        if (resultSet.next()) {
            return new EmployeeSalaryDto(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getDouble(4),
                    resultSet.getDouble(5),
                    resultSet.getDouble(6),
                    resultSet.getDouble(7),
                    resultSet.getTimestamp(8).toLocalDateTime()
            );
        }
        return null;
    }

    public List<EmployeeSalaryDto> getAllSalaries() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM employee_salary";
        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet resultSet = pstm.executeQuery();
        List<EmployeeSalaryDto> dtoList = new ArrayList<>();

        while (resultSet.next()) {
            dtoList.add(new EmployeeSalaryDto(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getDouble(4),
                    resultSet.getDouble(5),
                    resultSet.getDouble(6),
                    resultSet.getDouble(7),
                    resultSet.getTimestamp(8).toLocalDateTime()
            ));
        }
        return dtoList;
    }

    public List<EmployeeSalaryDto> searchSalaries(String searchTerm) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM employee_salary WHERE emp_id LIKE ? OR employee_name LIKE ?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, "%" + searchTerm + "%");
        pstm.setString(2, "%" + searchTerm + "%");

        ResultSet resultSet = pstm.executeQuery();
        List<EmployeeSalaryDto> dtoList = new ArrayList<>();

        while (resultSet.next()) {
            dtoList.add(new EmployeeSalaryDto(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getDouble(4),
                    resultSet.getDouble(5),
                    resultSet.getDouble(6),
                    resultSet.getDouble(7),
                    resultSet.getTimestamp(8).toLocalDateTime()
            ));
        }
        return dtoList;
    }

    public String generateNextSalaryId() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT salary_id FROM employee_salary ORDER BY salary_id DESC LIMIT 1";
        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet resultSet = pstm.executeQuery();
        if (resultSet.next()) {
            String lastId = resultSet.getString(1);
            int num = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("S%03d", num);
        }
        return "S001";
    }

    public String getEmployeeName(String employeeId) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT name FROM employee WHERE emp_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, employeeId);

        ResultSet resultSet = pstm.executeQuery();
        if (resultSet.next()) {
            return resultSet.getString(1);
        }
        return null;
    }
}