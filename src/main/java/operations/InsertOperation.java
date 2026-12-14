package operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class InsertOperation {
	public static void insertRecord(Connection con, String tableName, List<String> columns, List<String> values) throws SQLException {

		String sql = "INSERT INTO " + tableName + " (" + String.join(", ", columns) + ", last_update)" + " VALUES (" + "?, ".repeat(values.size()) + "NOW())";
		
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			for(int i = 0; i < values.size(); i++) {
				ps.setString(i+1, values.get(i));
			}
			ps.executeUpdate();
		}
	}
}
