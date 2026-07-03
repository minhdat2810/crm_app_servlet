package crm12.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm12.entity.JobEntity;
import crm12.entity.TaskEntity;
import crm12.entity.UserEntity;
import crm12.services.TaskServices;

@WebServlet(name="taskController", urlPatterns= {"/task","/task-add"})
public class TaskController extends HttpServlet {
	private TaskServices taskServices = new TaskServices();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();
		if(path.equals("/task")) {
			List<TaskEntity> listTaskEntities = taskServices.getAll();
			req.setAttribute("listTasks", listTaskEntities);
			req.getRequestDispatcher("task.jsp").forward(req,resp);
		} else if(path.equals("/task-add")){
			List<UserEntity> listUserEntities = taskServices.getAllUsers();
			req.setAttribute("listUsers", listUserEntities);
			List<JobEntity> listJobEntities = taskServices.getAllJobs();
			req.setAttribute("listJobs", listJobEntities);
			req.getRequestDispatcher("task-add.jsp").forward(req, resp);
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();
		if(path.equals("/task")) {
			
		} else if(path.equals("/task-add")) {
			TaskEntity taskEntity = new TaskEntity();
			taskEntity.setName(req.getParameter("name"));
			taskEntity.setStartDate(LocalDate.parse(req.getParameter("start_date")));
			taskEntity.setEndDate(LocalDate.parse(req.getParameter("end_date")));
			taskEntity.setUserId(Integer.parseInt(req.getParameter("user")));
			taskEntity.setJobId(Integer.parseInt(req.getParameter("job")));
			boolean insertTasks = taskServices.insertTasks(taskEntity);
			req.getRequestDispatcher("task-add.jsp").forward(req, resp);
		}
	}
	
}
