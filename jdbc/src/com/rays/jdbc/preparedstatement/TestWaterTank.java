package com.rays.jdbc.preparedstatement;



public class TestWaterTank {

	public static void main(String[] args) throws Exception {
		
		WaterTankBean bean = new WaterTankBean();
		
//	    bean.setId(4);
//		bean.setTankCode("116");
//		bean.setLocation("ward 80");
//		bean.setCapacityLiters(130);
//		bean.setCurrentLevel(80);
//		bean.setLastCleaningDate(java.sql.Date.valueOf("2026-11-26"));
////		
		WaterTankModel model = new WaterTankModel();
//		int id = model.add(bean);
//		
//		System.out.println("update at id: "+id);
		
//		bean.setId(2);
//		int id = model.delete(bean);
		
//		
//		System.out.println("update at id: "+id);
		
		bean.setId(4);
		bean.setLocation("ward 75");
		
		int id = model.update(bean);
		
		System.out.println("update at id: "+id);
	}
	
}
