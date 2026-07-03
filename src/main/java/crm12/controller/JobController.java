package crm12.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm12.entity.JobEntity;
import crm12.entity.TaskEntity;
import crm12.services.JobServices;

@WebServlet(name="jobController", urlPatterns= {"/job","/job-add","/job-details"})
public class JobController extends HttpServlet {
	
	private JobServices jobServices = new JobServices();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();
		List<JobEntity> listJobEntities = jobServices.getAll();
		if(path.equals("/job")) {
			req.setAttribute("listJobs", listJobEntities);
			req.getRequestDispatcher("groupwork.jsp").forward(req,resp);
		} else if(path.equals("/job-add")) {
			req.getRequestDispatcher("groupwork-add.jsp").forward(req, resp);
		} else if(path.equals("/job-details")) {
			String id = req.getParameter("id");
			List<TaskEntity> listTaskEntities = jobServices.getTaskByJobId(Integer.parseInt(req.getParameter("id")));
			req.setAttribute("listTasks", listTaskEntities);
			req.getRequestDispatcher("groupwork-details.jsp").forward(req, resp);
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();
		if(path.equals("/job")) {
			
		} else if(path.equals("/job-add")) {
			JobEntity jobEntity = new JobEntity();
			jobEntity.setName(req.getParameter("name"));
			jobEntity.setStartDate(LocalDate.parse(req.getParameter("start_date")));
			jobEntity.setEndDate(LocalDate.parse(req.getParameter("end_date")));
			boolean insertJobs = jobServices.insertJobs(jobEntity);
			req.getRequestDispatcher("groupwork-add.jsp").forward(req, resp);
		}
	}
}
