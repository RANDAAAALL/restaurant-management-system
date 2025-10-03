package rsm;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

public class Database {
	private final static String Link = "jdbc:mysql://localhost:3306/createanaccount";
	private final static String Root = "root";
	private final static String P = "lesterandig17@gmail.com";
	

	// this operation involves setting data's to the Database (Registration)
	public static void setDatabase(String Registration_FnameField, String Registration_LnameField, String Registration_EmailField, String Registration_PwordField, String Registration_RecoveryCodeField){
		try(Connection con = DriverManager.getConnection(Link, Root, P)){
		
			try(PreparedStatement ps = con.prepareStatement("insert into registration values(?,?,?,?,?)")){
				ps.setString(1, Registration_FnameField);
				ps.setString(2, Registration_LnameField);
				ps.setString(3, Registration_EmailField);
				ps.setString(4, Registration_PwordField);
				ps.setString(5, Registration_RecoveryCodeField);
				
				int index = ps.executeUpdate();
				System.out.println(index + " row inserted sucessfully!");
			
				ps.close();
				con.close();	
			}
		} catch (Exception e) {
			e.printStackTrace();
	}
}
		
	// this operation involves retrieving data's from the Database (Registration)
	// and then checks, if it's matched or unmatched based from the user inputs
	public static int RetrieveDatas(String getEmailFromForgotPasswordSection, String getRecoverycodeForgotPasswordSection,
									String getPwordFromForgotPasswordSection, String getConfirmPwordFromForgotPasswordSection) {
		int flag = -1;
		try(Connection connect = DriverManager.getConnection(Link, Root, P)){

			try(PreparedStatement ps = connect.prepareStatement("SELECT FirstName, LastName, Email, Password, Recoverycode FROM registration"); ResultSet rs = ps.executeQuery()) {
				while(rs.next()) {
					String EmailColumnName = rs.getString("Email");
					String PasswordColumnName = rs.getString("Password");
					String RecoverycodeColumnName = rs.getString("RecoveryCode");
					
					if((EmailColumnName.equals(getEmailFromForgotPasswordSection) && 
					    RecoverycodeColumnName.equals(getRecoverycodeForgotPasswordSection) &&
					    TextfieldHandler.isValidPassword(getPwordFromForgotPasswordSection) &&
						TextfieldHandler.isPwordAndConfirmPwordMatch(getPwordFromForgotPasswordSection, getConfirmPwordFromForgotPasswordSection))
						|| (EmailColumnName.equals(getEmailFromForgotPasswordSection) && PasswordColumnName.equals(getPwordFromForgotPasswordSection))
						) {
						 						
							flag = 0; // matched email and recovery code
							UpdatePassword(getEmailFromForgotPasswordSection, getPwordFromForgotPasswordSection, getRecoverycodeForgotPasswordSection);
		                    break; // Exit loop once a match is found
					}
					
				 	 else if(EmailColumnName.equals(getEmailFromForgotPasswordSection) && 
				 			 RecoverycodeColumnName.equals(getRecoverycodeForgotPasswordSection) &&
						    !TextfieldHandler.isValidPassword(getPwordFromForgotPasswordSection)
							) {
					 						
							 flag = 1; // matched email, recovery code and confirm password but incorrect password
				 	 }
				 
				 	 else if(EmailColumnName.equals(getEmailFromForgotPasswordSection) && 
						    RecoverycodeColumnName.equals(getRecoverycodeForgotPasswordSection) &&
						    TextfieldHandler.isValidPassword(getPwordFromForgotPasswordSection) &&
						    !TextfieldHandler.isPwordAndConfirmPwordMatch(getPwordFromForgotPasswordSection, getConfirmPwordFromForgotPasswordSection)
							) {
								 						
							 flag = 2; // matched email, recovery code and password but incorrect confirm password
						 }
					
					 else if(!EmailColumnName.equals(getEmailFromForgotPasswordSection) && RecoverycodeColumnName.equals(getRecoverycodeForgotPasswordSection)) {
						 	flag = 3; // Invalid email
					 } 
					
					 else if(EmailColumnName.equals(getEmailFromForgotPasswordSection) && !RecoverycodeColumnName.equals(getRecoverycodeForgotPasswordSection)) {
						 	flag = 4; // Invalid recovery code
					 }
				}
				
				ps.close();
				connect.close();
			}
			
	}catch(Exception e) {
		e.printStackTrace();
	}
	
  return flag;
}
	
