package crm12.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import crm12.MysqlConfig;
import crm12.entity.TaskEntity;

public class TaskRepository {
	public List<TaskEntity> findAll(){
		List<TaskEntity> listTasks = new ArrayList<TaskEntity>();
		try {
			String query = "SELECT t.id, t.name, j.name as job_name, u.fullname, t.start_date, t.end_date, s.name as status\r\n"
					+ "FROM tasks t\r\n"
					+ "JOIN users u ON t.user_id = u.id\r\n"
					+ "JOIN jobs j ON t.job_id = j.id\r\n"
					+ "JOIN status s ON t.status_id = s.id";
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			ResultSet resultSet = statement.executeQuery();
			while(resultSet.next()) {
				TaskEntity taskEntity = new TaskEntity();
				taskEntity.setId(resultSet.getInt("id"));
				taskEntity.setName(resultSet.getString("name"));
				taskEntity.setStartDate(LocalDate.parse(resultSet.getString("start_date")));
				taskEntity.setEndDate(LocalDate.parse(resultSet.getString("end_date")));
				taskEntity.setFullName(resultSet.getString("fullname"));
				taskEntity.setJobName(resultSet.getString("job_name"));
				taskEntity.setStatusName(resultSet.getString("status"));
				
				listTasks.add(taskEntity);
			}
			
		} catch (Exception e) {
			System.out.println("findAll" + e.getMessage());
		}
		return listTasks;
	}
	
	public TaskEntity findById(int id){
		TaskEntity taskEntity = new TaskEntity();
		try {
			String query = "SELECT t.name, j.name as job_name, t.start_date, t.end_date, t.status_id, s.name as status\r\n"
					+ "		FROM tasks t\r\n"
					+ "		JOIN jobs j ON t.job_id = j.id\r\n"
					+ "		JOIN status s ON t.status_id = s.id\r\n"
					+ "		WHERE t.id = ?";
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setInt(1, id);
			ResultSet resultSet = statement.executeQuery();
			while(resultSet.next()) {
				
				taskEntity.setName(resultSet.getString("name"));
				taskEntity.setJobName(resultSet.getString("job_name"));
				taskEntity.setStartDate(LocalDate.parse(resultSet.getString("start_date")));
				taskEntity.setEndDate(LocalDate.parse(resultSet.getString("end_date")));
				taskEntity.setStatusId(resultSet.getInt("status_id"));
				taskEntity.setStatusName(resultSet.getString("status"));
				
				
			}
			
		} catch (Exception e) {
			System.out.println("findById" + e.getMessage());
		}
		return taskEntity;
	}
	
	public List<TaskEntity> findByUser(int user_id){
		List<TaskEntity> listTasks = new ArrayList<TaskEntity>();
		try {
			String query = "SELECT t.id, t.name, j.name as job_name, t.start_date, t.end_date, t.status_id, s.name as status\r\n"
					+ "		FROM tasks t\r\n"
					+ "		JOIN users u ON t.user_id = u.id\r\n"
					+ "		JOIN jobs j ON t.job_id = j.id\r\n"
					+ "		JOIN status s ON t.status_id = s.id\r\n"
					+ "		WHERE t.user_id = ?";
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setInt(1, user_id);
			ResultSet resultSet = statement.executeQuery();
			while(resultSet.next()) {
				TaskEntity taskEntity = new TaskEntity();
				taskEntity.setId(resultSet.getInt("id"));
				taskEntity.setName(resultSet.getString("name"));
				taskEntity.setJobName(resultSet.getString("job_name"));
				taskEntity.setStartDate(LocalDate.parse(resultSet.getString("start_date")));
				taskEntity.setEndDate(LocalDate.parse(resultSet.getString("end_date")));
				taskEntity.setStatusId(resultSet.getInt("status_id"));
				taskEntity.setStatusName(resultSet.getString("status"));
				
				listTasks.add(taskEntity);
			}
			
		} catch (Exception e) {
			System.out.println("findByUser" + e.getMessage());
		}
		return listTasks;
	}
	
	public int add(TaskEntity taskEntity) {
		int numberOfNewTasks = 0;
		try {
			String query = "INSERT INTO tasks(name, start_date, end_date, user_id, job_id, status_id) VALUES (?,?,?,?,?,1)";
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setString(1, taskEntity.getName());
			statement.setDate(2, java.sql.Date.valueOf(taskEntity.getStartDate()));
			statement.setDate(3, java.sql.Date.valueOf(taskEntity.getEndDate()));
			statement.setInt(4, taskEntity.getUserId());
			statement.setInt(5, taskEntity.getJobId());
			numberOfNewTasks = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error: addTask" + e.getMessage());
		}
		return numberOfNewTasks;
	}
	
	public int update(TaskEntity taskEntity) {
		int numberOfUpdatedTasks = 0;
		try {
			String query = "UPDATE tasks SET name = ?, start_date = ?, end_date = ?, status_id = ? WHERE id = ?";
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setString(1, taskEntity.getName());
			statement.setDate(2, java.sql.Date.valueOf(taskEntity.getStartDate()));
			statement.setDate(3, java.sql.Date.valueOf(taskEntity.getEndDate()));
			statement.setInt(4, taskEntity.getStatusId());
			statement.setInt(5, taskEntity.getId());
			numberOfUpdatedTasks = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error: updateTask" + e.getMessage());
		}
		return numberOfUpdatedTasks;
	}
}
