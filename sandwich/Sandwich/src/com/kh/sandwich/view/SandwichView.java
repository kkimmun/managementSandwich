package com.kh.sandwich.view;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.kh.sandwich.controller.SandwichController;
import com.kh.sandwich.model.vo.Sandwich;

public class SandwichView {
	
	private Scanner scan = new Scanner(System.in);
	private SandwichController sc = new SandwichController();
	
	
	public void mainMenu() {
		while(true) {
			System.out.println();
			System.out.println("샌드위치 가게 관리 프로그램입니다.");
			System.out.println("1. 샌드위치 정보 조회하기");
			System.out.println("2. 새로운 샌드위치 추가하기");
			System.out.println("3. 샌드위치 정보 수정하기");
			System.out.println("4. 샌드위치 삭제하기");
			System.out.println("5. 샌드위치 정보 파일로 출력하기");
			System.out.println("6. 샌드위치 검색하기");
			System.out.println("0. 프로그램 종료하기");
			System.out.println();
			System.out.print("어떤 기능을 이용하시겠어요 > ");
			int menu = 0;

			try {
				menu = scan.nextInt();
				scan.nextLine();
			} catch(InputMismatchException e) {
				System.out.println("숫자만 입력하세요.");
				scan.nextLine();
				continue;
			}
			switch(menu) {
			case 1 : selectAll(); break;
			case 2 : addSandwich();break;
			case 3 : updateSandwich(); break;
			case 4 : deleteSandwich(); break;
			case 5 : sc.outputSandwich();break;
			case 6 : findSandwich();break;
			case 0 : System.out.println("프로그램을 종료합니다."); scan.close(); return;
			default : System.out.println("없는 메뉴 입니다. 다시 선택해주세요.");
			}
		}
	
	}


	private void findSandwich() {

		System.out.println("샌드위치 찾기 서비스입니다.");
		
		System.out.print("찾고 싶은 이름의 키워드를 입력해주세요 > ");
		String keyword = scan.nextLine();
		
		List<Sandwich> sandwichs = sc.findByKeyword(keyword);
		
		
		if(sandwichs.isEmpty()) {
			System.out.println("검색 결과가 존재하지 않습니다.");
		}else {
			System.out.println();
			System.out.println(keyword + "검색 결과");
			for(Sandwich sandwich : sandwichs) {
				System.out.println("이름 : " + sandwich.getName()
								  +", 재료 : " + sandwich.getIngredients()
								  +", 가격 : " + sandwich.getPrice()
								  +" 칼로리 : " + sandwich.getCalorie());
			}
			System.out.println();
		}
		
	}


	private void deleteSandwich() {
		System.out.println();
		System.out.println("어떤 샌드위치를 삭제하시겠습니까?");
		selectAll();
		System.out.print("이름을 적어주세요 > ");
		String name = scan.nextLine();
		String result = sc.deleteSandwich(name);
		
		if(result != null) {
			System.out.println(result + "선수의 정보가 삭제되었습니다!");
		} else {
			System.out.println("id를 찾을 수 없습니다.");
		}
		
	}


	private void updateSandwich() {
		selectAll();
		System.out.println("어떤 샌드위치를 수정하시겠습니까?");
		System.out.print("수정할 샌드위치의 이름을 입력해주세요 > ");
		
		String uname = scan.nextLine();
		boolean result = sc.nameCheck(uname);
		
		if(!result) {
			System.out.println("존재하지 않는 이름입니다.");
			return;
		}
		System.out.print("수정하실 샌드위치의 이름을 입력해주세요 > ");
		String name = scan.nextLine();
		System.out.print("재료를 입력해주세요 > ");
		String ingredient = scan.nextLine();
		System.out.print("가격을 입력해주세요 > ");
		int price = Integer.parseInt(scan.nextLine());
		System.out.print("칼로리 입력해주세요 > ");
		int calorie = Integer.parseInt(scan.nextLine());
		
		sc.updateSandwich(uname, name, ingredient,price,calorie);
	}


	private void addSandwich() {
		System.out.println();
		System.out.print("등록할 샌드위치 이름을 입력해주세요 > ");
		String name = scan.nextLine();
		System.out.print("샌드위치의 재료들을 입력해주세요 > ");
		String ingredients = scan.nextLine();
		System.out.print("샌드위치의 가격을 입력해주세요 > ");
		int price = 0;
		try {
			price = scan.nextInt();
			scan.nextLine();
		} catch (InputMismatchException e) {
			scan.nextLine();
			System.out.println("숫자만 입력 가능합니다.");
			return;
		}
		System.out.print("샌드위치의 칼로리 입력해주세요 > ");
		int calories = 0;
		try {
			calories = scan.nextInt();
			scan.nextLine();
		} catch (InputMismatchException e) {
			scan.nextLine();
			System.out.println("숫자만 입력 가능합니다.");
			return;
		}
		
		sc.addSandwich(new Sandwich(name, ingredients, price, calories));
		
		System.out.println("등록에 성공하셨습니다.");
		
	}


	private void selectAll() {
		
		List<Sandwich> list = sc.selectAll();
		
		if(!list.isEmpty()) {
			// 축구선수가 최소한 한 명은 있다.
			System.out.println("샌드위치의 정보를 확인하세요!");
			System.out.println();
			for(Sandwich s : list) {
				System.out.println("샌드위치의 정보 : ");
				System.out.println("----------------------------");
				System.out.println("샌드위치의 이름 : " + s.getName());
				System.out.println("----------------------------");
				System.out.println("재료 : " + s.getIngredients());
				System.out.println("----------------------------");
				System.out.println("가격 : " + s.getPrice());
				System.out.println("----------------------------");
				System.out.println("칼로리 : " + s.getCalorie() + "kcal");
				System.out.println("----------------------------");
				System.out.println();
			}
		} else {
			// 축구선수가 한 명도 없다.
			System.out.println("===============================");
			System.out.println("샌드위치의 정보가 하나도 없습니다.");
			System.out.println("===============================");
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
