package com.nit.sbean;

public class TreatmentDetails {
	public double consultationFee;
	public double medicineCharges;
	 

	public TreatmentDetails(double consultationFee, double medicineCharges) {
		System.out.println("TreatmentDetails.TreatmentDetails()");
		this.consultationFee = consultationFee;
		this.medicineCharges = medicineCharges;
	}
}
