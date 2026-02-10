package com.client;

import java.util.Scanner;

import com.service.Rbi;
import com.serviceimpl.Sbi;

public class Test {

	public static void main(String[] args) {

		Rbi bank = new Sbi();

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println(" ===================== Welcome To Bamk Management System  =======================");
			System.out.println("\n" + "Press 1 for Create account" + "\n" + "Press 2 for Display All Details" + "\n"
					+ "Press 3 for Diposite Money" + "\n" + "Press 4 for Withdrawal Money" + "\n"
					+ "Press 5 for Check Your Balance" + "\n" + "Press 0 For Exit from Portal");

			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				bank.createAccount();
				break;

			case 2:
				bank.displayAllDetails();
				break;

			case 3:
				bank.depositeMoney();
				break;

			case 4:
				bank.Withdrawal();
				break;

			case 5:
				bank.balanceCheck();
				break;

			case 0:
				System.out.println("Thanks for choosing us..! Portal is closed...!");
				System.exit(0);

			default:
				System.err.println("Invalid Choice");

			}
		}

	}
}