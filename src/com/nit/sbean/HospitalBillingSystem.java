package com.nit.sbean;

public class HospitalBillingSystem {
	TreatmentDetails treatmentDetails;
	RoomDetails roomDetails;
	double serviceTaxPercentage;
	public HospitalBillingSystem(TreatmentDetails treatmentDetails, RoomDetails roomDetails,
			double serviceTaxPercentage) {
		System.out.println("HospitalBillingSystem.HospitalBillingSystem()");
		this.treatmentDetails = treatmentDetails;
		this.roomDetails = roomDetails;
		this.serviceTaxPercentage = serviceTaxPercentage;
	}
	
	public double generateFinalBill() {
		double base = treatmentDetails.consultationFee + treatmentDetails.medicineCharges;
		double roomCost = roomDetails.roomChargePerDay * roomDetails.numberOfDays;
		double total = base + roomCost;
		total = total + (total * serviceTaxPercentage / 100);
		return total;
		
	}
}
