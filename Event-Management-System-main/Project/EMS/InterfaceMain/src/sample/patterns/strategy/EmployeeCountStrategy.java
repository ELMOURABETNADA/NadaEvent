package sample.patterns.strategy;

import sample.utils.Globals;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class EmployeeCountStrategy implements StatisticsStrategy {
    @Override
    public double calculateStatistics() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/" + Globals.getDb_name(),
                Globals.getDb_username(),
                Globals.getDb_pass()
            );
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as count FROM employees");
            if (rs.next()) {
                return rs.getDouble("count");
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public String getStatisticsType() {
        return "Total Employees";
    }
} 