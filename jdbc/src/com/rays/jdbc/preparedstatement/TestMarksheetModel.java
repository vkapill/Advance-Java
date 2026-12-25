package com.rays.jdbc.preparedstatement;

public class TestMarksheetModel {

	public static void main(String[] args) throws Exception {
		
		MarksheetBean bean = new MarksheetBean();
		
		bean.setId(1);
		bean.setRollNo("21");
		bean.setName("savan");
		bean.setPhy(33);
		bean.setChm(33);
		bean.setMaths(33);
		
	    MarksheetModel model = new MarksheetModel();
	    
	    int id = model.add(bean);
	    System.out.println("record inserted at id: "+id);
	    
		
	}
	
}
