package com.entities;

import com.interfaces.TwoDShaper;

public class Triangle implements TwoDShaper{
private double h;
private double b;
private double hy;
public double getH() {
	return h;
}
public void setH(double h) {
	this.h = h;
}
public double getB() {
	return b;
}
public void setB(double b) {
	this.b = b;
}
public double getHy() {
	return hy;
}
public void setHy(double hy) {
	this.hy = hy;
}
@Override
public double getarea() {
	// TODO Auto-generated method stub
	return (this.h*this.b)/2;
}
@Override
public double getperimeter() {
	// TODO Auto-generated method stub
	return this.b+this.h+this.hy;
}
@Override
public String toString() {
	return "Triangle [h=" + h + ", b=" + b + ", hy=" + hy + ", getH()=" + getH() + ", getB()=" + getB() + ", getHy()="
			+ getHy() + ", getarea()=" + getarea() + ", getperimeter()=" + getperimeter() + "]";
}

}
