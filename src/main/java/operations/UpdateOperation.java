package operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class UpdateOperation {

    public static int updateRecord(Connection con, String tableName, List<String> columns, List<String> values) throws SQLException {
        String sql = "UPDATE " +tableName+" SET " + String.join(" = ?, ", columns.subList(1, columns.size())) + " = ?, last_update = NOW()" + " WHERE " +columns.get(0) + " = ?";
        
        try(PreparedStatement ps = con.prepareStatement(sql)){
        	int paramIndex = 1;
        	for(int i = 1; i < values.size(); i++) {
        		ps.setString(paramIndex++, values.get(i));
        		
        	}
        ps.setString(paramIndex, values.get(0));
        return ps.executeUpdate();
    }
}
}
