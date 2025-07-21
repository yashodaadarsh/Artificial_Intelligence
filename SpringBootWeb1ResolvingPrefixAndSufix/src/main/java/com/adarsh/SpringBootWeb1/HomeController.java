package com.adarsh.SpringBootWeb1;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;

@Controller
public class HomeController extends HttpServlet {
    @RequestMapping("/")
    public String home(){
        System.out.println("home method called");
        return "index";
    }


    //simplified code of above method
//    @RequestMapping("/add")
//    public String add(@RequestParam("num1") int num1 , @RequestParam("num2") int num2 , Model model) throws IOException {
//        int result = num1 + num2;
//        model.addAttribute("result" , result);
//        System.out.println("Called add method");
//        return "result"; // view resolver will take care of prefix
//    }

    // Instead of writing all the above code. We can write the simple code
    @RequestMapping("/add")
    public ModelAndView add( @RequestParam("num1") int num1 , @RequestParam("num2") int num2 , ModelAndView mv ){
        int result = num1 + num2;
        mv.addObject("result" , result );
        mv.setViewName("result");
        return mv;
    }
}
