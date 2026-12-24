package com.rays.jdbc.preparedstatement;

public class TestMarksheetModel {

	public static void main(String[] args) throws Exception {
		
		MarksheetBean bean = new MarksheetBean();
		
		bean.setId(15);
		bean.setName("mukesh");
		bean.setCompany("tcs");
		bean.setSalary(46000);
		bean.setDept_id(10);
		
		
		MarksheetModel model = new MarksheetModel();
		
		int id = model.add(bean);
		System.out.println("record inserted at id: "+id);
		
		bean.setId(16);
		bean.setName("mohan");
		bean.setCompany("infosys");
		bean.setSalary(40000);
		bean.setDept_id(10);
		
		
		id = model.add(bean);
		System.out.println("record inserted at id: "+id);
	}
	
}
