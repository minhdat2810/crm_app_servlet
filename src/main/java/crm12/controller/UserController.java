package crm12.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm12.entity.RoleEntity;
import crm12.entity.TaskEntity;
import crm12.entity.UserEntity;
import crm12.services.TaskServices;
import crm12.services.UserServices;

@WebServlet(name = "userController", urlPatterns= {"/user", "/user-add", "/user-details"})
public class UserController extends HttpServlet {
	
	private UserServices userServices = new UserServices();
	private TaskServices taskServices = new TaskServices();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		//Lấy đường dẫn servlet mà user gọi
		String path = req.getServletPath();
		if(path.equals("/user")) {
			List<UserEntity> listUserEntities = userServices.getAll();
			req.setAttribute("listUsers", listUserEntities);
			req.getRequestDispatcher("user-table.jsp").forward(req,resp);
		} else if(path.equals("/user-add")) {
			
			List<RoleEntity> listRoleEntities = userServices.getAllRoles();
			
			req.setAttribute("listRoles", listRoleEntities);
			
			req.getRequestDispatcher("user-add.jsp").forward(req, resp);
		} else if(path.equals("/user-details")) {
			String id = req.getParameter("id");
			UserEntity userEntity = userServices.getById(Integer.parseInt(req.getParameter("id")));
			req.setAttribute("user", userEntity);
			List<TaskEntity> listTaskEntities = taskServices.getByUser(Integer.parseInt(req.getParameter("id")));
			req.setAttribute("listTasks", listTaskEntities);
			req.getRequestDispatcher("user-details.jsp").forward(req,resp);
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();
		if(path.equals("/user")) {
			
		} else if(path.equals("/user-add")) {
			UserEntity userEntity = new UserEntity();
			userEntity.setFullname(req.getParameter("fullname"));
			userEntity.setEmail(req.getParameter("email"));
			userEntity.setPassword(req.getParameter("password"));
			userEntity.setPhone(req.getParameter("phone"));
			userEntity.setRoleId(Integer.parseInt(req.getParameter("role")));
			boolean insertUsers = userServices.insertUsers(userEntity);
			req.getRequestDispatcher("user-add.jsp").forward(req, resp);
		}
		
	}
	
}
