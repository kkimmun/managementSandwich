package com.kh.sandwich.controller;

import java.util.List;

import com.kh.sandwich.model.vo.Sandwich;
import com.kh.sandwich.service.SandwichService;

public class SandwichController {
	
	private SandwichService ss = new SandwichService();
	
	public List<Sandwich> selectAll(){
		
		List<Sandwich> list = ss.selectAll();
		
		return list;
	}

	public void addSandwich(Sandwich sandwich) {
		ss.addSandwich(sandwich);
	}

	public boolean nameCheck(String uname) {
		
		return ss.nameCheck(uname);
	}

	public void updateSandwich(String uname, String name, String ingredient, int price, int calorie) {
		ss.updateSandwich(uname, name, ingredient, price, calorie);
		
	}

	public String deleteSandwich(String name) {
		
		return ss.deleteSandwich(name);
	}

	public void outputSandwich() {
		// TODO Auto-generated method stub
		ss.outputSandwich();
		
	}

	public List<Sandwich> findByKeyword(String keyword) {
		return ss.findByKeyword(keyword);
	}
	
}
