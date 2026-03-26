package com.MySite.Ber_test_web;

import com.MySite.Ber_test_web.dbControllers.ConnectionController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Controller()
public class WebController {

    private final ConnectionController conn = new ConnectionController();

    @GetMapping("/test")
    public String test(){
        return "TestFile.html";
    }

    @GetMapping("/testSave")
    public String testFunction(

            @RequestParam(value = "question1") String question1,

            @RequestParam(value = "question2_1") ArrayList<String> question2_1,
            @RequestParam(value = "question2_2", required = false) String question2_2,

            @RequestParam(value = "question3_1") ArrayList<String> question3_1,
            @RequestParam(value = "question3_2", required = false) String question3_2,

            @RequestParam(value = "question4") String question4,

            @RequestParam(value = "question5_1") ArrayList<String> question5_1,
            @RequestParam(value = "question5_2", required = false) String question5_2
    ) throws SQLException {
        System.out.println("Saved!");

        if(!Objects.equals(question2_2, "")) question2_1.add(question2_2);
        if (!Objects.equals(question3_2, "")) question3_1.add(question3_2);
        if (!Objects.equals(question5_2, "")) question5_1.add(question5_2);

        conn.sendResult(question1, question2_1, question3_1, question4, question5_1);

        return "redirect:/Thanks";
    }

    @GetMapping("/Thanks")
    public String thanks(){
        return "Thaks.html";
    }

    @GetMapping("/{password}/admin")
    public String adminPage(@PathVariable String password, Model model) throws SQLException {
        String TruePassword = "123321";
        if(password.equals(TruePassword)){

            ConnectionController conn = new ConnectionController();

            String data = conn.getData().toString();
            model.addAttribute("data", data);

            return "adminka.html";
        }
        else return "NotTruePassword.html";
    }
}
