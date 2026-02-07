package com.cdgn.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.cdgn.model.Employee;
import com.cdgn.service.EmployeeService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
class EmployeeController {
	@Autowired
	private EmployeeService service;
	@RequestMapping("/")
	public String mainPage() {
		return "index";
	}
	@RequestMapping("/register")
	public String registerPage() {
		return "register";
	}
	@RequestMapping("/loginreq")
	public String loginPage() {
		return "login";
	}
	@RequestMapping("/aboutus")
	public String aboutUsPage() {
		return "aboutus";
	}
	@RequestMapping("/contactus")
	public String contactUsPage() {
		return "contactus";
	}
	@RequestMapping("/edit")
	public String editRequest() {
		return "editemp";
	}
	@RequestMapping("/saveuser")
	public ModelAndView SaveEmployee(Employee employee) {
		Employee emp =service.saveEmployee(employee);
		if(emp!=null) {
			ModelAndView mav = new ModelAndView("register");
			mav.addObject("status","Successfully Register");
			return mav;
		}
		else {
			ModelAndView mav = new ModelAndView("register");
			mav.addObject("status","Registraction falied");
			return mav;
		}
	}
	
	@RequestMapping("/validatelogin")
	public ModelAndView login(String email,String password,HttpServletRequest request) {
		HttpSession session = request.getSession();
		if(email.equals("admin@codegnan.com")&&password.equals("admin")) {
			session.setAttribute("email", email);
			ModelAndView mav = new ModelAndView("admin");
			mav.addObject("status", "Welcome To AdminPage");
			return mav;
		}
		else {
			Employee employee= service.findByEmailAndPassword(email,password);
			if(employee != null) {
				session.setAttribute("email", email);
				
				ModelAndView mav = new ModelAndView("userprofile");
				mav.addObject("employee",employee);
				return mav;
			}
			else {
				ModelAndView mav = new ModelAndView("login");
				mav.addObject("status","Invalid Credentials..Please try again");
				return mav;
			}
		}
	}
	@RequestMapping("/findAll")
	public ModelAndView viewAllEmployees() {
	List<Employee> employees	= service.findAll();
		ModelAndView mav = new ModelAndView("viewemps");
		mav.addObject("emplist",employees);
		return mav;
	}
	@RequestMapping("/delete")
	public ModelAndView deleteById(int id) {
		 service.deleteById(id);
		 ModelAndView mav = new ModelAndView("redirect:/findAll");
		 return mav;
	}
	@RequestMapping("/edituser")
	public ModelAndView edituser(Employee employee) {
		Employee emp = service.saveEmployee(employee);
		ModelAndView mav = new ModelAndView("redirect:/findAll");
		mav.addObject("emp",emp);
		return mav;
	}
	@RequestMapping("/logoutreq")
	public ModelAndView logout(HttpSession session) {
		session.invalidate();
		ModelAndView mav = new ModelAndView("redirect:/loginreq");
		return mav;
	}
	@RequestMapping("search")
	public String searchPage() {
		return "search";
	}
	@RequestMapping("/searchbyid")
	public ModelAndView searchById(int id) {
		Employee employee = service.findById(id);
		if(employee != null) {
			ModelAndView mav = new ModelAndView("viewemp");
			mav.addObject("employee",employee);
			return mav;
		}
		else {
			ModelAndView mav = new ModelAndView("search");
			mav.addObject("status","Invalid ID...");
			return mav;
		}
	}
}
