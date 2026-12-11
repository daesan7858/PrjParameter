package com.green.basic.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.green.basic.vo.DataVo;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class HomeController {
	
	// "/" (root) == http://localhost:8080/
	@RequestMapping("/")
	public String home() {
		return "home";
	}
	
	// http://localhost:8080/test
	@RequestMapping("/test")
	@ResponseBody
	public String test() {
		return "<h2>Hello</h2>";
	}
	
	// /temp?a=hello&b=123
	// ?a=hello&b=123 : parameter : QueryString
	@RequestMapping("/temp")
	/*
	public String temp(
		@RequestParam("a") String a, 
		@RequestParam("b") int b) {
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "none";
	}*/
	public String temp(String a, int b) {
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "none";
	}
	
	// /temp1?a=hello&b=123
	@RequestMapping("/temp1") // GetMapping + PostMapping
	public String temp1(
			HttpServletRequest request,
			HttpServletResponse response
			) {
		String a = request.getParameter("a");
		int b 	 = Integer.parseInt(request.getParameter("b"));
		
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "none";
	}
	
	// /temp2?a=hello&b=123
	@GetMapping("/temp2")
	// == @RequestMapping(value="/temp2", method=Request.Method.Get)
	// Map은 반드시 @RequestParam 필요 
	public String temp2(
		@RequestParam Map<String, String> map
			) {
		System.out.println("map:" + map);
		String a = map.get("a");
		int    b = Integer.parseInt(map.get("b"));
		
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "none";
	}
	
	// /temp3?a=hello&b=123
	@GetMapping("/temp3")
	public String temp3(
		@RequestParam("a") String v1,
		@RequestParam("b") int    v2
		 ) {
	
	System.out.println("v1=" + v1);
	System.out.println("v2=" + (v2 + 3));
	return "none";
	}
	
	// /temp4?a=hello&b=123
	@GetMapping("/temp4")
	public String temp4( DataVo vo) {
		
		String a = vo.getA();
		int    b = vo.getB();
		
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "none";
	}
	
	//----------------------------------
	// 값을 넘겨주는 방법 jsp로
	// Model 객체를 사용
	// jsp 에 넘겨줄 데이터를 Model 에 담아서 전달
	// /temp5?a=hello&b=123
	@RequestMapping("/temp5")
	public String temp5(
		String a, int b, Model model) {
		// , Model model : reqdata.jsp에게 넘겨주기 위한 객체 
		
		System.out.println("a=" + a);
		System.out.println("b=" + b);
		
		model.addAttribute("a", a);
		model.addAttribute("b", b);
		model.addAttribute("c", "이것도 넘어가나");
		
		return "reqdata"; //reqdata.jsp
	}
	
	@RequestMapping("/temp6")
	public String temp6(
			DataVo vo, Model model) {
		
		System.out.println("a=" + vo.getA());
		System.out.println("b=" + vo.getB());
		
		model.addAttribute("a", vo.getA());
		model.addAttribute("b", vo.getB());
		model.addAttribute("c", "이것도 넘어가나");
		
		return "reqdata"; //reqdata.jsp
	}

	@RequestMapping("/temp7")
	public String temp7(
		@ModelAttribute("attrName")	DataVo vo,
		Model model) {
		
		System.out.println("a=" + vo.getA());
		System.out.println("b=" + vo.getB());
		
		model.addAttribute("a", vo.getA());
		model.addAttribute("b", vo.getB());
		model.addAttribute("c", "이것도 넘어가나");
		
		return "noneModel"; // noneModel.jsp
	}
	
	// /temp8/hello/123
	// PathVariable : 경로에 data 저장하는 방식 : Get방식
	@RequestMapping("/temp8/{a}/{b}")
	public String temp8(
		@PathVariable("a") String a,
		@PathVariable("b") int    b
		// @PathVariable("a") 생략하면 에러발생
		) {
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "none";
	}
	
	// /temp9/hello/123
	@RequestMapping("/temp9/{a}/{b}")
	public String temp9(
		DataVo vo
		) {
		// @PathVariable 생략가능
		System.out.println("a=" + vo.getA());
		System.out.println("b=" + (vo.getB() + 3));
		return "none";
	}
	
	// /temp10/hello/123
	@RequestMapping("/temp10/{a}/{b}")
	public String temp10(
			@ModelAttribute("vo") DataVo vo,
			Model                        model
			) {
		
		System.out.println("a=" + vo.getA() );
		System.out.println("b=" + vo.getB() );
		return "noneModel";
	}
	
	
	
	
	
}
