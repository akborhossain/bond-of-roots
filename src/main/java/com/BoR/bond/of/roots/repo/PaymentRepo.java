package com.BoR.bond.of.roots.repo;

import com.BoR.bond.of.roots.entities.PaymentTransaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class PaymentRepo {
    @Autowired
    private final JdbcTemplate jdbcTemplate;
    private SimpleJdbcCall createPayment;
    private SimpleJdbcCall updatePayment;
    private SimpleJdbcCall getPaymentByTransactionID;
    private SimpleJdbcCall searchPayment;

    public PaymentRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;

        this.createPayment = new SimpleJdbcCall(jdbcTemplate)
                .withSchemaName("payment")
                .withProcedureName("CreatePaymentTransaction")
                .returningResultSet("#result-set-1", new PaymentTransactionRowMapper());

        this.updatePayment = new SimpleJdbcCall(jdbcTemplate)
                .withSchemaName("payment")
                .withProcedureName("UpdatePaymentTransaction")
                .returningResultSet("#result-set-1", new PaymentTransactionRowMapper());

        this.getPaymentByTransactionID = new SimpleJdbcCall(jdbcTemplate)
                .withSchemaName("payment")
                .withProcedureName("GetPaymentByTransactionID")
                .declareParameters(
                        new SqlParameter("@TransactionID", Types.NVARCHAR)
                )
                .returningResultSet("result", new PaymentTransactionRowMapper());

        this.searchPayment = new SimpleJdbcCall(jdbcTemplate)
                .withSchemaName("payment")
                .withProcedureName("SearchPayment")
                .declareParameters(
                        new SqlParameter("@ColumnName", Types.NVARCHAR),
                        new SqlParameter("@Value", Types.NVARCHAR)
                )
                .returningResultSet("result", new PaymentTransactionRowMapper());
    }

    public PaymentTransaction create(PaymentTransaction payment) {
        Map<String, Object> inParams = new HashMap<>();
        inParams.put("MemberNo", payment.getMemberNo());
        inParams.put("PaymentDate", payment.getPaymentDate());
        inParams.put("PaymentMethod", payment.getPaymentMethod());
        inParams.put("TransactionID", payment.getTransactionId());
        inParams.put("Month", payment.getMonth());
        inParams.put("ReceiverMumber", payment.getReceiverMumber());
        inParams.put("Amount", payment.getAmount());
        inParams.put("RecipientMemberNo", payment.getRecipientMemberNo());

        Map<String, Object> result = createPayment.execute(inParams);

        @SuppressWarnings("unchecked")
        List<PaymentTransaction> transactions = (List<PaymentTransaction>) result.get("#result-set-1");
        return transactions.get(0);
    }

    public PaymentTransaction update(PaymentTransaction payment) {
        Map<String, Object> inParams = new HashMap<>();
        inParams.put("PaymentDate", payment.getPaymentDate());
        inParams.put("PaymentMethod", payment.getPaymentMethod());
        inParams.put("TransactionID", payment.getTransactionId());
        inParams.put("Month", payment.getMonth());
        inParams.put("ReceiverMumber", payment.getReceiverMumber());
        inParams.put("Amount", payment.getAmount());
        inParams.put("RecipientMemberNo", payment.getRecipientMemberNo());

        Map<String, Object> result = updatePayment.execute(inParams);

        @SuppressWarnings("unchecked")
        List<PaymentTransaction> transactions = (List<PaymentTransaction>) result.get("#result-set-1");
        return transactions.get(0);
    }

    public PaymentTransaction getByTransactionID(String transactionId) {
        Map<String, Object> result = getPaymentByTransactionID.execute(Map.of("TransactionID", transactionId));

        @SuppressWarnings("unchecked")
        List<PaymentTransaction> transactions = (List<PaymentTransaction>) result.get("result");
        return transactions.isEmpty() ? null : transactions.get(0);
    }

    public List<PaymentTransaction> search(String columnName, String value) {
        Map<String, Object> inParams = new HashMap<>();
        inParams.put("ColumnName", columnName);
        inParams.put("Value", value);

        Map<String, Object> result = searchPayment.execute(inParams);


        @SuppressWarnings("unchecked")
        List<PaymentTransaction> transactions = (List<PaymentTransaction>) result.get("result");
        return transactions;
    }

    private static class PaymentTransactionRowMapper implements RowMapper<PaymentTransaction> {
        @Override
        public PaymentTransaction mapRow(ResultSet rs, int rowNum) throws SQLException {
            PaymentTransaction p = new PaymentTransaction();
            p.setId(rs.getLong("Id"));
            p.setMemberNo(rs.getString("MemberNo"));
            java.sql.Date paymentDate = rs.getDate("PaymentDate");
            if (paymentDate != null) p.setPaymentDate(paymentDate.toLocalDate());
            p.setPaymentMethod(rs.getString("PaymentMethod"));
            p.setTransactionId(rs.getString("TransactionID"));
            p.setMonth(rs.getString("Month"));
            p.setReceiverMumber(rs.getString("ReceiverMumber"));
            p.setAmount(rs.getBigDecimal("Amount"));
            p.setRecipientMemberNo(rs.getString("RecipientMemberNo"));
            java.sql.Timestamp created = rs.getTimestamp("CreatedAt");
            if (created != null) p.setCreatedAt(created.toLocalDateTime());
            return p;
        }
    }
}
