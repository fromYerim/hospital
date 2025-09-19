package com.fr.pj.basic.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.fr.pj.vo.TestVO;


@Controller
@RequestMapping("/basic")
public class BasicController {

	/*
	 * @GetMapping("/hello.do") public String boardList() { return "basic/hello"; }
	 */
	
	@GetMapping("/hello.do")
	public void testInsert(TestVO testVO, Model model) {
		int id = testVO.getId();
		System.out.println(id);
	}
}
