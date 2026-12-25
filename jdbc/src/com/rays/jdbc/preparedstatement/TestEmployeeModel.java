package com.rays.jdbc.preparedstatement;

public class TestEmployeeModel {

	public static void main(String[] args) throws Exception {
		
		EmployeeBean bean = new EmployeeBean();
		
//		bean.setId(15);
//		bean.setName("mukesh");
//		bean.setCompany("tcs");
//		bean.setSalary(46000);
//		bean.setDept_id(10);
//		
//		
//		EmployeeModel model = new EmployeeModel();
//		
//		int id = model.add(bean);
//		System.out.println("record inserted at id: "+id);
		
		bean.setSalary(25000);
		bean.setId(6);
		
		EmployeeModel model = new EmployeeModel();
		
		int id = model.update(bean);
		System.out.println("record inserted at id: "+ id);
		
	}
	
}
