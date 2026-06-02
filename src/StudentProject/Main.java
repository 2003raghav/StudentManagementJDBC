package StudentProject;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {


	private static final String URL= "jdbc:mysql://localhost:3306/employee";
	private static final String USERNAME="root";
	private static final String PASSWORD="Raghav@2003";
	private static final String INSERT_QUERY = "INSERT INTO STUDENT (id,name,email,branch,cgpa) values(?,?,?,?,?)";
	private static final String UPDATE_DP_QUERY="UPDATE STUDENT set dp = ? where id = ?";
	private static final String FETCH_ALLDETAILS_BY_ID="SELECT * from student where id = ?";
	private static Connection con = null;
	private static Scanner scan = new Scanner(System.in);
	
	
	public static void main(String[] args) {
		
		try {
			
			con =DriverManager.getConnection(URL,USERNAME,PASSWORD);
			boolean flag = true;
				
			while(flag) {
			
			System.out.println("______________ Student management system __________");
			System.out.println("Select 1 to insert details");
			System.out.println("Select 2 to add dp");
			System.out.println("Select 3 to fetch all detials");
			System.out.println("Select 9 for exit");
			
			int choice = scan.nextInt();
			
			
			
			switch(choice) {
			 
			case 1 : insertQuery();
			System.out.println("Successfully Inserted");
			  break;
			 
			case 2: try {
				updateDpQuery();
				System.out.println("Successfully Inserted");
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}
			
			break;
			case 3:
				fetchAllDetails();
				break;
				
			case 9 :
				System.out.println("_____Thank You_____");
				flag=false;
			
			}
			
		}	
					
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}


	private static void fetchAllDetails() throws SQLException {
		
		System.out.println("Enter id");
		int id = scan.nextInt();
		
		PreparedStatement pstmt = con.prepareStatement(FETCH_ALLDETAILS_BY_ID);
		
		pstmt.setInt(1, id);
		
		ResultSet result = pstmt.executeQuery();
		
		while(result.next()) {
			
			int id1 = result.getInt("id");
			String name = result.getString("name");
			String email = result.getString("email");
			String branch = result.getString("branch");
			float cgpa = result.getFloat("cgpa");
			
			System.out.println("Id " + id1 +" Name " + name +" Email " +email + " Branch " + branch + " CGPA " + cgpa);
			
		}
		
		
	}


	private static void updateDpQuery() throws FileNotFoundException, SQLException {
		
		System.out.println("Enter the id ");
		int id = scan.nextInt();
		
		FileInputStream file = new FileInputStream("photo/my.jpg");
		
		PreparedStatement pstmt = con.prepareStatement(UPDATE_DP_QUERY);
		
		pstmt.setInt(2, id);
		pstmt.setBinaryStream(1, file);
		
		pstmt.executeUpdate();
		
		
	}


	private static void insertQuery() throws SQLException {
		
		System.out.println("Enter id");
		int id=scan.nextInt();
		System.out.println("Enter name");
		String name=scan.next();
		System.out.println("Enter email");
		String email=scan.next();
		System.out.println("Enter branch");
		String branch = scan.next();
		System.out.println("Enter cgpa");
		float cgpa = scan.nextFloat();
		
		PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY);
		
		pstmt.setInt(1, id);
		pstmt.setString(2, name);
		pstmt.setString(3, email);
		pstmt.setString(4, branch);
		pstmt.setFloat(5, cgpa);
		
		pstmt.executeUpdate();
		
		
		
	}
	
	

}
