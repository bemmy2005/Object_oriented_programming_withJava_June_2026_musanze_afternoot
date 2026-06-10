package com.form;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import com.entities.*;

public class TwoDshaperForm implements ActionListener{
	private JFrame frame;
	private JLabel area_lb= new JLabel("Area");
	private JLabel perim_lb= new JLabel("Perimeter");
	private JLabel rst_area_lb= new JLabel("0");
	private JLabel rst_perim_lb= new JLabel("0");
	// area_lb perim_lb rst_area_lb rst_perim_lb
	//rect_btn circle_btn square_btn trian_btn
	private JButton rect_btn= new JButton("Rectangle");
	private JButton circle_btn= new JButton("Circle");
	private JButton square_btn= new JButton("Square");
	private JButton trian_btn= new JButton("Triangle");
	//constructor
	public TwoDshaperForm() {
		createWindow();
		setSizeAndLocation();
		addComponentsToFrame();
		addactionEvent();
	}
	private void createWindow() {
		frame= new JFrame("Two D shapes");
		frame.setBounds(20,20,380,200);
		frame.getContentPane().setLayout(null);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);
	}
	private void setSizeAndLocation() {
		int w=100, h= 30;//to be fixed on previous
		area_lb.setBounds(20, 20, w, h); 
		perim_lb.setBounds(20, 50, w, h); 
		rst_area_lb.setBounds(180, 20, w, h); 
		rst_perim_lb.setBounds(180, 50, w, h);
		rect_btn.setBounds(20, 80, w, h); 
		circle_btn.setBounds(180, 80, w, h); 
		square_btn.setBounds(20, 110, w, h); 
		trian_btn.setBounds(180, 110, w, h);

	}
	private void addComponentsToFrame() {
		frame.add(area_lb);
		frame.add(perim_lb); 
		frame.add(rst_area_lb); 
		frame.add(rst_perim_lb);
		frame.add(rect_btn); 
		frame.add(circle_btn); 
		frame.add(square_btn); 
		frame.add(trian_btn);


	}
	private void addactionEvent() {
		rect_btn.addActionListener(this); 
		circle_btn.addActionListener(this); 
		square_btn.addActionListener(this); 
		trian_btn.addActionListener(this);

	}



	@Override
	public void actionPerformed(ActionEvent e) {
		Rectangle r1= new Rectangle();
		Circle c1= new Circle();
		Triangle t1= new Triangle();
		Square s1= new Square();

		if(e.getSource()== rect_btn) {
			String l= JOptionPane.showInputDialog("Enter Length");
			String w= JOptionPane.showInputDialog("Enter width");
			r1.setL(Double.parseDouble(l));
			r1.setW(Double.parseDouble(w));
			double area=r1.getarea();
			double perim=r1.getperimeter();
			rst_area_lb.setText(String.valueOf(area));
			rst_perim_lb.setText(String.valueOf(perim));
		} else if(e.getSource()== circle_btn ) {
			String r= JOptionPane.showInputDialog("Enter radius");
			c1.setRadius(Double.parseDouble(r));
			double area=c1.getarea();
			double perim=c1.getperimeter();
			rst_area_lb.setText(String.valueOf(area));
			rst_perim_lb.setText(String.valueOf(perim));
		} else  if(e.getSource()== square_btn ) {
			String s= JOptionPane.showInputDialog("Enter Side");
			s1.setSide(Double.parseDouble(s));
			
			double area=s1.getarea();
			double perim=s1.getperimeter();
			rst_area_lb.setText(String.valueOf(area));
			rst_perim_lb.setText(String.valueOf(perim));
		} else if(e.getSource()== trian_btn ) {
			String h= JOptionPane.showInputDialog("Enter Hight");
			String b= JOptionPane.showInputDialog("Enter Base");
			String hy= JOptionPane.showInputDialog("Enter Hypothenus");
			t1.setB(Double.parseDouble(b));
			t1.setH(Double.parseDouble(h));
			t1.setHy(Double.parseDouble(hy));
			double area=t1.getarea();
			double perim=t1.getperimeter();
			rst_area_lb.setText(String.valueOf(area));
			rst_perim_lb.setText(String.valueOf(perim));
		}else {
			JOptionPane.showMessageDialog(null, "Nothing selected");
		}
	}
}
