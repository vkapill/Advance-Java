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
////		```1
		WaterTankModel model = new WaterTankModel(); 
//		int id = model.add(bean);
//		
//		System.out.println("update at id: "+id);
		
//		bean.setId(2);
//		int id = model.delete(bean);
		
//		
//		System.out.println("update at id: "+id);
//		
//		bean.setId(4);
//		bean.setLocation("ward 75");
//		
//		int id = model.update(bean);
//		
//		System.out.println("update at id: "+id);
		
		testFindByPk();
		
		
	}

	private static void testFindByPk() throws Exception {
		// TODO Auto-generated method stub
		WaterTankBean bean = new WaterTankBean();
		WaterTankModel model = new WaterTankModel();
		
		bean = model.findByPk(1);
		
		if (bean != null) {
		
		System.out.println(bean.getId());
		System.out.println(bean.getTankCode());
		System.out.println(bean.getLocation());
		System.out.println(bean.getCapacityLiters());
		System.out.println(bean.getCurrentLevel());
		System.out.println(bean.getLastCleaningDate());
		
		} else {
			System.out.println("record not found");
		}
	}
	
}
