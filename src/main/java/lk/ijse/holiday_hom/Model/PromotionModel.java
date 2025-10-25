package lk.ijse.holiday_hom.Model;

import lk.ijse.holiday_hom.Db.DbConnection;
import lk.ijse.holiday_hom.Dto.PromotionDto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PromotionModel {
    public boolean savePromotion(PromotionDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "INSERT INTO promotions VALUES(?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, dto.getPromotionId());
        pstm.setString(2, dto.getPromotionName());
        pstm.setDouble(3, dto.getDiscountRate());
        pstm.setString(4, String.valueOf(dto.getValidityPeriod()));
        pstm.setString(5, dto.getBookingId());
        pstm.setString(6, dto.getVisitorId());
        pstm.setString(7, String.valueOf(LocalDate.now()));

        return pstm.executeUpdate() > 0;
    }

    public boolean updatePromotion(PromotionDto dto) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "UPDATE promotions SET promotion_name = ?, discount_rate = ?, validity_period = ?, booking_id = ?, visitor_id = ? WHERE promotion_id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, dto.getPromotionName());
        pstm.setDouble(2, dto.getDiscountRate());
        pstm.setString(3, String.valueOf(dto.getValidityPeriod()));
        pstm.setString(4, dto.getBookingId());
        pstm.setString(5, dto.getVisitorId());
        pstm.setString(6, dto.getPromotionId());

        return pstm.executeUpdate() > 0;
    }

    public boolean deletePromotion(String promotionId) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "DELETE FROM promotions WHERE promotion_id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, promotionId);

        return pstm.executeUpdate() > 0;
    }

    public PromotionDto searchPromotion(String promotionId) throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM promotions WHERE promotion_id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setString(1, promotionId);

        ResultSet resultSet = pstm.executeQuery();

        if (resultSet.next()) {
            return new PromotionDto(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getDouble(3),
                    LocalDate.parse(resultSet.getString(4)),
                    resultSet.getString(5),
                    resultSet.getString(6),
                    LocalDate.parse(resultSet.getString(7))
            );
        }
        return null;
    }

    public List<PromotionDto> getAllPromotions() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT * FROM promotions";
        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet resultSet = pstm.executeQuery();
        List<PromotionDto> dtoList = new ArrayList<>();

        while (resultSet.next()) {
            dtoList.add(new PromotionDto(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getDouble(3),
                    LocalDate.parse(resultSet.getString(4)),
                    resultSet.getString(5),
                    resultSet.getString(6),
                    LocalDate.parse(resultSet.getString(7))
            ));
        }
        return dtoList;
    }

    public String generateNextPromotionId() throws SQLException {
        Connection connection = DbConnection.getConnection();

        String sql = "SELECT promotion_id FROM promotions ORDER BY promotion_id DESC LIMIT 1";
        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet resultSet = pstm.executeQuery();

        if (resultSet.next()) {
            String lastId = resultSet.getString(1);
            int num = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("P%03d", num);
        }
        return "P001";
    }
}