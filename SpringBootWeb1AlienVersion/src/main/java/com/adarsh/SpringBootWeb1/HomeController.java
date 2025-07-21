package com.adarsh.SpringBootWeb1;

import com.adarsh.SpringBootWeb1.model.Alien;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;

@Controller
public class HomeController  {
    @RequestMapping("/")
    public String home(){
        System.out.println("home method called");
        return "index";
    }
    @RequestMapping("/add")
    public String add(@RequestParam("num1") int num1 , @RequestParam("num2") int num2 , Model model) throws IOException {
        int result = num1 + num2;
        model.addAttribute("result" , result);
        System.out.println("Called add method");
        return "result";
    }

//    @RequestMapping("/addAlien")
//    public ModelAndView addAlien(@RequestParam("aid") int id , @RequestParam("aname") String name , ModelAndView mv) throws IOException {
//        Alien alien = new Alien();
//        alien.setAid(id);
//        alien.setAname(name);
//        mv.addObject("alien" , alien);
//        mv.setViewName("result");
//        return mv;
//    }

    @RequestMapping("/addAlien")
    public String addAlien(@ModelAttribute("alien") Alien alien, ModelAndView mv) throws IOException {
        System.out.println("method hit");
        return "result";
    }

    @ModelAttribute("course") // course will be assigned with the return value of the function
    public String course(){
        return "java";
    }
}
