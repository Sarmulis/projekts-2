package DAO;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Paka.Gramata;


public class GramataDao {
	  String jDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
	  String JDBC_URL = "jdbc:mysql://localhost:3306/library";
	  String JDBC_USER = "root";
	  String JDBC_PASSWORD = "root";
	  
	  private static final String INSERTBOOK = "INSERT INTO books(title, author, price) VALUES (?, ?, ?)";
	  private static final String SELECTBOOKS = "SELECT * FROM books";
	  private static final String DELETEBOOK = "DELETE FROM books WHERE id = ?";
	  private static final String UPDATEBOOK = "UPDATE books SET price = ? WHERE title = ?";
			
	  protected Connection getConnection() {
			Connection conn = null;
			
	  try {
	       Class.forName(jDBC_DRIVER);
	       conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
	     
	  } catch (ClassNotFoundException | SQLException e) {
	            e.printStackTrace();
	           
	  }
	  return conn;
	  	
	}
	  
	  public void insertBook(Gramata gramata)throws SQLException{
			
			try (Connection connection = getConnection();
					PreparedStatement preparedStatement = connection.prepareStatement(INSERTBOOK)){
				
				 	preparedStatement.setString(1, gramata.getTitle());
				 	preparedStatement.setString(2, gramata.getAuthor());
				 	preparedStatement.setDouble(3, gramata.getPrice());
				 	
				 	int rowAffected = preparedStatement.executeUpdate();
				 	System.out.println("Rows affected: " + rowAffected);
				 	
			}catch (SQLException e) {
				e.printStackTrace();
			}
		}
	  
	  public List<Gramata> selectBook() {
			List<Gramata> gramatas = new ArrayList<Gramata>();
			try(Connection connection = getConnection();
					PreparedStatement preparedStatement = connection.prepareStatement(SELECTBOOKS)){
						
					System.out.println(preparedStatement);
					ResultSet rSet = preparedStatement.executeQuery();
								
					while (rSet.next()) {
						int id = rSet.getInt("id");
						String title = rSet.getString("title");
						String author = rSet.getString("author");
						double price = rSet.getDouble("price");
						gramatas.add(new Gramata(id, title, author, price));
					}
			}catch (SQLException e) {
				e.printStackTrace();
				}
			return gramatas;
		}
	  
	  public void updateBook(Gramata gramata)throws SQLException {
			
			try(Connection connection = getConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(UPDATEBOOK)) {
				
				preparedStatement.setString(1, gramata.getTitle());
				preparedStatement.setString(2, gramata.getAuthor());
				preparedStatement.setDouble(3, gramata.getPrice());
				preparedStatement.setInt(0, gramata.getId());
				
				
				int rowAffected = preparedStatement.executeUpdate();
				System.out.println("Rows affected: " + rowAffected);
				
			}catch (SQLException e) {
				e.printStackTrace();
			}
		}
	  
	 

	public boolean deleteBook(int id)throws SQLException {
			boolean rowDeleted = false;
			try(Connection connection = getConnection();
					PreparedStatement preparedStatement = connection.prepareStatement(DELETEBOOK)){
				
					preparedStatement.setInt(1, id);
					
					
					int rowAffected = preparedStatement.executeUpdate();
					System.out.println("Rows affected: " + rowAffected);
			}catch (SQLException e) {
				e.printStackTrace();
			}
			return rowDeleted;
		}
}

