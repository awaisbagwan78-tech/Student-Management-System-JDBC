package com.AwaisTech;

import java.util.Scanner;

import dao.StudentDAO;
import model.Student;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		StudentDAO dao = new StudentDAO();

		while (true) {

			System.out.println("\n===== Student Management System =====");

			System.out.println("1. Add Student");
			System.out.println("2. View Students");
			System.out.println("3. Search Student");
			System.out.println("4. Update Student");
			System.out.println("5. Delete Student");
			System.out.println("6. Exit");

			System.out.print("Enter the choice: ");
			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				
				sc.nextLine();
				System.out.print("Enter Name: ");
				String name = sc.nextLine();

				System.out.print("Enter Email: ");
				String email = sc.nextLine();

				System.out.print("Enter Course: ");
				String course = sc.nextLine();

				Student student = new Student(0, name, email, course);

				dao.addStudent(student);

				break;
			case 2:

				dao.viewStudents();
				break;
			case 3:
				System.out.print("Enter ID: ");
				int searchId = sc.nextInt();

				dao.searchStudent(searchId);
				break;
			case 4:
				System.out.print("Enter ID: ");
				int updateId = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter New Name: ");
				name = sc.nextLine();

				System.out.print("Enter New Email: ");
				email = sc.nextLine();

				System.out.print("Enter New Course: ");
				course = sc.nextLine();

				dao.updateStudents(updateId, name, email, course);

				break;
			case 5:
				System.out.print("Enter ID: ");
				int deleteId = sc.nextInt();

				dao.deleteStudent(deleteId);

				break;
			case 6:
				System.out.println("Thank You!");
				sc.close();
				System.exit(0);

			default:

				System.out.println("Invalid choice");
			}
		}
	}
}
