package lk.ijse.holiday_hom.Model;

import lk.ijse.holiday_hom.Db.DbConnection;
import lk.ijse.holiday_hom.Dto.InvoiceDto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InvoiceModel {
    public boolean saveInvoice(InvoiceDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "INSERT INTO invoice VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, dto.getInvoiceNumber());
        pstm.setString(2, dto.getBookingId());
        pstm.setString(3, dto.getVisitorId());
        pstm.setString(4, dto.getServiceId());
        pstm.setDate(5, java.sql.Date.valueOf(dto.getIssueDate()));
        pstm.setDate(6, java.sql.Date.valueOf(dto.getDueDate()));
        pstm.setString(7, dto.getPaymentStatus());
        pstm.setDouble(8, dto.getTotalAmount());

        return pstm.executeUpdate() > 0;
    }

    public boolean updateInvoice(InvoiceDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "UPDATE invoice SET booking_id = ?, visitor_id = ?, service_id = ?, issue_date = ?, due_date = ?, payment_status = ?, total_amount = ? WHERE invoice_number = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, dto.getBookingId());
        pstm.setString(2, dto.getVisitorId());
        pstm.setString(3, dto.getServiceId());
        pstm.setDate(4, java.sql.Date.valueOf(dto.getIssueDate()));
        pstm.setDate(5, java.sql.Date.valueOf(dto.getDueDate()));
        pstm.setString(6, dto.getPaymentStatus());
        pstm.setDouble(7, dto.getTotalAmount());
        pstm.setString(8, dto.getInvoiceNumber());

        return pstm.executeUpdate() > 0;
    }

    public boolean deleteInvoice(String invoiceNumber) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "DELETE FROM invoice WHERE invoice_number = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, invoiceNumber);

        return pstm.executeUpdate() > 0;
    }

    public InvoiceDto searchInvoice(String invoiceNumber) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM invoice WHERE invoice_number = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, invoiceNumber);

        ResultSet resultSet = pstm.executeQuery();

        if (resultSet.next()) {
            return new InvoiceDto(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getDate(5).toLocalDate(),
                    resultSet.getDate(6).toLocalDate(),
                    resultSet.getString(7),
                    resultSet.getDouble(8)
            );
        }
        return null;
    }

    public List<InvoiceDto> getAllInvoices() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM invoice";
        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet resultSet = pstm.executeQuery();
        List<InvoiceDto> dtoList = new ArrayList<>();

        while (resultSet.next()) {
            dtoList.add(new InvoiceDto(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getDate(5).toLocalDate(),
                    resultSet.getDate(6).toLocalDate(),
                    resultSet.getString(7),
                    resultSet.getDouble(8))
            );
        }
        return dtoList;
    }

    public List<String> getAllBookingIds() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT booking_id FROM booking";
        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet resultSet = pstm.executeQuery();
        List<String> ids = new ArrayList<>();

        while (resultSet.next()) {
            ids.add(resultSet.getString(1));
        }
        return ids;
    }

    public List<String> getAllVisitorIds() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT visitor_id FROM visitor";
        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet resultSet = pstm.executeQuery();
        List<String> ids = new ArrayList<>();

        while (resultSet.next()) {
            ids.add(resultSet.getString(1));
        }
        return ids;
    }

    public List<String> getAllServiceIds() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT service_id FROM service";
        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet resultSet = pstm.executeQuery();
        List<String> ids = new ArrayList<>();

        while (resultSet.next()) {
            ids.add(resultSet.getString(1));
        }
        return ids;
    }
}