package lk.ijse.holiday_hom.Model;

import lk.ijse.holiday_hom.Db.DbConnection;
import lk.ijse.holiday_hom.Dto.EmployeeArrivalDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeArrivalModel {
    public static boolean save(EmployeeArrivalDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();
        String sql = "INSERT INTO employee_arrival (emp_id, date, in_time, out_time, status) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, dto.getEmployeeId());
        pstm.setDate(2, Date.valueOf(dto.getDate()));
        pstm.setString(3, dto.getInTime());
        pstm.setString(4, dto.getOutTime());
        pstm.setString(5, dto.getStatus());

        return pstm.executeUpdate() > 0;
    }

    public static boolean update(EmployeeArrivalDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();
        String sql = "UPDATE employee_arrival SET date = ?, in_time = ?, out_time = ?, status = ? WHERE emp_id = ? AND date = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setDate(1, Date.valueOf(dto.getDate()));
        pstm.setString(2, dto.getInTime());
        pstm.setString(3, dto.getOutTime());
        pstm.setString(4, dto.getStatus());
        pstm.setString(5, dto.getEmployeeId());
        pstm.setDate(6, Date.valueOf(dto.getDate()));

        return pstm.executeUpdate() > 0;
    }

    public static boolean delete(String employeeId) throws SQLException {
        Connection connection = DbConnection.getConnection();
        String sql = "DELETE FROM employee_arrival WHERE emp_id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, employeeId);

        return pstm.executeUpdate() > 0;
    }

    public static List<EmployeeArrivalDto> getAll() throws SQLException {
        Connection connection = DbConnection.getConnection();
        String sql = "SELECT * FROM employee_arrival";
        ResultSet resultSet = connection.prepareStatement(sql).executeQuery();

        List<EmployeeArrivalDto> dtoList = new ArrayList<>();
        while (resultSet.next()) {
            dtoList.add(new EmployeeArrivalDto(
                    resultSet.getString("employee_id"),
                    resultSet.getDate("date").toString(),
                    resultSet.getString("in_time"),
                    resultSet.getString("out_time"),
                    resultSet.getString("status")
            ));
        }
        return dtoList;
    }

    public static EmployeeArrivalDto search(String employeeId) throws SQLException {
        Connection connection = DbConnection.getConnection();
        String sql = "SELECT * FROM employee_arrival WHERE emp_id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, employeeId);
        ResultSet resultSet = pstm.executeQuery();

        if (resultSet.next()) {
            return new EmployeeArrivalDto(
                    resultSet.getString("employee_id"),
                    resultSet.getDate("date").toString(),
                    resultSet.getString("in_time"),
                    resultSet.getString("out_time"),
                    resultSet.getString("status")
            );
        }
        return null;
    }

    public static boolean isExists(String employeeId, String date) throws SQLException {
        Connection connection = DbConnection.getConnection();
        String sql = "SELECT emp_id FROM employee_arrival WHERE emp_id = ? AND date = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, employeeId);
        pstm.setDate(2, Date.valueOf(date));
        ResultSet resultSet = pstm.executeQuery();

        return resultSet.next();
    }
}