package crm12.services;

import java.util.List;

import crm12.entity.RoleEntity;
import crm12.entity.UserEntity;
import crm12.repository.RoleRepository;
import crm12.repository.UserRepository;

public class UserServices {
	
	private UserRepository userRepository = new UserRepository();
	private RoleRepository roleRepository = new RoleRepository();
	
	public List<UserEntity> getAll(){
		List<UserEntity> listUserEntities = userRepository.findAll();
		
		return listUserEntities;
	}
	
	public List<RoleEntity> getAllRoles(){
		return roleRepository.findAll();
	}
	
	public List<UserEntity> getUserByEmailAndPassword(String email, String password) {
		List<UserEntity> listUserEntities = userRepository.findByEmailAndPassword(email, password);
		return listUserEntities;
	}
	
	public UserEntity getById(int id) {
		return userRepository.findById(id);
	}
	
	public boolean insertUsers(UserEntity userEntity) {
		return userRepository.add(userEntity)>0;
	}
}
