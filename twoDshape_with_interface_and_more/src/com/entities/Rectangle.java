package com.entities;

import com.interfaces.TwoDShaper;

public class Rectangle implements TwoDShaper{

	private double l;
	private double w;
	public double getL() {
		return l;
	}
	public void setL(double l) {
		this.l = l;
	}
	public double getW() {
		return w;
	}
	public void setW(double w) {
		this.w = w;
	}
	@Override
	public double getarea() {
		// TODO Auto-generated method stub
		return this.l*this.w;
	}
	@Override
	public double getperimeter() {
		// TODO Auto-generated method stub
		return (this.l+this.w)*2;
	}
	@Override
	public String toString() {
		return "Rectangle [l=" + l + ", w=" + w + ", getL()=" + getL() + ", getW()=" + getW() + ", getarea()="
				+ getarea() + ", getperimeter()=" + getperimeter() + "]";
	}
	
	
}
