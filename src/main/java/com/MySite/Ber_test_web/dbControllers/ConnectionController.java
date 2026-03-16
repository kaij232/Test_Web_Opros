package com.MySite.Ber_test_web.dbControllers;

import lombok.extern.slf4j.Slf4j;

import java.sql.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
public class ConnectionController {

private Connection conn = null;

private final String url = "jdbc:postgresql://localhost:5432/testdb";
private final String user = "postgres";
private final String password = "admin";

public ConnectionController(){
    try {
        this.conn = DriverManager.getConnection(url, user, password);
    }catch (SQLException e){
        log.error("e: ", e);
    }
}
public Map<Long, List<String>> getData() throws SQLException{
    Map<Long, List<String>> data = new HashMap<>();

    String psqlREQ= "SELECT * FROM terehova_results";

    Statement st = conn.createStatement();
    ResultSet rs = st.executeQuery(psqlREQ);

    while(rs.next()){
        Long id = rs.getLong("t_res_id");
        String q1 = rs.getString("question_1");
    }

    return data;
}

}
