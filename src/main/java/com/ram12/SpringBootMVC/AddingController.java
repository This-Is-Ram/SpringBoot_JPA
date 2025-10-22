package com.ram12.SpringBootMVC;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.ram12.SpringBootMVC.model.Alien;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class AddingController {
	
	@Autowired
	AlienRepo repo;
//    @RequestMapping("add")
//    public String add(@RequestParam("num1") int num1, 
//                            @RequestParam("num2") int num2,
//                            Model m) {
//    	
//        int res = num1 + num2;
//        m.addAttribute("res",res);
//        return "add";
//    }
	
	@GetMapping("get")
	public String getAliens(Model m) {
		m.addAttribute("getAlienResult", repo.findAll());
		return "getAliens";
	}
    
    @PostMapping("add")
    public String addAlien(@ModelAttribute Alien a) {
    	repo.save(a);
    	return "add";
    }
    
    @ModelAttribute
    public void CallName(Model m) {
    	m.addAttribute("name", "Ram");
    }
    
    @GetMapping("getAlien")
    public String getAlien(@RequestParam int id, Model m) {
        m.addAttribute("alienById", repo.getOne(id));
        return "getAliens";
    }

    @GetMapping("getByName")
    public String getByName(@RequestParam String name, Model m) {
        m.addAttribute("alienByName", repo.find(name));
        return "getAliens";
    }


}
