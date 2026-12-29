package com.rays.jdbc.preparedstatement;

import java.sql.Date;

public class WaterTankBean {

	private int id;
	private String tankCode;
	private String location;
	private int capacityLiters;
	private int currentLevel;
	private Date lastCleaningDate;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTankCode() {
		return tankCode;
	}
	public void setTankCode(String tankCode) {
		this.tankCode = tankCode;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public int getCapacityLiters() {
		return capacityLiters;
	}
	public void setCapacityLiters(int capacityLiters) {
		this.capacityLiters = capacityLiters;
	}
	public int getCurrentLevel() {
		return currentLevel;
	}
	public void setCurrentLevel(int currentLevel) {
		this.currentLevel = currentLevel;
	}
	public Date getLastCleaningDate() {
		return lastCleaningDate;
	}
	public void setLastCleaningDate(Date lastCleaningDate) {
		this.lastCleaningDate = lastCleaningDate;
	}
	
	
	
	
	
}
