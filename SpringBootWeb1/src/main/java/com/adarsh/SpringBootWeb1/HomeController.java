package com.adarsh.SpringBootWeb1;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;

@Controller
public class HomeController extends HttpServlet {
    @RequestMapping("/")
    public String home(){
        System.out.println("home method called");
        return "index.jsp";
    }

//    @RequestMapping("/add")
//    public String add(HttpServletRequest req , HttpSession session) throws IOException {
//        try{
//            int num1 = Integer.parseInt(req.getParameter("num1"));
//            int num2 = Integer.parseInt(req.getParameter("num2"));
//            int result = num1 + num2;
//            session.setAttribute("result" , result);
//        }catch( NumberFormatException e ){
//            System.err.println(e.getMessage());
//        }
//        return "result.jsp";
//    }

    //simplified code of above method
    @RequestMapping("/add")
    public String add(@RequestParam("num1") int num1 , @RequestParam("num2") int num2 , Model model) throws IOException {
        int result = num1 + num2;
        model.addAttribute("result" , result);
        System.out.println("Called add method");
        return "result.jsp";
    }
}
