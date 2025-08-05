package com.task2;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentMangementSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Students> student = new ArrayList<>();
		boolean running = true;
		while (running) {
			System.out.println("*****Student Record mangement System*****");
			System.out.println("1. Add Student");
			System.out.println("2.View All Students");
			System.out.println("3.Update Student");
			System.out.println("4.Delete Student");
			System.out.println("5.Exit");
			System.out.println("Enter Your Choice :");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.println("Enter Id :");
				int id = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter your name :");
				String name = sc.nextLine();

				while (true) {
					System.out.println("Enter Your Marks :");
					double marks = sc.nextDouble();
					if (marks >= 0 && marks <= 100) {
						student.add(new Students(id, name, marks));
						System.out.println("Students added sucessfully");
						break;
					} else {
						System.out.println("Enter Valid marks !!!!");
					}

				}
			case 2:
				if (student.isEmpty()) {
					System.out.println("No students Found!");

				} else {
					System.out.println("Students Records:");
					for (Students s : student) {
						System.out.println(s);

					}
				}
				break;
			case 3:
				System.out.println("Enter Student Id to Update :");
				int updateId = sc.nextInt();
				boolean found = false;
				for (Students s : student) {
					if (s.getId() == updateId) {
						sc.nextLine();
						System.out.println("Update Your name :");
						s.setName(sc.nextLine());
						System.out.println("Update Your marks :");
						s.setMarks(sc.nextDouble());
						System.out.println("Student Updated Sucessfully!");
						found = true;
						break;

					}

				}
				if (!found) {
					System.out.println("Student Not found!!!!");

				}
				break;
			case 4:
				System.out.println("Enter Student Id to Delete :");
				int deleteId = sc.nextInt();
				Students toRemove = null;
				for (Students s : student) {
					if (s.getId() == deleteId) {
						toRemove = s;
						break;

					}

				}
				if (toRemove != null) {
					student.remove(toRemove);
					System.out.println("Student deleted Sucessfully!");

				} else {
					System.out.println("Student Not Found!!");

				}
				break;
			case 5:
				running = false;
				System.out.println("Existing program. Good Bye!!");
				break;
			default:
				System.out.println("InValid Choice .Try Again!");

			}
		}
		sc.close();
	}

}
