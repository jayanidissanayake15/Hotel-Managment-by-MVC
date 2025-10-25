package lk.ijse.holiday_hom.Model;

import lk.ijse.holiday_hom.Db.DbConnection;
import lk.ijse.holiday_hom.Dto.RoomServiceDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomServiceModel {

    public String getLastServiceId() throws SQLException {
        String sql = "SELECT service_id FROM Service ORDER BY service_id DESC LIMIT 1";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement pstm = con.prepareStatement(sql);
             ResultSet rs = pstm.executeQuery()) {

            if (rs.next()) {
                return rs.getString(1);
            }
        }
        return null;
    }


    public static boolean save(RoomServiceDTO dto) throws SQLException {
        String sql = "INSERT INTO Service (service_id, service_type, status, id, visitor_id, room_number) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stm = DbConnection.getConnection().prepareStatement(sql)) {
            stm.setString(1, dto.getServiceId());
            stm.setString(2, dto.getServiceType());
            stm.setString(3, dto.getStatus());
            stm.setString(4, dto.getEmployeeId());
            stm.setString(5, dto.getVisitorId());
            stm.setString(6, dto.getRoomNumber());
            return stm.executeUpdate() > 0;
        }
    }

    public static boolean update(RoomServiceDTO dto) throws SQLException {
        String sql = "UPDATE Service SET service_type=?, status=?, id=?, visitor_id=?, room_number=? WHERE service_id=?";
        try (PreparedStatement stm = DbConnection.getConnection().prepareStatement(sql)) {
            stm.setString(1, dto.getServiceType());
            stm.setString(2, dto.getStatus());
            stm.setString(3, dto.getEmployeeId());
            stm.setString(4, dto.getVisitorId());
            stm.setString(5, dto.getRoomNumber());
            stm.setString(6, dto.getServiceId());
            return stm.executeUpdate() > 0;
        }
    }

    public static boolean delete(String id) throws SQLException {
        String sql = "DELETE FROM Service WHERE service_id=?";
        try (PreparedStatement stm = DbConnection.getConnection().prepareStatement(sql)) {
            stm.setString(1, id);
            return stm.executeUpdate() > 0;
        }
    }

    public static RoomServiceDTO search(String id) throws SQLException {
        String sql = "SELECT * FROM Service WHERE service_id=?";
        try (PreparedStatement stm = DbConnection.getConnection().prepareStatement(sql)) {
            stm.setString(1, id);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                return new RoomServiceDTO(
                        rs.getString("service_id"),
                        rs.getString("service_type"),
                        rs.getString("status"),
                        rs.getString("id"),
                        rs.getString("visitor_id"),
                        rs.getString("room_number"),
                        rs.getTimestamp("service")
                );
            }
        }
        return null;
    }

    public static List<RoomServiceDTO> getAll() throws SQLException {
        List<RoomServiceDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM Service";
        try (Statement stm = DbConnection.getConnection().createStatement();
             ResultSet rs = stm.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new RoomServiceDTO(
                        rs.getString("service_id"),
                        rs.getString("service_type"),
                        rs.getString("status"),
                        rs.getString("id"),
                        rs.getString("visitor_id"),
                        rs.getString("room_number"),
                        rs.getTimestamp("service")
                ));
            }
        }
        return list;
    }
}
