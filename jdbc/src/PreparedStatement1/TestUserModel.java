package PreparedStatement1;

public class TestUserModel {

	public static void main(String[] args) throws Exception {
		
//		testFindByPk();
		testAuthenticate();
		
	}

	private static void testAuthenticate() throws Exception {
		// TODO Auto-generated method stub
		
		UserBean bean = new UserBean();
		UserModel model = new UserModel();
		
		bean = model.authenticate("@hhkk", "mahan123");
		
		if (bean != null) {
			
			System.out.println(bean.getId());
			System.out.println(bean.getFirsttName());
			System.out.println(bean.getPassword());
			System.out.println(bean.getDob());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLogin());
			
		} else {
			
			System.out.println("invalid credentials");
			
		}
		
	}

	private static void testFindByPk() throws Exception {
		// TODO Auto-generated method stub
		
		UserBean bean = new UserBean();
		UserModel model = new UserModel();
		
		bean = model.findByPk(2);
		
		if(bean != null) {
			
			System.out.println(bean.getId());
			System.out.println(bean.getFirsttName());
			System.out.println(bean.getPassword());
			System.out.println(bean.getDob());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLogin());
			
		} else {
			
			System.out.println("record not found");
			
		}
		
	}
	
}
