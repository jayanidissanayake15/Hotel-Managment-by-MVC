package lk.ijse.my_last_only_last.Model;

import lk.ijse.my_last_only_last.Db.DbConnection;
import lk.ijse.my_last_only_last.Dto.VisitorPageDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VisitorModel {
    public static String generateNextVisitorId() throws SQLException {
        Connection con = DbConnection.getConnection();
        String sql = "SELECT visitor_id FROM Visitor ORDER BY visitor_id DESC LIMIT 1";
        ResultSet rs = con.createStatement().executeQuery(sql);

        if (rs.next()) {
            String lastId = rs.getString(1); // V001
            int num = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("V%03d", num);
        }
        return "V001";
    }

    public static boolean saveVisitor(VisitorPageDto dto) throws SQLException {
        String sql = "INSERT INTO Visitor (visitor_id, full_name, contact, email, nic, address) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement stm = DbConnection.getConnection().prepareStatement(sql);
        stm.setString(1, dto.getId());
        stm.setString(2, dto.getName());
        stm.setString(3, dto.getContact());
        stm.setString(4, dto.getEmail());
        stm.setString(5, dto.getNic());
        stm.setString(6, dto.getAddress());
        return stm.executeUpdate() > 0;
    }

    public static List<VisitorPageDto> getAllVisitor() throws SQLException {
        List<VisitorPageDto> list = new ArrayList<>();
        ResultSet rs = DbConnection.getConnection().createStatement().executeQuery("SELECT * FROM Visitor");
        while (rs.next()) {
            list.add(new VisitorPageDto(
                    rs.getString("visitor_id"),
                    rs.getString("full_name"),
                    rs.getString("contact"),
                    rs.getString("nic"),
                    rs.getString("email"),
                    rs.getString("address"),
                    rs.getTimestamp("dateCreated").toLocalDateTime()
            ));
        }
        return list;
    }

    public static boolean updateVisitor(VisitorPageDto dto) throws SQLException {
        String sql = "UPDATE Visitor SET full_name=?, contact=?, email=?, nic=?, address=? WHERE visitor_id=?";
        PreparedStatement stm = DbConnection.getConnection().prepareStatement(sql);
        stm.setString(1, dto.getName());
        stm.setString(2, dto.getContact());
        stm.setString(3, dto.getEmail());
        stm.setString(4, dto.getNic());
        stm.setString(5, dto.getAddress());
        stm.setString(6, dto.getId());
        return stm.executeUpdate() > 0;
    }

    public static boolean deleteVisitor(String id) throws SQLException {
        String sql = "DELETE FROM Visitor WHERE visitor_id=?";
        PreparedStatement stm = DbConnection.getConnection().prepareStatement(sql);
        stm.setString(1, id);
        return stm.executeUpdate() > 0;
    }
}