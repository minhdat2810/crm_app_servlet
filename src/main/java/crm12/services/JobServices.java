package crm12.services;

import java.util.List;

import crm12.entity.JobEntity;
import crm12.entity.TaskEntity;
import crm12.repository.JobRepository;

public class JobServices {
	private JobRepository jobRepository = new JobRepository();
	
	public List<JobEntity>getAll(){
		return jobRepository.findAll();
	}
	
	public List<TaskEntity>getTaskByJobId(int jobId){
		return jobRepository.findTaskByJobId(jobId);
	}
	
	public boolean insertJobs(JobEntity jobEntity) {
		return jobRepository.add(jobEntity)>0;
	}
}
