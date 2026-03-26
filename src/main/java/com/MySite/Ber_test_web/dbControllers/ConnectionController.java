package com.MySite.Ber_test_web.dbControllers;

import lombok.extern.slf4j.Slf4j;

import java.sql.*;
import java.util.*;

@Slf4j
public class ConnectionController {

private static Connection conn = null;
private static final String tableName = "test_results";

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

public ArrayList<ArrayList<ArrayList<String>>> getData() throws SQLException{
    ArrayList<ArrayList<ArrayList<String>>> data = new ArrayList<ArrayList<ArrayList<String>>>();

    String psqlREQ= "SELECT * FROM " + tableName;

    Statement st = conn.createStatement();
    ResultSet rs = st.executeQuery(psqlREQ);

    while(rs.next()){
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

        data.add(UserResponse);
    }

    return data;
}

//public void deleteRes(Long id) throws SQLException {
//        PreparedStatement PSQLRequest = DeleteRequestGenerate(id);
//        PSQLRequest.executeUpdate();
//        PSQLRequest.close();
//}

//private PreparedStatement DeleteRequestGenerate(Long id) throws SQLException {
//        PreparedStatement PSQLRequest = conn.prepareStatement("DELETE FROM " + tableName + " WHERE t_res_id = ?");
//        PSQLRequest.setLong(1, id);
//        return PSQLRequest;
//}

private static void sendResult_(ArrayList<ArrayList<String>> data) throws SQLException {

    PreparedStatement PSQLRequest = sendRequestGenerate(data);
    PSQLRequest.executeUpdate();
    PSQLRequest.close();
}

public void sendResult(String q1_, ArrayList<String> q2, ArrayList<String> q3, String q4_, ArrayList<String> q5) throws SQLException {
        ArrayList<String> q1 = new ArrayList<String>();
        q1.add(q1_);
        ArrayList<String> q4 = new ArrayList<String>();
        q4.add(q4_);
        ArrayList<ArrayList<String>> q = new ArrayList<ArrayList<String>>();
        q.add(q1);
        q.add(q2);
        q.add(q3);
        q.add(q4);
        q.add(q5);
        sendResult_(q);
}

private static PreparedStatement sendRequestGenerate(ArrayList<ArrayList<String>> data) throws SQLException {
    PreparedStatement PSQLRequest = conn.prepareStatement(("INSERT INTO " + tableName + " VALUES (?,?,?,?,?);"));
    System.out.println(data.getFirst().getFirst());
    PSQLRequest.setString(1, data.getFirst().getFirst());
    System.out.println(data.get(1).toString());
    PSQLRequest.setArray(2, conn.createArrayOf("TEXT", data.get(1).toArray()));
    System.out.println(data.get(2).toString());
    PSQLRequest.setArray(3, conn.createArrayOf("TEXT", data.get(2).toArray()));
    System.out.println(data.get(3).getFirst());
    PSQLRequest.setString(4, data.get(3).getFirst());
    System.out.println(data.get(4).toString());
    PSQLRequest.setArray(5, conn.createArrayOf("TEXT", data.get(4).toArray()));

    return PSQLRequest;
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
