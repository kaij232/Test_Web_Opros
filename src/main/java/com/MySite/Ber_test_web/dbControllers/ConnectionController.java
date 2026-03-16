package com.MySite.Ber_test_web.dbControllers;

import lombok.extern.slf4j.Slf4j;

import java.sql.*;
import java.util.*;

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
public Map<Long, ArrayList<ArrayList<String>>> getData() throws SQLException{
    Map<Long, ArrayList<ArrayList<String>>> data = new HashMap<>();

    String psqlREQ= "SELECT * FROM terehova_results";

    Statement st = conn.createStatement();
    ResultSet rs = st.executeQuery(psqlREQ);

    while(rs.next()){
        Long id = rs.getLong("t_res_id");
        String q1 = rs.getString("question_1");
        ArrayList<String> q1List = new ArrayList<>();
        q1List.add(q1);
        ArrayList<String> q2 = new ArrayList<>(Arrays.asList((String[]) rs.getArray("question_2").getArray()));
        ArrayList<String> q3 = new ArrayList<>(Arrays.asList((String[]) rs.getArray("question_3").getArray()));
        String q4 = rs.getString("question_4");
        ArrayList<String> q4List = new ArrayList<>();
        q4List.add(q4);
        ArrayList<String> q5 = new ArrayList<>(Arrays.asList((String[]) rs.getArray("question_5").getArray()));

        ArrayList<ArrayList<String>> UserResponse = new ArrayList<>();
        UserResponse.add(q1List);
        UserResponse.add(q2);
        UserResponse.add(q3);
        UserResponse.add(q4List);
        UserResponse.add(q5);

        data.put(id, UserResponse);
    }

    return data;
}

}
