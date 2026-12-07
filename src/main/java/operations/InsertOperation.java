package operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class InsertOperation {
	public static void insertRecord(Connection con, String tableName, List<String> columns, List<String> values) throws SQLException {

		
		
		StringBuilder sql = new StringBuilder("INSERT INTO ").append(tableName).append(" (");
		for(int i = 0; i < columns.size(); i++) {
			sql.append(columns.get(i));
			if(i < columns.size() - 1)
				sql.append(", ");
		}
		
		
		sql.append(") VALUES (");
		for(int i = 0; i < values.size(); i++) {
			sql.append(i == 0 ? "?" : ", ?");
		}
		sql.append(")");
		
		LocalDateTime myDateObj = LocalDateTime.now();  
	    DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");  
	    
	    String formattedDate = myDateObj.format(myFormatObj);
		
		try (PreparedStatement ps = con.prepareStatement(sql.toString())){
			
			String date = "INSERT INTO" +tableName+" (last_update) VALUES (?)";
				
			
			for(int i = 0; i < values.size(); i++) {
				ps.setString(i+1, values.get(i));
				ps.setDate(values.get(i), date);
			}
			ps.executeUpdate();
		}
	}
}
