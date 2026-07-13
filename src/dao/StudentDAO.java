package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.DBConnection;
import model.Student;

public class StudentDAO {

	public void addStudent(Student student) {
		String sql = "INSERT INTO students(name, email, course) VALUES (?, ?, ?)";

		Connection con = DBConnection.getConnection();

		try {
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setString(1, student.getStudentName());
			ps.setString(2, student.getStudentEmail());
			ps.setString(3, student.getStudentCourse());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				System.out.println("Student added successfully!");
			} else {
				System.out.println("Failed to add student.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public void viewStudents() {
		String sql = "SELECT * FROM students";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery();) {

			System.out.printf("%-5s %-20s %-30s %-20s%n", "ID", "NAME", "EMAIL", "COURSE");

			System.out.println("--------------------------------------------------------------------------");

			while (rs.next()) {

				System.out.printf("%-5d %-20s %-30s %-20s%n", rs.getInt("id"), rs.getString("name"),
						rs.getString("email"), rs.getString("course"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void searchStudent(int id) {
		String sql = "SELECT * FROM students WHERE id = ?";

		Connection con = DBConnection.getConnection();

		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				System.out.println("ID      : " + rs.getInt("id"));
				System.out.println("Name    : " + rs.getString("name"));
				System.out.println("Email   : " + rs.getString("email"));
				System.out.println("Course  : " + rs.getString("course"));
			} else {
				System.out.println("Student not found.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public void updateStudents(int id, String name, String email, String course) {

		String sql = "UPDATE students  SET name = ?,email = ?, course = ? WHERE id = ?";

		Connection con = DBConnection.getConnection();

		try {
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, course);
			ps.setInt(4, id);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				System.out.println("Student updated succcessfully!");
			} else {
				System.out.println("Student not found.");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void deleteStudent(int id) {
		String sql = "DELETE FROM students WHERE id = ?";

		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, id);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				System.out.println("Studemt deleted successfully!");
			} else {
				System.out.println("Student not found.");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