	// this operation involves updating a new password based from the user's input (Registration)
	public static void UpdatePassword(String getEmailFromForgotPasswordSection,
									  String getPasswordFromForgotPasswordSection,
									  String getRecoverycodeFromForgotPasswordSection) {
		
		try(Connection connect = DriverManager.getConnection(Link,Root,P)){
			int i = 0;
			
			try(PreparedStatement update = connect.prepareStatement("UPDATE registration SET Password = ? WHERE Email = ? AND RecoveryCode = ?")){
				update.setString(1, getPasswordFromForgotPasswordSection);
				update.setString(2, getEmailFromForgotPasswordSection);
				update.setString(3, getRecoverycodeFromForgotPasswordSection);
				
				i = update.executeUpdate();
				
				if(i > 0) {
					System.out.println("\nNew password: " + getPasswordFromForgotPasswordSection);
					System.out.println("Password sucessfully updated!");
				}
				else {
					System.out.println("Password unsucessfully updated!");
				}
				
				
				update.close();
				connect.close();
			}
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	// this operation performs setting new row record to the database (employees)
	public static void setEmployeeDatabase(String EmployeeFname, String EmployeeMname, String Lname, String EmployeePosition, String EmployeeDateHired) {
	    try (Connection con = DriverManager.getConnection(Link, Root, P)) {
	        try (PreparedStatement p = con.prepareStatement("insert into employees (FirstName, MiddleName, LastName, Position, DateHired) values(?,?,?,?,?)")) {
	            p.setString(1, EmployeeFname);
	            p.setString(2, EmployeeMname);
	            p.setString(3, Lname);
	            p.setString(4, EmployeePosition);
	            p.setString(5, EmployeeDateHired);
	            
	            int index = p.executeUpdate();
	            System.out.println(index + " row inserted successfully!");

	            p.close();
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	// this operation performs about Updating new row record and save it to the database (employees)
	public static void UpdateEmployeeDatabase(String EmployeeFname, String EmployeeMname, String EmployeeLname, String EmployeePosition, String EmployeeDateHired, int ID) {
		
		try(Connection connect = DriverManager.getConnection(Link,Root,P)){
			try(PreparedStatement update = connect.prepareStatement("UPDATE employees SET FirstName =?, MiddleName = ?, LastName = ?, Position = ?, DateHired =? WHERE ID = ?")){
				update.setString(1, EmployeeFname);
				update.setString(2, EmployeeMname);
				update.setString(3, EmployeeLname);
				update.setString(4, EmployeePosition);
				update.setString(5, EmployeeDateHired);
				update.setInt(6, ID+1);
				
				 int i = update.executeUpdate();
				if(i > 0) {
					System.out.println("\nNew FirstName: " + EmployeeFname);
					System.out.println("New MiddleName: " + EmployeeMname);
					System.out.println("New LastName: " + EmployeeLname);
					System.out.println("New Position: " + EmployeePosition);
					System.out.println("New DateHired: " + EmployeeDateHired);
					System.out.println("Employee infos Successfully Updated!!");
				}
				else {
					System.out.println("Employee Infos Unsucessfully updated!");
				}
				update.close();
				connect.close();
			}
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	// this operation performs deletion of row record to the database (employees)
	public static void DeleteEmployeeData(String EmployeeFname, String EmployeeMname, String EmployeeLname, String EmployeePosition, String EmployeeDateHired, int ID) {
	    try (Connection connect = DriverManager.getConnection(Link, Root, P)) {
	        try (PreparedStatement delete = connect.prepareStatement("DELETE FROM employees WHERE FirstName = ? AND MiddleName = ? AND LastName = ? AND Position = ? AND DateHired = ? AND ID = ?")) {
	        	
	            delete.setString(1, EmployeeFname);
	            delete.setString(2, EmployeeMname);
	            delete.setString(3, EmployeeLname);
	            delete.setString(4, EmployeePosition);
	            delete.setString(5, EmployeeDateHired);
	            delete.setInt(6, ID+1);

	            System.out.println("\nDeleting with values: " + EmployeeFname + ", " + EmployeeMname + ", " + EmployeeLname + ", " + EmployeePosition + ", " + EmployeeDateHired + ", " + ID);
	            int rowsAffected = delete.executeUpdate();
	            if (rowsAffected > 0) {
	                System.out.println("\nDeleted FirstName: " + EmployeeFname);
	                System.out.println("Deleted MiddleName: " + EmployeeMname);
	                System.out.println("Deleted LastName: " + EmployeeLname);
	                System.out.println("Deleted Position: " + EmployeePosition);
	                System.out.println("Deleted DateHired: " + EmployeeDateHired);
	                System.out.println("Employee info Successfully Deleted!!");
	
	            } else {
	                System.out.println("No matching rows found for deletion.");
	            }
	            
	            // this will be the logics for refreshing the auto increment key of deletion afterwards
	            // in order to synchronized the index of JTable and database
	            try(Statement AlterTable = connect.createStatement()){
	            	
	            	// after the deletion of the row record, it will drop the column ID
	            	AlterTable.executeUpdate("ALTER TABLE employees DROP COLUMN ID");
	            	
	            	// after drop of ID, it will add a new column named ID for the auto_increment primary key 
	            	// FIRST means = it will display to the first column
	            	AlterTable.executeUpdate("ALTER TABLE employees ADD ID INT AUTO_INCREMENT PRIMARY KEY FIRST");
	            }
	            catch(Exception e) {
	            	e.printStackTrace();
	            }
	            
	            delete.close();
				connect.close();
	        }
	    } catch (Exception e) {
	    	e.printStackTrace();
	    }
	}
	
	// This operation performs a set of new images to the database (images)
	public static void setImages(String RecipeName, int RecipePrice, String imageNames, byte[] imageDatas) {
	    
	    try (Connection connect = DriverManager.getConnection(Link, Root, P)) {
	        try (PreparedStatement ps = connect.prepareStatement("INSERT INTO images (RecipeName, RecipePrice, imageName, imageData) VALUES (?,?,?,?)")) {
	                ps.setString(1, RecipeName);
	                ps.setInt(2, RecipePrice);
	                ps.setString(3, imageNames);
	                ps.setBytes(4, imageDatas);

	                int affectedRows = ps.executeUpdate();
	                if (affectedRows > 0) {
	                    System.out.println(affectedRows + " Successfully Affected!");
	                } else {
	                    System.out.println(affectedRows + " Unsuccessfully Affected!");
	                }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	// this operation performs deletion of row record to the database (employees)
		public static void DeleteImagesFromDatabase(String RecipeName, int RecipePrice, String imageNames, byte[] imageDatas, int ID) {
		    try (Connection connect = DriverManager.getConnection(Link, Root, P)) {
		        try (PreparedStatement delete = connect.prepareStatement("DELETE FROM images WHERE ID =  ? AND RecipeName = ? AND RecipePrice = ? AND imageName = ? AND imageData = ?")) {
		        	
		            delete.setInt(1, ID+1);
		            delete.setString(2, RecipeName);
		            delete.setInt(3, RecipePrice);
		            delete.setString(4, imageNames);
		            delete.setBytes(5, imageDatas);

		            int rowsAffected = delete.executeUpdate();
		            if (rowsAffected > 0) {
		                System.out.println("\nDeleted ID: " + ID);
		                System.out.println("Deleted RecipeName: " + RecipeName);
		                System.out.println("Deleted RecipePrice: " + RecipePrice);
		                System.out.println("Deleted imageName: " + imageNames);
		                System.out.println("Deleted imageDatas: " + imageDatas);
		                System.out.println("Employee info Successfully Deleted!!");
		
		            } else {
		                System.out.println("No matching rows found for deletion.");
		            }
		            
		            // this will be the logics for refreshing the auto increment key of deletion afterwards
		            // in order to synchronized the index of JTable and database
		            try(Statement AlterTable = connect.createStatement()){
		            	
		            	// after the deletion of the row record, it will drop the column ID
		            	AlterTable.executeUpdate("ALTER TABLE images DROP COLUMN ID");
		            	
		            	// after drop of ID, it will add a new column named ID for the auto_increment primary key 
		            	// FIRST means = it will display to the first column
		            	AlterTable.executeUpdate("ALTER TABLE images ADD ID INT AUTO_INCREMENT PRIMARY KEY FIRST");
		            }
		            catch(Exception e) {
		            	e.printStackTrace();
		            }
		            
		            delete.close();
					connect.close();
		        }
		    } catch (Exception e) {
		    	e.printStackTrace();
		    }
		}
	public static void setItemLists(List<String> RecipeName, List<Integer> RecipePrice, List<Integer> RecipeQuantity, String DatePurchased, String TimePurchased) {
	    try (Connection connect = DriverManager.getConnection(Link, Root, P)) {
	        try (PreparedStatement ps = connect.prepareStatement("INSERT INTO itemlists (RecipeName, RecipePrice, RecipeQuantity, Total, DatePurchased, TimePurchased) VALUES (?,?,?,?,?,?)")) {
	            	
	        	
	        	
	            for (int i = 0; i < RecipeName.size(); i++) {
	            	
	            	if(RecipeName.get(i).equals("Null") || RecipePrice.get(i) <= 0) {
	            		throw new Exception("Invalid!");
	            	}
	            	
	            	System.out.println("Recipe's Name: " + RecipeName.get(i));
	            	System.out.println("Recipe's Name: " + RecipePrice.get(i));
	            	System.out.println("Recipe's Name: " + RecipeQuantity.get(i));
	            	System.out.println("Recipe's Name: " + DatePurchased);
	            	System.out.println("Recipe's Name: " + TimePurchased);
	            	
	                int quantity = RecipeQuantity.get(i);
	                int price = RecipePrice.get(i);
	                int total = quantity * price; 
	             
	                
	                ps.setString(1, RecipeName.get(i));
	                ps.setInt(2, price);
	                ps.setInt(3, quantity); 
	                ps.setInt(4, total); 
	                ps.setString(5, (String)DatePurchased);
	                ps.setString(6, (String)TimePurchased);
	                
	                int affectedRows = ps.executeUpdate();
	                if (affectedRows > 0) {
	                    System.out.println(affectedRows + " Successfully Affected!");
	                } else {
	                    System.out.println(affectedRows + " Unsuccessfully Affected!");
	                }
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public static void getUserInfo(String Email, String Password) {
		try(Connection connect = DriverManager.getConnection(Link, Root, P)) {
			try(PreparedStatement ps = connect.prepareStatement("SELECT FirstName, LastName, Email, Password, Recoverycode FROM registration WHERE Email = ? AND Password = ?")) {
				ps.setString(1, Email);
				ps.setString(2, Password);
			
				ResultSet rs = ps.executeQuery();
				
				System.out.println("From the logged in: " + Email + " " + Password);
				
				if(rs.next()) {
					String firstName = rs.getString("FirstName");
					String lastName = rs.getString("LastName");
					String email = rs.getString("Email");
					String password = rs.getString("Password");
					String recoverycode = rs.getString("Recoverycode");
					System.out.println("EXTRACTED FROM DATABASE");
					System.out.println("FirstName: " + firstName);
					System.out.println("LastName: " + lastName);
					System.out.println("Email: " + email);
					System.out.println("Password: " + password);
					System.out.println("Recoverycode: " + recoverycode);
						
					AdminPanelSection.getAdminUsersInfo(firstName, lastName, email, password, recoverycode);
					CustomerPanelSection.getCustomerUsersInfo(firstName, lastName, email, password, recoverycode);
				}
				rs.close();
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
		// this operation involves updating a new credentials based from the user's input (Registration)
		public static void UpdateUserCridentials(String getFirstName,
												 String getLastName,
												 String getEmail,
										  		 String getPassword,
										  		 String getRecoveryCode) {
			
			try(Connection connect = DriverManager.getConnection(Link,Root,P)){
				int i = 0;
				
				try(PreparedStatement update = connect.prepareStatement("UPDATE registration SET FirstName = ?, LastName = ?, Email = ?, Password = ?"
																		+ " WHERE RecoveryCode = ?")){
					update.setString(1, getFirstName);
					update.setString(2, getLastName);
					update.setString(3, getEmail);
					update.setString(4, getPassword);
					update.setString(5, getRecoveryCode);
					
					i = update.executeUpdate();
					
					if(i > 0) {
						System.out.println("New FirstName: " + getFirstName);
						System.out.println("New LastName: " + getLastName);
						System.out.println("New Email: " + getEmail);
						System.out.println("New Password: " + getPassword);
						System.out.println("Sucessfully updated!");
					}
					else {
						System.out.println("Password unsucessfully updated!");
					}
					
					update.close();
					connect.close();
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
}
