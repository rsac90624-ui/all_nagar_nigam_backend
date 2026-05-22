package com.example.All_NN_Backend_Mobile.dto;

import java.util.List;

public class ZoneResponse {
	private boolean hasZone;
    private List<String> zones;
	public boolean isHasZone() {
		return hasZone;
	}
	public void setHasZone(boolean hasZone) {
		this.hasZone = hasZone;
	}
	public List<String> getZones() {
		return zones;
	}
	public void setZones(List<String> zones) {
		this.zones = zones;
	}
    
    

}
