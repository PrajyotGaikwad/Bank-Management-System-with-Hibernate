package com.serviceimpl;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.config.HibernateUtil;
import com.model.Account;
import com.service.Rbi;

public class Sbi implements Rbi {

	Scanner sc = new Scanner(System.in);
	SessionFactory sf = HibernateUtil.getSessionFactory();
	Session session = sf.openSession();
	Account a = new Account();

	@Override
	public void createAccount() {

		Transaction tx = session.beginTransaction();

		while (true) {
			System.out.println("Enter Name :");

			String name = sc.next() + sc.nextLine();
			boolean flag = false;
			for (int i = 0; i < name.length(); i++) {

				char c = name.charAt(i);
				if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c == ' '))) {
					flag = true;
				}

			}
			if (flag) {
				System.err.println("Name should not have special character or numbers");
			} else {
				a.setName(name);
				break;
			}
		}

		while (true) {
			System.out.println("Enter Mobile Number:");
			String mobNo = sc.next();

			long mb = Long.parseLong(mobNo);

			long digit2 = 0;
			for (long j = mb; j > 0; j = j / 10) {
				digit2++;
			}
			if (digit2 == 10) {
				a.setMobNo(mobNo);
				break;

			} else {
				System.err.println("Mobile Number should be 10 digits only..");
			}
		}

		while (true) {
			System.out.println("Enter Aadhar Number:");
			String adharNo = sc.next();

			long ad = Long.parseLong(adharNo);
			long digit3 = 0;
			for (long i = ad; i > 0; i = i / 10) {
				digit3++;
			}
			if (digit3 == 12) {
				a.setAdharNo(adharNo);
				break;

			} else {
				System.err.println("Aadhar Number Must be 12 digits..");
			}
		}

		while (true) {
			System.out.println("Enter Gender:");

			String gender = sc.next();
			if (gender.equalsIgnoreCase("male") || gender.equalsIgnoreCase("female")) {
				a.setGender(gender);
				break;
			} else {
				System.err.println("Gender Should be Male or Female Only..");
			}
		}

		while (true) {
			System.out.println("Enter Age :");
			int age = sc.nextInt();

			if (age >= 18 && age <= 100) {
				a.setAge(age);
				break;
			} else {
				System.err.println("Age Should be More Than 18 or equals of 100 only...");
			}
		}

		while (true) {
			System.out.println("Enter a Balance :");
			double balance = sc.nextDouble();

			if (balance >= 500) {
				a.setBalance(balance);
				break;
			} else {
				System.err.println("Please Maintain Sufficient Balance");
			}
		}

		session.persist(a);

		tx.commit();
		
		System.out.println("Your Account Created Successfully");

	}

	@Override
	public void displayAllDetails() {
		// TODO Auto-generated method stub
		String getall = "from Account";

		Query<Account> getQuery = session.createQuery(getall, Account.class);
		List<Account> list = getQuery.getResultList();

		list.forEach(details -> {
			System.out.println(details.getAccNo());
			System.out.println(details.getName());
			System.out.println(details.getMobNo());
			System.out.println(details.getAdharNo());
			System.out.println(details.getGender());
			System.out.println(details.getAge());
			System.out.println(details.getBalance());
		});
	}

	@Override
	public void depositeMoney() {
		System.out.println("Enter amount for Deposite Money :");
		double deposite = sc.nextDouble();
		if ((deposite >= 100) && (deposite <= 1000000)) {
			double totalBalance = a.getBalance() + deposite;
			a.setBalance(totalBalance);
		} else {
			System.out.println("Please Maintain Your Deposite Balance ..");
		}

		System.out.println(deposite + " Rupees Diposited Successfully");
	}

	@Override
	public void Withdrawal() { 
		System.out.println("Enter amount for Withdrawl Money :");
		double withdrawl = sc.nextDouble();

		if ((withdrawl < a.getBalance()) && (withdrawl >= 100) && (a.getBalance() - withdrawl >= 500)) {
			double remainingBalance = a.getBalance() - withdrawl;
			a.setBalance(remainingBalance);
			System.out.println(withdrawl + " Rupees Withdrawl Successfully");
		} else {
			System.err.println("Your Withdrawl amount is should be more than 100 Rs and Less Than Current Balance.. ");
		}

	}

	@Override
	public void balanceCheck() {

		String getbalance = "from Account";

		Query<Account> checkbalance = session.createQuery(getbalance, Account.class);
		List<Account> list = checkbalance.getResultList();

		list.forEach(details -> {
			System.out.println(details.getBalance());
		});

	}

}
