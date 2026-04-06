package com.kh.sandwich.model.dao;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import com.kh.sandwich.model.vo.Sandwich;

public class SandwichDao {
	
	public void outputFootballPlayer(List<Sandwich> list) {
		try(BufferedWriter wr = new BufferedWriter(new FileWriter("sandwich.txt"))){
			wr.write("\t\t\t\t 샌드위치 목록");
			wr.newLine();
			wr.newLine();
			wr.newLine();
			for(Sandwich sandwich : list) {
				wr.write(sandwich.getName()  +", " + sandwich.getIngredients() + ", "
						+ sandwich.getPrice() + ", " + sandwich.getCalorie());
				wr.newLine();
			}
		} catch(IOException e) {}
	}
}
