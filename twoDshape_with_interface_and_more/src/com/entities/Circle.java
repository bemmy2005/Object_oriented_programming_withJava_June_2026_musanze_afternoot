package com.entities;

import com.interfaces.TwoDShaper;

public class Circle implements TwoDShaper{
private double radius;

public double getRadius() {
	return radius;
}

public void setRadius(double radius) {
	this.radius = radius;
}

@Override
public double getarea() {
	// TODO Auto-generated method stub
	return this.radius*this.radius*Math.PI;
}

@Override
public double getperimeter() {
	// TODO Auto-generated method stub
	return this.radius*(Math.PI*2);
}

@Override
public String toString() {
	return "Circle [radius=" + radius + ", getRadius()=" + getRadius() + ", getarea()=" + getarea() + "]";
}

}
