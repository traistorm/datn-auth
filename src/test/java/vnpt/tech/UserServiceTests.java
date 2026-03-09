package vnpt.tech;

import org.junit.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vnpt.tech.umgr.models.User;
import vnpt.tech.umgr.repositories.UserRepository;
import vnpt.tech.umgr.services.AuthService;
import vnpt.tech.umgr.services.PrivilegeService;
import vnpt.tech.umgr.services.RoleService;
import vnpt.tech.umgr.services.UserService;

@Service
public class UserServiceTests {
	private static Logger logger = LoggerFactory.getLogger(UserServiceTests.class);
	@Autowired
	private UserService userService;
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private AuthService authService;

	@Autowired
	private RoleService roleService;

	@Autowired
	private PrivilegeService privilegeService;

	public void crudUser() {
		User user = new User();
		String randomAccount = System.currentTimeMillis() +"_test@mailinator.com";
		user.setEmail(randomAccount);
		user.setPassword("123456");
		user.setTenantId(1L);
		//test create
		user = userService.create(user);
		Assert.assertTrue(user.getId()!=null);
		//test get by id
		User created = userService.get(user.getId());
		Assert.assertEquals(randomAccount,created.getEmail());

		//test update
		String fullName = "Fullname testing";
		created.setFullName(fullName);
		userService.update(created.getId(),created);
		User updated = userService.get(created.getId());
		Assert.assertEquals(fullName,updated.getFullName());



		//test delete
		userService.delete(created);
		Assert.assertEquals(userRepository.exists(created.getId()),false);

	}
}
