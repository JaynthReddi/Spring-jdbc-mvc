package com.jayanth.techm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.jayanth.techm.dao.StudentDAO;
import com.jayanth.techm.model.Student;

@Controller
@RequestMapping("student-api")
public class StudentController {

	@Autowired
	private StudentDAO dao;

	@RequestMapping(value = "hello", method = RequestMethod.GET)
	@ResponseBody // to bind the data to web we need response body
	public String sayHello() {
		return "Hello Friends";

	}

	@RequestMapping(value = "bye", method = RequestMethod.GET)
	@ResponseBody // to bind the data to web we need response body
	public String sayBye() {
		return "Bye Bye Friends!!";

	}

	@RequestMapping(value = "doregister", method = RequestMethod.GET)
	// @ResponseBody // to bind the data to web we need response body
	public String registrationForm() {
		return "registration";

	}

	@RequestMapping(value = "list-students", method = RequestMethod.GET)
	// @ResponseBody // to bind the data to web we need response body
	public String viewStudents(Model model) {

		List<Student> listStudents = dao.getStudents();
		model.addAttribute("students", listStudents);

		return "liststudents";

	}

	@RequestMapping(value = "homepage", method = RequestMethod.GET)
	public String sayHomepage(Model model) {

		model.addAttribute("name", "jayanth");
		return "homepage";

	}

	/*
	 * @RequestMapping(value = "process-form", method = RequestMethod.GET) public
	 * String processForm(@RequestParam("id") int id, @RequestParam("name") String
	 * name,
	 * 
	 * @RequestParam("email") String email, Model model) {
	 * 
	 * model.addAttribute("Studentname", name);
	 * 
	 * System.out.println(" id : " + id + " " + "name : " + name + " " + "email : "
	 * + email); return "success";
	 * 
	 * }
	 */

	@RequestMapping(value = "process-form", method = RequestMethod.GET)
	public String processForm(@ModelAttribute Student student) {

		// model.addAttribute("studentInfo", student);
		// we can use Model attribute as a annotation instead of model as above
		// we can use in method level need to show common data on every page

		/*
		 * System.out.println("Student id : " + student.getId() + " " +
		 * "Student name : " + student.getName() + " " + "Student email : " +
		 * student.getEmail());
		 */

		int rows = dao.addStudent(student);

		System.out.println("no of rows inserted in demotest db : " + rows);

		// return "success";
		return "redirect:list-students";

	}

	@ModelAttribute // at method level
	public void sendMessage(Model model) {
		model.addAttribute("name", "jayanth");

	}

}
