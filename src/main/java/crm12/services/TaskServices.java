package crm12.services;

import java.util.List;

import crm12.entity.JobEntity;
import crm12.entity.TaskEntity;
import crm12.entity.UserEntity;
import crm12.repository.JobRepository;
import crm12.repository.TaskRepository;
import crm12.repository.UserRepository;

public class TaskServices {
	private TaskRepository taskRepository = new TaskRepository();
	private UserRepository userRepository = new UserRepository();
	private JobRepository jobRepository =  new JobRepository();
	
	public List<TaskEntity>getAll(){
		
		return taskRepository.findAll();
	}
	
	public TaskEntity getById(int id){
		
		return taskRepository.findById(id);
	}
	
public List<TaskEntity>getByUser(int user_id){
		
		return taskRepository.findByUser(user_id);
	}
	
	public List<UserEntity>getAllUsers(){
		return userRepository.findAll();
	}
	
	public List<JobEntity>getAllJobs(){
		return jobRepository.findAll();
	}
	
	public boolean insertTasks(TaskEntity taskEntity) {
		return taskRepository.add(taskEntity)>0;
	}
	
	public boolean updateTasks(TaskEntity taskEntity) {
		return taskRepository.update(taskEntity)>0;
	}
}
