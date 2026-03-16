package com.MySite.Ber_test_web;

import com.MySite.Ber_test_web.dbControllers.ConnectionController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.*;
import java.util.ArrayList;
import java.util.Map;

@SpringBootApplication
public class BerTestWebApplication {

	public static void main(String[] args) throws SQLException {


		ConnectionController conn = new ConnectionController();
		Map<Long, ArrayList<ArrayList<String>>> data = conn.getData();
		System.out.println(data.toString());
//		final String url = "jdbc:postgresql://localhost:5432/testdb";
//		final String user = "postgres";
//		final String password = "admin";
//		Connection conn = null;
//		System.out.println("Before TRY");
//		try {
////			Class.forName("org.postgresql.Driver");
//			System.out.println("Before connection");
//
//			conn = DriverManager.getConnection(url, user, password);
//
//			if(conn != null){
//				System.out.println("Connection OK");
//				Statement st = conn.createStatement();
//				ResultSet rs = st.executeQuery("SELECT * FROM book");
//				while(rs.next()){
//					String id = rs.getString("book_id");
//					String name = rs.getString("book_name");
//					System.out.printf("ID: %1$s\nName:%2$s\n%n",id,name);
//				}
//
////				PreparedStatement pst = conn.prepareStatement("INSERT INTO book VALUES (?, ?);");
////				pst.setInt(1, LocalTime.now().getSecond());
////				pst.setString(2, "TESTBOOK");
////				pst.executeUpdate();
////				pst.close();
//				conn.close();
//			}
//			else{
//				System.out.println("Connection ERROR");
//			}
//			System.out.println("After connection");
//		}
//		catch (SQLException | Error e){
//			System.out.println(e);
//		}
//		System.out.println("After TRY");
        SpringApplication.run(BerTestWebApplication.class, args);
	}

}
