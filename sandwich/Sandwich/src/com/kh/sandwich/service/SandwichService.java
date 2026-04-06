package com.kh.sandwich.service;

import java.util.ArrayList;
import java.util.List;

import com.kh.sandwich.model.dao.SandwichDao;
import com.kh.sandwich.model.vo.Sandwich;

public class SandwichService {
	
	private List<Sandwich> list = new ArrayList();
	
	
	{
		list.add(new Sandwich("계란 샌드위치","계란, 치즈, 양파, 로메인, 특별 소스", 3800,500));
		list.add(new Sandwich("건강 샌드위치","토마토, 치즈, 양파, 로메인, 건강 소스", 4500,400));
		list.add(new Sandwich("폭탄 샌드위치","계란, 슬라이스 햄, 치즈, 양파, 로메인, 딸기쨈, 특별 소스", 5000,800));
	}
	
	public List<Sandwich> selectAll(){
		return list;
	}

	public void addSandwich(Sandwich sandwich) {
			list.add(sandwich);	
		
	}

	public boolean nameCheck(String uname) {
		for(int i = 0; i < list.size(); i++) {
			if(uname.equals(list.get(i).getName())) {
				return true;
				
			}
		}
		
		return false;
	}
	private int indexOf(String name) {
		int index = -1;
		for(int i = 0; i < list.size(); i++) {
			if(name.equals(list.get(i).getName())) {
				index = i;
				break;
			}
		}
		return index;
	}
	

	public void updateSandwich(String uname, String name, String ingredient, int price, int calorie) {
		
		int index = indexOf(uname);
		list.set(index, new Sandwich(name, ingredient, price, calorie));
	}

	public String deleteSandwich(String name) {
		int index = indexOf(name);
		if(index != -1) {
			return list.remove(index).getName();
		}
		return null;
	}

	public void outputSandwich() {
		// TODO Auto-generated method stub
		new SandwichDao().outputFootballPlayer(list);
		
	}

	public List<Sandwich> findByKeyword(String keyword) {
		List<Sandwich> searched = new ArrayList();
		for(Sandwich sandwich : list) {
			if(sandwich.getName().contains(keyword)) {
				searched.add(sandwich);
			}
		}
		List<Sandwich> search = list.stream()
										  .filter(f -> f.getName().contains(keyword))
										  //.filter(f -> f.getPosition().equals(keyword))
										  //.filter(f -> f.getBackNumber().equals(keyword))
										  .toList();
		return search;
	}
	
	
}
