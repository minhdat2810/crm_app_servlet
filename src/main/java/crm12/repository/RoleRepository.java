package crm12.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import crm12.MysqlConfig;
import crm12.entity.RoleEntity;

public class RoleRepository {
	
	public List<RoleEntity> findAll(){
		List<RoleEntity> listRoles = new ArrayList<RoleEntity>();
		
		try {
			String query = "SELECT * FROM roles";
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				RoleEntity roleEntity = new RoleEntity();
				roleEntity.setId(resultSet.getInt("id"));
				roleEntity.setName(resultSet.getString("name"));
				roleEntity.setDescription(resultSet.getString("description"));
				
				listRoles.add(roleEntity);
			}
		} catch(Exception e) {
			System.out.println("findAll" + e.getMessage());
		}
		
		return listRoles;
	}
	
	public int add(RoleEntity roleEntity) {
		int numberOfNewRoles = 0;
		try {
			String query = "INSERT INTO roles(name, description) VALUES (?,?)";
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setString(1, roleEntity.getName());
			statement.setString(2, roleEntity.getDescription());
			numberOfNewRoles = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error: addRole" + e.getMessage());
		}
		return numberOfNewRoles;
	}
}
