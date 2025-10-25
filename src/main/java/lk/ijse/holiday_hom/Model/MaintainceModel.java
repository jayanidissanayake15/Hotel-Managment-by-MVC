package lk.ijse.holiday_hom.Model;

import lk.ijse.holiday_hom.Db.DbConnection;
import lk.ijse.holiday_hom.Dto.MaintainceDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MaintainceModel {
    public boolean saveMaintenance(MaintainceDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "INSERT INTO maintenance (type, status, last_maintained_date, employee_name, room_number, action) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pstm.setString(1, dto.getType());
        pstm.setString(2, dto.getStatus());
        pstm.setDate(3, dto.getLastMaintainedDate());
        pstm.setString(4, dto.getEmployeeName());
        pstm.setString(5, dto.getRoomNumber());
        pstm.setString(6, dto.getAction());

        return pstm.executeUpdate() > 0;
    }

    public boolean updateMaintenance(MaintainceDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "UPDATE maintenance SET type = ?, status = ?, last_maintained_date = ?, employee_name = ?, room_number = ?, action = ? WHERE maintenance_id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, dto.getType());
        pstm.setString(2, dto.getStatus());
        pstm.setDate(3, dto.getLastMaintainedDate());
        pstm.setString(4, dto.getEmployeeName());
        pstm.setString(5, dto.getRoomNumber());
        pstm.setString(6, dto.getAction());
        pstm.setInt(7, dto.getMaintenanceId());

        return pstm.executeUpdate() > 0;
    }

    public boolean deleteMaintenance(int id) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "DELETE FROM maintenance WHERE maintenance_id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, id);

        return pstm.executeUpdate() > 0;
    }

    public MaintainceDto searchMaintenance(int id) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM maintenance WHERE maintenance_id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, id);

        ResultSet resultSet = pstm.executeQuery();

        if (resultSet.next()) {
            return new MaintainceDto(
                    resultSet.getInt("maintenance_id"),
                    resultSet.getString("type"),
                    resultSet.getString("status"),
                    resultSet.getDate("last_maintained_date"),
                    resultSet.getString("employee_name"),
                    resultSet.getString("room_number"),
                    resultSet.getString("action"),
                    resultSet.getTimestamp("date")
            );
        }
        return null;
    }

    public List<MaintainceDto> getAllMaintenance() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM maintenance";
        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet resultSet = pstm.executeQuery();
        List<MaintainceDto> list = new ArrayList<>();

        while (resultSet.next()) {
            list.add(new MaintainceDto(
                    resultSet.getInt("maintenance_id"),
                    resultSet.getString("type"),
                    resultSet.getString("status"),
                    resultSet.getDate("last_maintained_date"),
                    resultSet.getString("employee_name"),
                    resultSet.getString("room_number"),
                    resultSet.getString("action"),
                    resultSet.getTimestamp("date")
            ));
        }
        return list;
    }

    public List<MaintainceDto> searchMaintenance(String keyword) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM maintenance WHERE maintenance_id LIKE ? OR type LIKE ? OR status LIKE ? OR employee_name LIKE ? OR room_number LIKE ? OR action LIKE ?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        String searchPattern = "%" + keyword + "%";
        pstm.setString(1, searchPattern);
        pstm.setString(2, searchPattern);
        pstm.setString(3, searchPattern);
        pstm.setString(4, searchPattern);
        pstm.setString(5, searchPattern);
        pstm.setString(6, searchPattern);

        ResultSet resultSet = pstm.executeQuery();
        List<MaintainceDto> list = new ArrayList<>();

        while (resultSet.next()) {
            list.add(new MaintainceDto(
                    resultSet.getInt("maintenance_id"),
                    resultSet.getString("type"),
                    resultSet.getString("status"),
                    resultSet.getDate("last_maintained_date"),
                    resultSet.getString("employee_name"),
                    resultSet.getString("room_number"),
                    resultSet.getString("action"),
                    resultSet.getTimestamp("date")
            ));
        }
        return list;
    }
}