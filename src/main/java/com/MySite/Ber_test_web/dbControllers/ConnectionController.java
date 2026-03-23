package com.MySite.Ber_test_web.dbControllers;

import lombok.extern.slf4j.Slf4j;

import java.sql.*;
import java.util.*;

@Slf4j
public class ConnectionController {

private Connection conn = null;
private String tableName = "test_results";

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

    String psqlREQ= "SELECT * FROM " + tableName;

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

public void deleteResult(Long id) throws SQLException {
        String PSQLRequest = "BEGIN;\nDELETE FROM " + tableName + " WHERE t_res_id=" + id.toString() + ";\nCOMMIT;";
        ResultSet rs = conn.createStatement().executeQuery(PSQLRequest);
}

public void sendResult(Long id, ArrayList<ArrayList<String>> data) throws SQLException {

    String PSQLRequest = sendRequestGenerate(id, data);
    ResultSet rs = conn.createStatement().executeQuery(PSQLRequest);
//    System.out.println(PSQLRequest);
//    return true;
}

private String sendRequestGenerate(Long id, ArrayList<ArrayList<String>> data){
    StringBuilder PSQLRequest = new StringBuilder();
    PSQLRequest.append("INSERT INTO ").append(tableName).append(" VALUES (");
    PSQLRequest.append(id).append(", ");

    for (ArrayList<String> datum : data) {
        if (datum.size() == 1) {
            PSQLRequest.append("'").append(datum.getFirst()).append("', ");
        }
        else{
            PSQLRequest.append("ARRAY[");
            for(String SupResp : datum){
                PSQLRequest.append("'").append(SupResp).append("', ");
            }
            PSQLRequest = deleteLastNElements(2, PSQLRequest);
            PSQLRequest.append("], ");
        }
    }
    PSQLRequest = deleteLastNElements(2, PSQLRequest);
    PSQLRequest.append(");");
    return PSQLRequest.toString();
}

private StringBuilder deleteLastNElements(int n, StringBuilder str){
        str.delete(str.length()-n, str.length());
        return str;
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
