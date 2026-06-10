package com.entities;

import com.interfaces.TwoDShaper;

public class Square implements TwoDShaper{
private double side;

public double getSide() {
	return side;
}

public void setSide(double side) {
	this.side = side;
}

@Override
public double getarea() {
	// TODO Auto-generated method stub
	return this.side*this.side;
}

@Override
public double getperimeter() {
	// TODO Auto-generated method stub
	return (this.side*4);
}

@Override
public String toString() {
	return "Square [side=" + side + ", getarea()=" + getarea() + ", getperimeter()=" + getperimeter() + "]";
}

}
