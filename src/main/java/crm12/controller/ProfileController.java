package crm12.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm12.entity.TaskEntity;
import crm12.entity.UserEntity;
import crm12.services.TaskServices;
import crm12.services.UserServices;



@WebServlet(name="profileController", urlPatterns= {"/profile","/profile-edit"})
public class ProfileController extends HttpServlet {

private TaskServices taskServices = new TaskServices();
private UserServices userServices = new UserServices();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();
		if(path.equals("/profile")) {
			Cookie[] cookies = req.getCookies();
			String id = "";
			
			for(Cookie cookie: cookies) {
				if(cookie.getName().equals("user_id")) {
					id = cookie.getValue();
				}
			}
			
			UserEntity userEntity = userServices.getById(Integer.parseInt(id));
			req.setAttribute("user", userEntity);
			List<TaskEntity> listTaskEntities = taskServices.getByUser(userEntity.getId());
			req.setAttribute("listTasks", listTaskEntities);
			req.getRequestDispatcher("profile.jsp").forward(req,resp);
		} else if(path.equals("/profile-edit")){
			String id = req.getParameter("id");
			TaskEntity taskById = taskServices.getById(Integer.parseInt(req.getParameter("id")));
			req.setAttribute("taskId", id);
			req.setAttribute("taskById", taskById);
			req.getRequestDispatcher("profile-edit.jsp").forward(req, resp);
			System.out.println("kiemtra " + taskById.getStatusName());
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();
		if(path.equals("/profile")) {
			
		} else if(path.equals("/profile-edit")) {
			
			TaskEntity taskEntity = new TaskEntity();
			taskEntity.setName(req.getParameter("name"));
			taskEntity.setStartDate(LocalDate.parse(req.getParameter("start_date")));
			taskEntity.setEndDate(LocalDate.parse(req.getParameter("end_date")));
			taskEntity.setStatusId(Integer.parseInt(req.getParameter("status_id")));
			taskEntity.setId(Integer.parseInt(req.getParameter("id")));
			boolean updateTasks = taskServices.updateTasks(taskEntity);
			req.getRequestDispatcher("profile-edit.jsp").forward(req, resp);
		}
	}
}
