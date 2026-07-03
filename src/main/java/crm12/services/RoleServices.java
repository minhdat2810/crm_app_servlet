package crm12.services;

import java.util.List;

import crm12.entity.RoleEntity;
import crm12.repository.RoleRepository;

public class RoleServices {
	
	private RoleRepository roleRepository = new RoleRepository();

	public List<RoleEntity> getAll(){
		return roleRepository.findAll();
	}
	
	public boolean insertRoles(RoleEntity roleEntity) {
		return roleRepository.add(roleEntity)>0;
	}
}
