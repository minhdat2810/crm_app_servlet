package crm12.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import crm12.MysqlConfig;
import crm12.entity.UserEntity;

/**
 * Quản lý tất cả câu truy vấn liên quan tới bảng user
 */
public class UserRepository {
	
	/*
	 * quy tắc đặt tên hàm dựa vào câu truy vấn
	 * select -> find
	 * where -> by
	 * username = ' ' -> username
	 * 
	 * ví dụ: select * from user where username = ' '
	 * -> findByUsername();
	 */
	
	public List<UserEntity> findAll(){
		List<UserEntity> listUserEntities = new ArrayList<UserEntity>();
		String query = "SELECT u.id, first_name, last_name, fullname,  email, r.name as role_name\r\n"
				+ "FROM users u\r\n"
				+ "JOIN roles r ON u.role_id = r.id";
		try {
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			ResultSet resultSet = statement.executeQuery();
			while(resultSet.next()) {
				UserEntity userEntity = new UserEntity();
				userEntity.setId(resultSet.getInt("id"));
				userEntity.setFirstName(resultSet.getString("first_name"));
				userEntity.setLastName(resultSet.getString("last_name"));
				userEntity.setEmail(resultSet.getString("email"));
				userEntity.setRoleName(resultSet.getString("role_name"));
				userEntity.setFullname(resultSet.getString("fullname"));
				
				listUserEntities.add(userEntity);
			}
		}catch (Exception e) {
			System.out.println("Loi findAll " + e.getMessage());
		}
		
		return listUserEntities;
	}
	
	public List<UserEntity> findByEmailAndPassword(String email, String password){
		List<UserEntity> listUserEntities = new ArrayList<UserEntity>();
		
		try {
			//Bước 1: Chuẩn bị câu truy vấn
			String query = "SELECT u.id, u.fullname, u.email, r.name FROM users u JOIN roles r ON u.role_id = r.id WHERE u.email = ? AND u.password = ?";
			//Bước 2: Mở kết nối tới CSDL							? số 1				? số 2
			Connection connection = MysqlConfig.getConnection();
			//Bước 3: Truyền câu truy vấn vào kết nối mới vừa mở truyền tham số (nếu có)
			PreparedStatement statement = connection.prepareStatement(query);
			//Truyền tham số vào dấu ? ở câu query
			statement.setString(1, email);
			statement.setString(2, password);
			//Bước 4: thực thi câu truy vấn
			//xài executeQuery : Khi câu truy vấn là câu SELECT (trả về cái bảng như bên mysql)
			//xài executeUpdate: Không phải là câu SELECT (trả về số dòng bị ảnh hưởng)
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				UserEntity userEntity = new UserEntity();
				userEntity.setId(resultSet.getInt("id"));
				userEntity.setFullname(resultSet.getString("fullname"));
				userEntity.setRoleName(resultSet.getString("name"));
				userEntity.setEmail(resultSet.getString("email"));
				
				listUserEntities.add(userEntity);
			}
		} catch(Exception e) {
			System.out.println("Error: findByEmailAndPassword" + e.getMessage());
		}
		
		return listUserEntities;
	}
	
	public UserEntity findById(int id){ 	
		UserEntity userEntity = new UserEntity();
		
		try {
			String query = "SELECT fullname, email FROM users WHERE id = ?";
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setInt(1, id);
			
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				userEntity.setId(id);
				userEntity.setFullname(resultSet.getString("fullname"));
				userEntity.setEmail(resultSet.getString("email"));
				
			}
		} catch(Exception e) {
			System.out.println("Error: findById" + e.getMessage());
		}
		
		return userEntity;
	}
	
	public int add(UserEntity userEntity) {
		int numberOfNewUsers = 0;
		try {
			String query = "INSERT INTO users(email, password, fullname, role_id, phone) VALUES (?,?,?,?,?)";
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setString(1, userEntity.getEmail());
			statement.setString(2, userEntity.getPassword());
			statement.setString(3, userEntity.getFullname());
			statement.setInt(4, userEntity.getRoleId());
			statement.setString(5, userEntity.getPhone());
			numberOfNewUsers = statement.executeUpdate();
		} catch(Exception e) {
			System.out.println("Error: addUser" + e.getMessage());
		}
		return numberOfNewUsers;
	}
	
}
