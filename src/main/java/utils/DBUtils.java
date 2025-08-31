package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBUtils {

	private static final ThreadLocal<Connection> connection = new ThreadLocal<>();
	private static PreparedStatement stmt = null;
	private static ResultSet rs = null;

//	private static final String URL = "jdbc:postgresql://localhost:5432;"
//			+ "databaseName=travelmedicare;encrpt=false;trustServerCertificate=true";

	private static final String URL = "jdbc:postgresql://localhost:5432/travelmedicare";

	public static synchronized Connection establishConnection() throws SQLException {

		Connection conn = connection.get();

		try {
			if (conn == null || conn.isClosed()) {
				conn = DriverManager.getConnection(URL, "postgres", "password");
				connection.set(conn);
				System.out.println("Connection Established");
			}
		} catch (Exception e) {
			throw new SQLException("Database driver not found", e);
		}

		return connection.get();

	};

	public static synchronized String getTestDataForMethod(String methodName) throws SQLException {

		String testData = null;

		try {
			stmt = connection.get().prepareStatement("select * from " + "testcases where testmethod = ? and run = 1");
			stmt.setString(1, methodName);
			rs = stmt.executeQuery();

			if (rs.next()) {
				testData = rs.getString("TestData");
			}

		} catch (SQLException e) {

			throw new SQLException("Error retriving test data for method: " + methodName + e);

		} finally {

			// close result set and prepared statement manually to avoid memory leaks

			if (rs != null) {
				rs.close();
			}
			if (stmt != null) {
				stmt.close();
			}

		}

		return testData;

	};

	public static synchronized void closeConnection() {

		try {
			Connection conn = connection.get();
			if (conn == null || conn.isClosed()) {
				conn.close();
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			connection.remove();
		}

	};

}
