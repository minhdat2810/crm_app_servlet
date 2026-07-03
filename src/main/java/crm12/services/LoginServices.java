package crm12.services;

import java.util.List;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;

import crm12.entity.UserEntity;
import crm12.repository.UserRepository;

public class LoginServices {
	private UserRepository userRepository = new UserRepository();
	
	public String checkLogin(String email, String password, String remember, HttpServletResponse resp) {
		String message = "Đăng nhập thất bại!";
		List<UserEntity> listUserEntities = userRepository.findByEmailAndPassword(email, password);
		if(listUserEntities.size() > 0) {
			//Kiểm tra có click vào checkbox ghi nhớ tài khoản hay không
			if(remember != null) {
				//Có check
				//Tạo Cookie
				Cookie cEmail = new Cookie("email", email);
				Cookie cPassword = new Cookie("password", password);
				
				resp.addCookie(cEmail);
				resp.addCookie(cPassword);
			}
			message = "Đăng nhập thành công!";
			Cookie cRole = new Cookie("role", listUserEntities.get(0).getRoleName());
			Cookie cUserId = new Cookie("user_id", String.valueOf(listUserEntities.get(0).getId()));
			resp.addCookie(cUserId);
			resp.addCookie(cRole);
			try {
				
				resp.sendRedirect("/crm12/home");
			} catch (Exception e) {
				
			}
		}
		return message;
	}
}
