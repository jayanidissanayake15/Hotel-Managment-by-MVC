package lk.ijse.holiday_hom.Model;

import lk.ijse.holiday_hom.Dto.BookingDto;
import lk.ijse.holiday_hom.Db.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingModel {
    public boolean saveBooking(BookingDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "INSERT INTO bookings VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, dto.getBookingId());
        pstm.setString(2, dto.getVisitorId());
        pstm.setDate(3, Date.valueOf(dto.getBookingDate()));
        pstm.setString(4, dto.getBookingStatus());
        pstm.setString(5, dto.getRoomNumber());
        pstm.setInt(6, dto.getMemberCount());
        pstm.setString(7, dto.getPromotionId());
        pstm.setDate(8, Date.valueOf(dto.getCheckinDate()));
        pstm.setString(9, dto.getCheckinTime());
        pstm.setDate(10, Date.valueOf(dto.getCheckoutDate()));
        pstm.setString(11, dto.getCheckoutTime());
        pstm.setString(12, dto.getPaymentStatus());
        pstm.setDouble(13, dto.getPaymentAmount());

        return pstm.executeUpdate() > 0;
    }

    public boolean updateBooking(BookingDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "UPDATE bookings SET visitor_id=?, booking_date=?, booking_status=?, room_number=?, " +
                "member_count=?, promotion_id=?, checkin_date=?, checkin_time=?, checkout_date=?, " +
                "checkout_time=?, payment_status=?, payment_amount=? WHERE booking_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, dto.getVisitorId());
        pstm.setDate(2, Date.valueOf(dto.getBookingDate()));
        pstm.setString(3, dto.getBookingStatus());
        pstm.setString(4, dto.getRoomNumber());
        pstm.setInt(5, dto.getMemberCount());
        pstm.setString(6, dto.getPromotionId());
        pstm.setDate(7, Date.valueOf(dto.getCheckinDate()));
        pstm.setString(8, dto.getCheckinTime());
        pstm.setDate(9, Date.valueOf(dto.getCheckoutDate()));
        pstm.setString(10, dto.getCheckoutTime());
        pstm.setString(11, dto.getPaymentStatus());
        pstm.setDouble(12, dto.getPaymentAmount());
        pstm.setString(13, dto.getBookingId());

        return pstm.executeUpdate() > 0;
    }

    public boolean deleteBooking(String bookingId) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "DELETE FROM bookings WHERE booking_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, bookingId);

        return pstm.executeUpdate() > 0;
    }

    public BookingDto searchBooking(String bookingId) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM bookings WHERE booking_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, bookingId);

        ResultSet resultSet = pstm.executeQuery();

        if (resultSet.next()) {
            return new BookingDto(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getDate(3).toLocalDate(),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getInt(6),
                    resultSet.getString(7),
                    resultSet.getDate(8).toLocalDate(),
                    resultSet.getString(9),
                    resultSet.getDate(10).toLocalDate(),
                    resultSet.getString(11),
                    resultSet.getString(12),
                    resultSet.getDouble(13)
            );
        }
        return null;
    }

    public List<BookingDto> getAllBookings() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM bookings";
        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet resultSet = pstm.executeQuery();
        List<BookingDto> list = new ArrayList<>();

        while (resultSet.next()) {
            list.add(new BookingDto(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getDate(3).toLocalDate(),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getInt(6),
                    resultSet.getString(7),
                    resultSet.getDate(8).toLocalDate(),
                    resultSet.getString(9),
                    resultSet.getDate(10).toLocalDate(),
                    resultSet.getString(11),
                    resultSet.getString(12),
                    resultSet.getDouble(13)
            ));
        }
        return list;
    }

    public String generateNextBookingId() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT booking_id FROM bookings ORDER BY booking_id DESC LIMIT 1";
        ResultSet resultSet = connection.prepareStatement(sql).executeQuery();

        if (resultSet.next()) {
            String lastId = resultSet.getString(1);
            int nextId = Integer.parseInt(lastId.replace("B", "")) + 1;
            return String.format("B%03d", nextId);
        }
        return "B001";
    }
}