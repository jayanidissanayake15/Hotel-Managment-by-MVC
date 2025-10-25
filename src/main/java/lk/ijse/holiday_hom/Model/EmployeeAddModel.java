package lk.ijse.holiday_hom.Model;

import lk.ijse.holiday_hom.Db.DbConnection;
import lk.ijse.holiday_hom.Dto.EmployeeAddDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeAddModel {
    public boolean saveEmployee(EmployeeAddDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "INSERT INTO employee VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, dto.getEmpId());
        pstm.setString(2, dto.getName());
        pstm.setString(3, dto.getNic());
        pstm.setString(4, dto.getContact());
        pstm.setString(5, dto.getEmail());
        pstm.setString(6, dto.getGender());
        pstm.setString(7, dto.getJobRole());
        pstm.setString(8, dto.getAddress());
        pstm.setDate(9, Date.valueOf(dto.getCreatedAt()));

        return pstm.executeUpdate() > 0;
    }

    public boolean updateEmployee(EmployeeAddDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "UPDATE employee SET name = ?, nic = ?, contact = ?, email = ?, " +
                "gender = ?, job_role = ?, address = ? WHERE emp_id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, dto.getName());
        pstm.setString(2, dto.getNic());
        pstm.setString(3, dto.getContact());
        pstm.setString(4, dto.getEmail());
        pstm.setString(5, dto.getGender());
        pstm.setString(6, dto.getJobRole());
        pstm.setString(7, dto.getAddress());
        pstm.setString(8, dto.getEmpId());

        return pstm.executeUpdate() > 0;
    }

    public boolean deleteEmployee(String empId) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "DELETE FROM employee WHERE emp_id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, empId);

        return pstm.executeUpdate() > 0;
    }

    public EmployeeAddDto searchEmployee(String searchTerm) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM employee WHERE nic = ? OR contact = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, searchTerm);
        pstm.setString(2, searchTerm);

        ResultSet resultSet = pstm.executeQuery();

        if (resultSet.next()) {
            return new EmployeeAddDto(
                    resultSet.getString("emp_id"),
                    resultSet.getString("name"),
                    resultSet.getString("nic"),
                    resultSet.getString("email"),
                    resultSet.getString("job_role"),
                    resultSet.getString("contact"),
                    resultSet.getString("gender"),
                    resultSet.getString("address"),
                    resultSet.getDate("created_at").toLocalDate()
            );
        }
        return null;
    }

    public List<EmployeeAddDto> getAllEmployees() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM employee";
        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet resultSet = pstm.executeQuery();
        List<EmployeeAddDto> dtoList = new ArrayList<>();

        while (resultSet.next()) {
            dtoList.add(new EmployeeAddDto(
                    resultSet.getString("emp_id"),
                    resultSet.getString("name"),
                    resultSet.getString("nic"),
                    resultSet.getString("email"),
                    resultSet.getString("job_role"),
                    resultSet.getString("contact"),
                    resultSet.getString("gender"),
                    resultSet.getString("address"),
                    resultSet.getDate("created_at").toLocalDate()
            ));
        }
        return dtoList;
    }

    public String generateNextEmpId() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT emp_id FROM employee ORDER BY emp_id DESC LIMIT 1";
        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet resultSet = pstm.executeQuery();
        if (resultSet.next()) {
            String lastId = resultSet.getString(1);
            int id = Integer.parseInt(lastId.replace("E", "")) + 1;
            return String.format("E%03d", id);
        }
        return "E001";
    }
}