package operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class UpdateOperation {

    public static int updateRecord(Connection con, String tableName, List<String> columns, List<String> values) throws SQLException {
        int pkCount =  1;

        StringBuilder sql = new StringBuilder("UPDATE ").append(tableName).append(" SET ");
        for (int i = pkCount; i < columns.size(); i++) {
            sql.append(columns.get(i)).append(" = ?");
            if (i < columns.size() - 1) {
                sql.append(", ");
            }
        }

        sql.append(" WHERE ");
        for (int i = 0; i < pkCount; i++) {
            sql.append(columns.get(i)).append(" = ?");
            if (i < pkCount - 1) {
                sql.append(" AND ");
            }
        }

        try (PreparedStatement ps = con.prepareStatement(sql.toString())) {
        	LocalDateTime date = LocalDateTime.now();  
        	int paramIndex = 1;
            for (int i = pkCount; i < values.size(); i++) {
                String value = values.get(i);
                if (value == null || value.equalsIgnoreCase("null")) {
                    ps.setNull(paramIndex++, Types.VARCHAR);
                } else {
                    ps.setString(paramIndex++, value);
                }
            }
            
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String formattedDateTime = date.format(formatter);

            for (int i = 0; i < pkCount; i++) {
                ps.setString(paramIndex++, values.get(i));
                ps.setObject(values.size()-1, formattedDateTime);
            }

            return ps.executeUpdate();
        }
    }
}
