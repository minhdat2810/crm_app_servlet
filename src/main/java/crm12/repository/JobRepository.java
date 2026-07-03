package crm12.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import crm12.MysqlConfig;
import crm12.entity.JobEntity;
import crm12.entity.TaskEntity;

public class JobRepository {
	
	public List<JobEntity>findAll(){
		List<JobEntity> listJobs = new ArrayList<JobEntity>();
		
		try {
			String query = "SELECT * FROM jobs";
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				JobEntity jobEntity = new JobEntity();
				jobEntity.setId(resultSet.getInt("id"));
				jobEntity.setName(resultSet.getString("name"));
				jobEntity.setStartDate(LocalDate.parse(resultSet.getString("start_date")));
				jobEntity.setEndDate(LocalDate.parse(resultSet.getString("end_date")));
				
				listJobs.add(jobEntity);
			}
				
		} catch (Exception e) {
			System.out.println("findAll" + e.getMessage());
		}
		return listJobs;
	}
	
	public List<TaskEntity> findTaskByJobId(int jobId){
		List<TaskEntity> listTasks = new ArrayList<TaskEntity>();
		String query = "SELECT t.name, u.fullname, t.status_id \r\n"
				+ "FROM tasks t JOIN users u ON t.user_id = u.id\r\n"
				+ "WHERE t.job_id = ?";
		try {
			Connection connection = MysqlConfig.getConnection();
	        PreparedStatement statement = connection.prepareStatement(query);
	        statement.setInt(1, jobId);
	        ResultSet resultSet = statement.executeQuery();
	        while(resultSet.next()) {
	        	TaskEntity task = new TaskEntity();
	        	task.setName(resultSet.getString("name"));
	        	task.setFullName(resultSet.getString("fullname"));
	        	task.setStatusId(resultSet.getInt("status_id"));
	        	listTasks.add(task);
	        }       
		} catch (Exception e) {
			System.out.println("Error: findTaskByJobId " + e.getMessage());
		}
		return listTasks;
	}
	
	public int add(JobEntity jobEntity) {
		int numberOfNewJobs = 0;
		try {
			String query = "INSERT INTO jobs(name, start_date, end_date) VALUES (?,?,?)";
			Connection connection = MysqlConfig.getConnection();
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setString(1, jobEntity.getName());
			statement.setDate(2, java.sql.Date.valueOf(jobEntity.getStartDate()));
			statement.setDate(3, java.sql.Date.valueOf(jobEntity.getEndDate()));
			numberOfNewJobs = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error: addJob" + e.getMessage());
		}
		return numberOfNewJobs;
	}
}
