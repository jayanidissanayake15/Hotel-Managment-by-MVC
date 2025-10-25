package lk.ijse.holiday_hom.Model;

import lk.ijse.holiday_hom.Db.DbConnection;
import lk.ijse.holiday_hom.Dto.RoomAllPageDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomAllModel {
    public static boolean saveRoom(RoomAllPageDTO dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "INSERT INTO room (room_number, room_type, facility, maximum_occupancy, room_rate, status) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstm = connection.prepareStatement(sql)) {
            pstm.setString(1, dto.getRoomNumber());
            pstm.setString(2, dto.getRoomType());
            pstm.setString(3, dto.getFacility());
            pstm.setInt(4, dto.getMaxOccupancy());
            pstm.setDouble(5, dto.getRoomRate());
            pstm.setString(6, dto.getRoomStatus());

            return pstm.executeUpdate() > 0;
        }
    }

    public static boolean updateRoom(RoomAllPageDTO dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "UPDATE room SET room_type=?, facility=?, maximum_occupancy=?, room_rate=?, status=? WHERE room_number=?";

        try (PreparedStatement pstm = connection.prepareStatement(sql)) {
            pstm.setString(1, dto.getRoomType());
            pstm.setString(2, dto.getFacility());
            pstm.setInt(3, dto.getMaxOccupancy());
            pstm.setDouble(4, dto.getRoomRate());
            pstm.setString(5, dto.getRoomStatus());
            pstm.setString(6, dto.getRoomNumber());

            return pstm.executeUpdate() > 0;
        }
    }

    public static boolean deleteRoom(String roomNumber) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "DELETE FROM room WHERE room_number=?";

        try (PreparedStatement pstm = connection.prepareStatement(sql)) {
            pstm.setString(1, roomNumber);
            return pstm.executeUpdate() > 0;
        }
    }

    public static List<RoomAllPageDTO> getAllRooms() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM room ORDER BY room_number";

        try (PreparedStatement pstm = connection.prepareStatement(sql);
             ResultSet rs = pstm.executeQuery()) {

            List<RoomAllPageDTO> roomList = new ArrayList<>();

            while (rs.next()) {
                roomList.add(new RoomAllPageDTO(
                        rs.getString("room_number"),
                        rs.getString("room_type"),
                        rs.getString("facility"),
                        rs.getInt("maximum_occupancy"),
                        rs.getDouble("room_rate"),
                        rs.getString("status"),
                        rs.getTimestamp("room_add_date").toLocalDateTime()
                ));
            }
            return roomList;
        }
    }

    public static boolean isRoomNumberExists(String roomNumber) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT room_number FROM room WHERE room_number = ?";

        try (PreparedStatement pstm = connection.prepareStatement(sql)) {
            pstm.setString(1, roomNumber);
            try (ResultSet rs = pstm.executeQuery()) {
                return rs.next();
            }
        }
    }
}