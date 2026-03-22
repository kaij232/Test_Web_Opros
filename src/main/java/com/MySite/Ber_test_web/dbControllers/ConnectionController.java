package com.MySite.Ber_test_web.dbControllers;

import lombok.extern.slf4j.Slf4j;

import java.sql.*;
import java.util.*;

@Slf4j
public class ConnectionController {

private Connection conn = null;

    public ConnectionController(){
    try {
        String url = "jdbc:postgresql://localhost:5432/webTestDB";
        String user = "postgres";
        String password = "admin";
        this.conn = DriverManager.getConnection(url, user, password);
    }catch (SQLException e){
        log.error("e: ", e);
    }
}

public Map<Long, ArrayList<ArrayList<String>>> getData() throws SQLException{
    Map<Long, ArrayList<ArrayList<String>>> data = new HashMap<>();

    String psqlREQ= "SELECT * FROM test_results";

    Statement st = conn.createStatement();
    ResultSet rs = st.executeQuery(psqlREQ);

    while(rs.next()){
        Long id = rs.getLong("t_res_id");
        ArrayList<String> q1List = getTableColomnSingleDataAsArrayList(rs, "question_1");
        ArrayList<String> q2 = getTableColomnDataAsArrayList(rs,"question_2");
        ArrayList<String> q3 = getTableColomnDataAsArrayList(rs,"question_3");
        ArrayList<String> q4List = getTableColomnSingleDataAsArrayList(rs, "question_4");
        ArrayList<String> q5 = getTableColomnDataAsArrayList(rs,"question_5");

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
private ArrayList<String> getTableColomnDataAsArrayList(ResultSet relulsSet, String colomnName) throws SQLException {
    return new ArrayList<>(Arrays.asList((String[]) relulsSet.getArray(colomnName).getArray()));
}
private ArrayList<String> getTableColomnSingleDataAsArrayList(ResultSet resultSet, String ColomnName) throws SQLException {
    String q1 = resultSet.getString(ColomnName);
    ArrayList<String> q1List = new ArrayList<>();
    q1List.add(q1);
    return q1List;
}
}
