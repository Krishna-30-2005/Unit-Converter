//Converter
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.math.BigDecimal;

class ConverterApp
{
	JButton areabtn,BMIbtn,databtn,discountbtn,lengthbtn,massbtn,numsystembtn,speedbtn,temperaturebtn,timebtn,volumebtn,btn0,btn1,btn2,btn3,btn4,btn5,btn6,btn7,btn8,btn9,dotbtn,acbtn,deletebtn,backbtn,gobtn,negatebtn,Abtn,Bbtn,Cbtn,Dbtn,Ebtn,Fbtn;
	JComboBox <String>areacbox1,areacbox2,weightcbox,heightcbox,datacbox1,datacbox2,lengthcbox1,lengthcbox2,masscbox1,masscbox2,speedcbox1,speedcbox2,temperaturecbox1,temperaturecbox2,timecbox1,timecbox2,volumecbox1,volumecbox2,numsystemcbox1,numsystemcbox2;
	JTextField areatxt1,areatxt2,weighttxt,heighttxt,BMIvaluetxt,BMIstatustxt,datatxt1,datatxt2,originalpricetxt,discountpercenttxt,finalpricetxt,savingamounttxt,yousavetxt,lengthtxt1,lengthtxt2,masstxt1,masstxt2,speedtxt1,speedtxt2,temperaturetxt1,temperaturetxt2,timetxt1,timetxt2,volumetxt1,volumetxt2,numsystemtxt1,numsystemtxt2;
	JLabel arealbl,BMIlbl,BMIvaluelbl,BMIinfolbl,underweightlbl,normallbl,overweightlbl,datalbl,discountlbl,originalpricelbl,discountpercentlbl,finalpricelbl,savingamountlbl,yousavelbl,lengthlbl,masslbl,speedlbl,temperaturelbl,timelbl,volumelbl,numsystemlbl;
	
	ConverterApp()
	{
		JFrame f=new JFrame("Converter");
		f.setSize(390,700);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Panel panel = new Panel();
        f.setContentPane(panel);
		panel.setLayout(null);
		panel.setBackground(new Color(165,170,120));
		f.setResizable(false);
		f.setVisible(true);
		
		Font boldfont=new Font("Arial",Font.BOLD,20);
		Font bold2font=new Font("Arial",Font.BOLD,30);
		
		areabtn=new JButton("Area");
		areabtn.setBounds(32,110,65,20);
		panel.add(areabtn);
		
		areabtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				JFrame areaframe=new JFrame("Area");
				areaframe.setVisible(true);
				f.setVisible(false);
				areaframe.setLayout(null);
				areaframe.setSize(390,700);
				areaframe.setResizable(false);
				areaframe.getContentPane().setBackground(new Color(125,150,120));
				areaframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				arealbl=new JLabel("Area");
				arealbl.setBounds(175,5,70,20);
				areaframe.add(arealbl);
				
				areacbox1=new JComboBox<String>();
				areacbox1.setBounds(10,45,130,30);
				areacbox1.addItem("Square kilometer");
				areacbox1.addItem("Hectare");
				areacbox1.addItem("Square meter");
				areacbox1.addItem("Square decimeter");
				areacbox1.addItem("Square centimeter");
				areacbox1.addItem("Square millimeter");
				areacbox1.addItem("Square foot");
				areacbox1.addItem("Acre");
				areaframe.add(areacbox1);
				
				areacbox1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updateareaText();
					}
				});
				
				areacbox2=new JComboBox<String>();
				areacbox2.setBounds(10,145,130,30);
				areacbox2.addItem("Square kilometer");
				areacbox2.addItem("Hectare");
				areacbox2.addItem("Square meter");
				areacbox2.addItem("Square decimeter");
				areacbox2.addItem("Square centimeter");
				areacbox2.addItem("Square millimeter");
				areacbox2.addItem("Square foot");
				areacbox2.addItem("Acre");
				areaframe.add(areacbox2);
				
				areacbox2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updateareaText();
					}
				});
				
				areatxt1=new JTextField("0");
				areatxt1.setBounds(200,45,130,30);
				areatxt1.setHorizontalAlignment(JTextField.RIGHT);
				areatxt1.setFont(boldfont);
				areatxt1.setEditable(false);
				areaframe.add(areatxt1);
				
				areatxt1.getDocument().addDocumentListener(new DocumentListener()
				{
					public void insertUpdate(DocumentEvent de)
					{
						updateareaText();
					}
					public void removeUpdate(DocumentEvent de)
					{
						updateareaText();
					}
					public void changedUpdate(DocumentEvent de)
					{
						updateareaText();
					}
				});
				
				areatxt2=new JTextField("0");
				areatxt2.setBounds(200,145,130,30);
				areatxt2.setHorizontalAlignment(JTextField.RIGHT);
				areatxt2.setFont(boldfont);
				areatxt2.setEditable(false);
				areaframe.add(areatxt2);
				
				btn7=new JButton("7");
				btn7.setBounds(20,245,70,70);
				btn7.setFont(boldfont);
				areaframe.add(btn7);
				
				btn7.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(areatxt1.getText().equals("0"))
						{
							areatxt1.setText("");
						}
						String exp=areatxt1.getText();
						exp+="7";
						areatxt1.setText(exp);
					}
				});
				
				btn8=new JButton("8");
				btn8.setBounds(110,245,70,70);
				btn8.setFont(boldfont);
				areaframe.add(btn8);
				
				btn8.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(areatxt1.getText().equals("0"))
						{
							areatxt1.setText("");
						}
						String exp=areatxt1.getText();
						exp+="8";
						areatxt1.setText(exp);
					}
				});
				
				btn9=new JButton("9");
				btn9.setBounds(200,245,70,70);
				btn9.setFont(boldfont);
				areaframe.add(btn9);
				
				btn9.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(areatxt1.getText().equals("0"))
						{
							areatxt1.setText("");
						}
						String exp=areatxt1.getText();
						exp+="9";
						areatxt1.setText(exp);
					}
				});
				
				btn4=new JButton("4");
				btn4.setBounds(20,335,70,70);
				btn4.setFont(boldfont);
				areaframe.add(btn4);
				
				btn4.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(areatxt1.getText().equals("0"))
						{
							areatxt1.setText("");
						}
						String exp=areatxt1.getText();
						exp+="4";
						areatxt1.setText(exp);
					}
				});
				
				btn5=new JButton("5");
				btn5.setBounds(110,335,70,70);
				btn5.setFont(boldfont);
				areaframe.add(btn5);
				
				btn5.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(areatxt1.getText().equals("0"))
						{
							areatxt1.setText("");
						}
						String exp=areatxt1.getText();
						exp+="5";
						areatxt1.setText(exp);
					}
				});
				
				btn6=new JButton("6");
				btn6.setBounds(200,335,70,70);
				btn6.setFont(boldfont);
				areaframe.add(btn6);
				
				btn6.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(areatxt1.getText().equals("0"))
						{
							areatxt1.setText("");
						}
						String exp=areatxt1.getText();
						exp+="6";
						areatxt1.setText(exp);
					}
				});
				
				btn1=new JButton("1");
				btn1.setBounds(20,425,70,70);
				btn1.setFont(boldfont);
				areaframe.add(btn1);
				
				btn1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(areatxt1.getText().equals("0"))
						{
							areatxt1.setText("");
						}
						String exp=areatxt1.getText();
						exp+="1";
						areatxt1.setText(exp);
					}
				});
				
				btn2=new JButton("2");
				btn2.setBounds(110,425,70,70);
				btn2.setFont(boldfont);
				areaframe.add(btn2);
				
				btn2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(areatxt1.getText().equals("0"))
						{
							areatxt1.setText("");
						}
						String exp=areatxt1.getText();
						exp+="2";
						areatxt1.setText(exp);
					}
				});
				
				btn3=new JButton("3");
				btn3.setBounds(200,425,70,70);
				btn3.setFont(boldfont);
				areaframe.add(btn3);
				
				btn3.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(areatxt1.getText().equals("0"))
						{
							areatxt1.setText("");
						}
						String exp=areatxt1.getText();
						exp+="3";
						areatxt1.setText(exp);
					}
				});
				
				btn0=new JButton("0");
				btn0.setBounds(110,515,70,70);
				btn0.setFont(boldfont);
				areaframe.add(btn0);
				
				btn0.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(areatxt1.getText().equals("0"))
						{
							areatxt1.setText("");
						}
						String exp=areatxt1.getText();
						exp+="0";
						areatxt1.setText(exp);
					}
				});
				
				dotbtn=new JButton(".");
				dotbtn.setBounds(200,515,70,70);
				dotbtn.setFont(boldfont);
				areaframe.add(dotbtn);
				
				dotbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=areatxt1.getText();
						if(exp.contains("."))
						{
							return;
						}
						if((exp.lastIndexOf("")==exp.length()-1)||(exp.lastIndexOf("0")==exp.length()-1)||(exp.lastIndexOf("1")==exp.length()-1)|| (exp.lastIndexOf("2")==exp.length()-1)||(exp.lastIndexOf("3")==exp.length()-1)||(exp.lastIndexOf("4")==exp.length()-1)||(exp.lastIndexOf("5")==exp.length()-1)||(exp.lastIndexOf("6")==exp.length()-1)||(exp.lastIndexOf("7")==exp.length()-1)||(exp.lastIndexOf("8")==exp.length()-1)||(exp.lastIndexOf("9")==exp.length()-1))
						{
							exp+=".";
							areatxt1.setText(exp);
						}
					}
				});
				
				acbtn=new JButton("AC");
				acbtn.setBounds(290,245,60,160);
				areaframe.add(acbtn);
				
				acbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						areatxt1.setText("0");
					}
				});
				
				deletebtn=new JButton("Del");
				deletebtn.setBounds(290,425,60,160);
				areaframe.add(deletebtn);
				
				deletebtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=areatxt1.getText();
						if(exp.equals("0"))
						{
							return;
						}
						else
						{
							String tempexp=exp.substring(0,exp.length()-1);
							if(tempexp.isEmpty())
							{
								areatxt1.setText("0");
							}
							else
							{
								areatxt1.setText(tempexp);
							}
						}
					}
				});
				
				backbtn=new JButton("Back");
				backbtn.setBounds(10,5,70,20);
				areaframe.add(backbtn);
				
				backbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						areaframe.setVisible(false);
						f.setVisible(true);
					}
				});
				areaframe.validate();
				areaframe.repaint();
			}
		});
		
		
		BMIbtn=new JButton("BMI");
		BMIbtn.setBounds(149,110,65,20);
		panel.add(BMIbtn);
		
		BMIbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				JFrame BMIframe=new JFrame("BMI");
				BMIframe.setVisible(true);
				f.setVisible(false);
				BMIframe.setLayout(null);
				BMIframe.setSize(390,700);
				BMIframe.setResizable(false);
				BMIframe.getContentPane().setBackground(new Color(125,150,120));
				BMIframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				BMIlbl=new JLabel("BMI");
				BMIlbl.setBounds(175,5,70,20);
				BMIframe.add(BMIlbl);
				
				weightcbox=new JComboBox<String>();
				weightcbox.setBounds(10,45,130,30);
				weightcbox.addItem("Kilograms");
				weightcbox.addItem("Pounds");
				BMIframe.add(weightcbox);
				
				weightcbox.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						weighttxt.setText("0");
						heighttxt.setText("0");
						BMIvaluetxt.setText("");
						BMIstatustxt.setText("");
					}
				});
				
				heightcbox=new JComboBox<String>();
				heightcbox.setBounds(10,90,130,30);
				heightcbox.addItem("Centimeters");
				heightcbox.addItem("Meters");
				heightcbox.addItem("Feet");
				heightcbox.addItem("Inches");
				BMIframe.add(heightcbox);
				
				heightcbox.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						weighttxt.setText("0");
						heighttxt.setText("0");
						BMIvaluetxt.setText("");
						BMIstatustxt.setText("");
					}
				});
				
				weighttxt=new JTextField("0");
				weighttxt.setBounds(200,45,130,30);
				weighttxt.setHorizontalAlignment(JTextField.RIGHT);
				weighttxt.setFont(boldfont);
				weighttxt.setEditable(false);
				weighttxt.setFocusable(true);
				BMIframe.add(weighttxt);
				
				heighttxt=new JTextField("0");
				heighttxt.setBounds(200,90,130,30);
				heighttxt.setHorizontalAlignment(JTextField.RIGHT);
				heighttxt.setFont(boldfont);
				heighttxt.setEditable(false);
				heighttxt.setFocusable(true);
				BMIframe.add(heighttxt);
				
				btn7=new JButton("7");
				btn7.setBounds(20,145,60,60);
				btn7.setFont(boldfont);
				btn7.setFocusable(false);
				BMIframe.add(btn7);
				
				btn7.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(weighttxt.isFocusOwner())
						{
							if(weighttxt.getText().equals("0"))
							{
								weighttxt.setText("");
							}
							String exp=weighttxt.getText();
							exp+="7";
							weighttxt.setText(exp);
						}
						else if(heighttxt.isFocusOwner())
						{
							if(heighttxt.getText().equals("0"))
							{
								heighttxt.setText("");
							}
							String exp=heighttxt.getText();
							exp+="7";
							heighttxt.setText(exp);
						}
					}
				});
				
				btn8=new JButton("8");
				btn8.setBounds(110,145,60,60);
				btn8.setFont(boldfont);
				btn8.setFocusable(false);
				BMIframe.add(btn8);
				
				btn8.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(weighttxt.isFocusOwner())
						{
							if(weighttxt.getText().equals("0"))
							{
								weighttxt.setText("");
							}
							String exp=weighttxt.getText();
							exp+="8";
							weighttxt.setText(exp);
						}
						else if(heighttxt.isFocusOwner())
						{
							if(heighttxt.getText().equals("0"))
							{
								heighttxt.setText("");
							}
							String exp=heighttxt.getText();
							exp+="8";
							heighttxt.setText(exp);
						}
					}
				});
				
				btn9=new JButton("9");
				btn9.setBounds(200,145,60,60);
				btn9.setFont(boldfont);
				btn9.setFocusable(false);
				BMIframe.add(btn9);
				
				btn9.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(weighttxt.isFocusOwner())
						{
							if(weighttxt.getText().equals("0"))
							{
								weighttxt.setText("");
							}
							String exp=weighttxt.getText();
							exp+="9";
							weighttxt.setText(exp);
						}
						else if(heighttxt.isFocusOwner())
						{
							if(heighttxt.getText().equals("0"))
							{
								heighttxt.setText("");
							}
							String exp=heighttxt.getText();
							exp+="9";
							heighttxt.setText(exp);
						}
					}
				});
				
				btn4=new JButton("4");
				btn4.setBounds(20,215,60,60);
				btn4.setFont(boldfont);
				btn4.setFocusable(false);
				BMIframe.add(btn4);
				
				btn4.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(weighttxt.isFocusOwner())
						{
							if(weighttxt.getText().equals("0"))
							{
								weighttxt.setText("");
							}
							String exp=weighttxt.getText();
							exp+="4";
							weighttxt.setText(exp);
						}
						else if(heighttxt.isFocusOwner())
						{
							if(heighttxt.getText().equals("0"))
							{
								heighttxt.setText("");
							}
							String exp=heighttxt.getText();
							exp+="4";
							heighttxt.setText(exp);
						}
					}
				});
				
				btn5=new JButton("5");
				btn5.setBounds(110,215,60,60);
				btn5.setFont(boldfont);
				btn5.setFocusable(false);
				BMIframe.add(btn5);
				
				btn5.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(weighttxt.isFocusOwner())
						{
							if(weighttxt.getText().equals("0"))
							{
								weighttxt.setText("");
							}
							String exp=weighttxt.getText();
							exp+="5";
							weighttxt.setText(exp);
						}
						else if(heighttxt.isFocusOwner())
						{
							if(heighttxt.getText().equals("0"))
							{
								heighttxt.setText("");
							}
							String exp=heighttxt.getText();
							exp+="5";
							heighttxt.setText(exp);
						}
					}
				});
				
				btn6=new JButton("6");
				btn6.setBounds(200,215,60,60);
				btn6.setFont(boldfont);
				btn6.setFocusable(false);
				BMIframe.add(btn6);
				
				btn6.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(weighttxt.isFocusOwner())
						{
							if(weighttxt.getText().equals("0"))
							{
								weighttxt.setText("");
							}
							String exp=weighttxt.getText();
							exp+="6";
							weighttxt.setText(exp);
						}
						else if(heighttxt.isFocusOwner())
						{
							if(heighttxt.getText().equals("0"))
							{
								heighttxt.setText("");
							}
							String exp=heighttxt.getText();
							exp+="6";
							heighttxt.setText(exp);
						}
					}
				});
				
				btn1=new JButton("1");
				btn1.setBounds(20,285,60,60);
				btn1.setFont(boldfont);
				btn1.setFocusable(false);
				BMIframe.add(btn1);
				
				btn1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(weighttxt.isFocusOwner())
						{
							if(weighttxt.getText().equals("0"))
							{
								weighttxt.setText("");
							}
							String exp=weighttxt.getText();
							exp+="1";
							weighttxt.setText(exp);
						}
						else if(heighttxt.isFocusOwner())
						{
							if(heighttxt.getText().equals("0"))
							{
								heighttxt.setText("");
							}
							String exp=heighttxt.getText();
							exp+="1";
							heighttxt.setText(exp);
						}
					}
				});
				
				btn2=new JButton("2");
				btn2.setBounds(110,285,60,60);
				btn2.setFont(boldfont);
				btn2.setFocusable(false);
				BMIframe.add(btn2);
				
				btn2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(weighttxt.isFocusOwner())
						{
							if(weighttxt.getText().equals("0"))
							{
								weighttxt.setText("");
							}
							String exp=weighttxt.getText();
							exp+="2";
							weighttxt.setText(exp);
						}
						else if(heighttxt.isFocusOwner())
						{
							if(heighttxt.getText().equals("0"))
							{
								heighttxt.setText("");
							}
							String exp=heighttxt.getText();
							exp+="2";
							heighttxt.setText(exp);
						}
					}
				});
				
				btn3=new JButton("3");
				btn3.setBounds(200,285,60,60);
				btn3.setFont(boldfont);
				btn3.setFocusable(false);
				BMIframe.add(btn3);
				
				btn3.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(weighttxt.isFocusOwner())
						{
							if(weighttxt.getText().equals("0"))
							{
								weighttxt.setText("");
							}
							String exp=weighttxt.getText();
							exp+="3";
							weighttxt.setText(exp);
						}
						else if(heighttxt.isFocusOwner())
						{
							if(heighttxt.getText().equals("0"))
							{
								heighttxt.setText("");
							}
							String exp=heighttxt.getText();
							exp+="3";
							heighttxt.setText(exp);
						}
					}
				});
				
				btn0=new JButton("0");
				btn0.setBounds(110,355,60,60);
				btn0.setFont(boldfont);
				btn0.setFocusable(false);
				BMIframe.add(btn0);
				
				btn0.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(weighttxt.isFocusOwner())
						{
							if(weighttxt.getText().equals("0"))
							{
								weighttxt.setText("");
							}
							String exp=weighttxt.getText();
							exp+="0";
							weighttxt.setText(exp);
						}
						else if(heighttxt.isFocusOwner())
						{
							if(heighttxt.getText().equals("0"))
							{
								heighttxt.setText("");
							}
							String exp=heighttxt.getText();
							exp+="0";
							heighttxt.setText(exp);
						}
					}
				});
				
				dotbtn=new JButton(".");
				dotbtn.setBounds(200,355,60,60);
				dotbtn.setFont(boldfont);
				dotbtn.setFocusable(false);
				BMIframe.add(dotbtn);
				
				dotbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(weighttxt.isFocusOwner())
						{
							String exp=weighttxt.getText();
							if(exp.contains("."))
							{
								return;
							}
							if((exp.lastIndexOf("")==exp.length()-1)||(exp.lastIndexOf("0")==exp.length()-1)||(exp.lastIndexOf("1")==exp.length()-1)|| (exp.lastIndexOf("2")==exp.length()-1)||(exp.lastIndexOf("3")==exp.length()-1)||(exp.lastIndexOf("4")==exp.length()-1)||(exp.lastIndexOf("5")==exp.length()-1)||(exp.lastIndexOf("6")==exp.length()-1)||(exp.lastIndexOf("7")==exp.length()-1)||(exp.lastIndexOf("8")==exp.length()-1)||(exp.lastIndexOf("9")==exp.length()-1))
							{
								exp+=".";
								weighttxt.setText(exp);
							}
						}
						else if(heighttxt.isFocusOwner())
						{
							String exp=heighttxt.getText();
							if(exp.contains("."))
							{
								return;
							}
							if((exp.lastIndexOf("")==exp.length()-1)||(exp.lastIndexOf("0")==exp.length()-1)||(exp.lastIndexOf("1")==exp.length()-1)|| (exp.lastIndexOf("2")==exp.length()-1)||(exp.lastIndexOf("3")==exp.length()-1)||(exp.lastIndexOf("4")==exp.length()-1)||(exp.lastIndexOf("5")==exp.length()-1)||(exp.lastIndexOf("6")==exp.length()-1)||(exp.lastIndexOf("7")==exp.length()-1)||(exp.lastIndexOf("8")==exp.length()-1)||(exp.lastIndexOf("9")==exp.length()-1))
							{
								exp+=".";
								heighttxt.setText(exp);
							}
						}
					}
				});
				
				acbtn=new JButton("AC");
				acbtn.setBounds(290,145,60,70);
				acbtn.setFocusable(false);
				BMIframe.add(acbtn);
				
				acbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(weighttxt.isFocusOwner())
						{
							weighttxt.setText("0");
						}
						else if(heighttxt.isFocusOwner())
						{
							heighttxt.setText("0");
						}
					}
				});
				
				deletebtn=new JButton("Del");
				deletebtn.setBounds(290,245,60,70);
				deletebtn.setFocusable(false);
				BMIframe.add(deletebtn);
				
				deletebtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(weighttxt.isFocusOwner())
						{
							String exp=weighttxt.getText();
							if(exp.equals("0"))
							{
								return;
							}
							else
							{
								String tempexp=exp.substring(0,exp.length()-1);
								if(tempexp.isEmpty())
								{
									weighttxt.setText("0");
								}
								else
								{
									weighttxt.setText(tempexp);
								}
							}
						}
						else if(heighttxt.isFocusOwner())
						{
							String exp=heighttxt.getText();
							if(exp.equals("0"))
							{
								return;
							}
							else
							{
								String tempexp=exp.substring(0,exp.length()-1);
								if(tempexp.isEmpty())
								{
									heighttxt.setText("0");
								}
								else
								{
									heighttxt.setText(tempexp);
								}
							}
						}
					}
				});
				
				BMIvaluetxt=new JTextField();
				BMIvaluetxt.setBounds(60,435,200,65);
				BMIvaluetxt.setEditable(false);
				BMIvaluetxt.setFont(bold2font);
				BMIframe.add(BMIvaluetxt);
							
				BMIvaluelbl=new JLabel("BMI");
				BMIvaluelbl.setBounds(280,405,170,90);
				BMIvaluelbl.setFont(boldfont);
				BMIframe.add(BMIvaluelbl);
						
				BMIinfolbl=new JLabel("Information");
				BMIinfolbl.setBounds(120,495,150,50);
				BMIinfolbl.setFont(boldfont);
				BMIframe.add(BMIinfolbl);
							
				underweightlbl=new JLabel("Underweight   16.0 - 18.5");
				underweightlbl.setBounds(110,520,150,50);
				BMIframe.add(underweightlbl);
							
				normallbl=new JLabel("Normal             18.5 - 25.0");
				normallbl.setBounds(110,560,150,50);
				BMIframe.add(normallbl);
							
				overweightlbl=new JLabel("Overweight     25.0 - 40.0");
				overweightlbl.setBounds(110,600,150,50);
				BMIframe.add(overweightlbl);
				
				BMIstatustxt=new JTextField();
				BMIstatustxt.setBounds(270,465,90,30);
				BMIstatustxt.setEditable(false);
				BMIframe.add(BMIstatustxt);
				
				gobtn=new JButton("GO");
				gobtn.setBounds(290,345,60,70);
				BMIframe.add(gobtn);
				
				gobtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{		
						if(weightcbox.getSelectedItem().equals("Kilograms") && heightcbox.getSelectedItem().equals("Centimeters"))
						{
							
							if(weighttxt.getText().equals("0") || heighttxt.getText().equals("0"))
							{
								JOptionPane.showMessageDialog(BMIframe,"This BMI doesn't look right. Make sure the height and weight you entered are correct");
								return;
							}	
							double weighttemp=Double.parseDouble(weighttxt.getText());
							double heighttemp=Double.parseDouble(heighttxt.getText());
							
							double bmi=weighttemp/((heighttemp/100)*(heighttemp/100));
							
							if((bmi>=16.0 && bmi<18.5) || (bmi<16.0))
							{
								BMIstatustxt.setText("Underweight");
							}
							
							else if(bmi>=18.5 && bmi<25.0)
							{
								BMIstatustxt.setText("Normal");
							}
							
							else if(bmi>=25.0)
							{
								BMIstatustxt.setText("Overweight");
							}
							BMIvaluetxt.setText(String.format("%.2f", bmi));
						}
						
						else if(weightcbox.getSelectedItem().equals("Pounds") && heightcbox.getSelectedItem().equals("Centimeters"))
						{
							if(weighttxt.getText().equals("0") || heighttxt.getText().equals("0"))
							{
								JOptionPane.showMessageDialog(BMIframe,"This BMI doesn't look right. Make sure the height and weight you entered are correct");
								return;
							}
							double weighttemp=Double.parseDouble(weighttxt.getText());
							double heighttemp=Double.parseDouble(heighttxt.getText());
							double weightinkg=weighttemp*0.45359237;
							double bmi=weightinkg/((heighttemp/100)*(heighttemp/100));
							
							if((bmi>=16.0 && bmi<18.5) || (bmi<16.0))
							{
								BMIstatustxt.setText("Underweight");
							}
							
							else if(bmi>=18.5 && bmi<25.0)
							{
								BMIstatustxt.setText("Normal");
							}
							
							else if(bmi>=25.0)
							{
								BMIstatustxt.setText("Overweight");
							}
							BMIvaluetxt.setText(String.format("%.2f", bmi));
						}
						
						else if(weightcbox.getSelectedItem().equals("Kilograms") && heightcbox.getSelectedItem().equals("Meters"))
						{
							if(weighttxt.getText().equals("0") || heighttxt.getText().equals("0"))
							{
								JOptionPane.showMessageDialog(BMIframe,"This BMI doesn't look right. Make sure the height and weight you entered are correct");
								return;
							}
							double weighttemp=Double.parseDouble(weighttxt.getText());
							double heighttemp=Double.parseDouble(heighttxt.getText());
							double bmi=weighttemp/(heighttemp*heighttemp);
							
							if((bmi>=16.0 && bmi<18.5) || (bmi<16.0))
							{
								BMIstatustxt.setText("Underweight");
							}
							
							else if(bmi>=18.5 && bmi<25.0)
							{
								BMIstatustxt.setText("Normal");
							}
							
							else if(bmi>=25.0)
							{
								BMIstatustxt.setText("Overweight");
							}
							BMIvaluetxt.setText(String.format("%.2f", bmi));
						}
						
						else if(weightcbox.getSelectedItem().equals("Pounds") && heightcbox.getSelectedItem().equals("Meters"))
						{
							if(weighttxt.getText().equals("0") || heighttxt.getText().equals("0"))
							{
								JOptionPane.showMessageDialog(BMIframe,"This BMI doesn't look right. Make sure the height and weight you entered are correct");
								return;
							}
							double weighttemp=Double.parseDouble(weighttxt.getText());
							double heighttemp=Double.parseDouble(heighttxt.getText());
							double weightinkg=weighttemp*0.45359237;
							double bmi=weightinkg/(heighttemp*heighttemp);
							
							if((bmi>=16.0 && bmi<18.5) || (bmi<16.0))
							{
								BMIstatustxt.setText("Underweight");
							}
							
							else if(bmi>=18.5 && bmi<25.0)
							{
								BMIstatustxt.setText("Normal");
							}
							
							else if(bmi>=25.0)
							{
								BMIstatustxt.setText("Overweight");
							}
							BMIvaluetxt.setText(String.format("%.2f", bmi));
						}
						else if(weightcbox.getSelectedItem().equals("Kilograms") && heightcbox.getSelectedItem().equals("Feet"))
						{
							if(weighttxt.getText().equals("0") || heighttxt.getText().equals("0"))
							{
								JOptionPane.showMessageDialog(BMIframe,"This BMI doesn't look right. Make sure the height and weight you entered are correct");
								return;
							}
							double weighttemp=Double.parseDouble(weighttxt.getText());
							double heighttemp=Double.parseDouble(heighttxt.getText());
							double heightinmeters=heighttemp*0.3048;
							double bmi=weighttemp/(heightinmeters*heightinmeters);
							
							if((bmi>=16.0 && bmi<18.5) || (bmi<16.0))
							{
								BMIstatustxt.setText("Underweight");
							}
							
							else if(bmi>=18.5 && bmi<25.0)
							{
								BMIstatustxt.setText("Normal");
							}
							
							else if(bmi>=25.0)
							{
								BMIstatustxt.setText("Overweight");
							}
							BMIvaluetxt.setText(String.format("%.2f", bmi));
						}
						else if(weightcbox.getSelectedItem().equals("Pounds") && heightcbox.getSelectedItem().equals("Feet"))
						{
							if(weighttxt.getText().equals("0") || heighttxt.getText().equals("0"))
							{
								JOptionPane.showMessageDialog(BMIframe,"This BMI doesn't look right. Make sure the height and weight you entered are correct");
								return;
							}
							double weighttemp=Double.parseDouble(weighttxt.getText());
							double heighttemp=Double.parseDouble(heighttxt.getText());
							double weightinkg=weighttemp*0.45359237;
							double heightinmeters=heighttemp*0.3048;
							double bmi=weightinkg/(heightinmeters*heightinmeters);
							
							if((bmi>=16.0 && bmi<18.5) || (bmi<16.0))
							{
								BMIstatustxt.setText("Underweight");
							}
							
							else if(bmi>=18.5 && bmi<25.0)
							{
								BMIstatustxt.setText("Normal");
							}
							
							else if(bmi>=25.0)
							{
								BMIstatustxt.setText("Overweight");
							}
							BMIvaluetxt.setText(String.format("%.2f", bmi));
						}
						else if(weightcbox.getSelectedItem().equals("Kilograms") && heightcbox.getSelectedItem().equals("Inches"))
						{
							if(weighttxt.getText().equals("0") || heighttxt.getText().equals("0"))
							{
								JOptionPane.showMessageDialog(BMIframe,"This BMI doesn't look right. Make sure the height and weight you entered are correct");
								return;
							}
							double weighttemp=Double.parseDouble(weighttxt.getText());
							double heighttemp=Double.parseDouble(heighttxt.getText());
							double heightinmeters=heighttemp*0.0254;
							double bmi=weighttemp/(heightinmeters*heightinmeters);
							
							if((bmi>=16.0 && bmi<18.5) || (bmi<16.0))
							{
								BMIstatustxt.setText("Underweight");
							}
							
							else if(bmi>=18.5 && bmi<25.0)
							{
								BMIstatustxt.setText("Normal");
							}
							
							else if(bmi>=25.0)
							{
								BMIstatustxt.setText("Overweight");
							}
							BMIvaluetxt.setText(String.format("%.2f", bmi));
						}
						else if(weightcbox.getSelectedItem().equals("Pounds") && heightcbox.getSelectedItem().equals("Inches"))
						{
							if(weighttxt.getText().equals("0") || heighttxt.getText().equals("0"))
							{
								JOptionPane.showMessageDialog(BMIframe,"This BMI doesn't look right. Make sure the height and weight you entered are correct");
								return;
							}
							double weighttemp=Double.parseDouble(weighttxt.getText());
							double heighttemp=Double.parseDouble(heighttxt.getText());
							double weightinkg=weighttemp*0.45359237;
							double heightinmeters=heighttemp*0.0254;
							double bmi=weightinkg/(heightinmeters*heightinmeters);
							
							if((bmi>=16.0 && bmi<18.5) || (bmi<16.0))
							{
								BMIstatustxt.setText("Underweight");
							}
							
							else if(bmi>=18.5 && bmi<25.0)
							{
								BMIstatustxt.setText("Normal");
							}
							
							else if(bmi>=25.0)
							{
								BMIstatustxt.setText("Overweight");
							}
							BMIvaluetxt.setText(String.format("%.2f", bmi));
						}
					}
				});
				
				backbtn=new JButton("Back");
				backbtn.setBounds(10,5,70,20);
				BMIframe.add(backbtn);
							
				backbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						BMIframe.setVisible(false);
						f.setVisible(true);
					}
				});
				BMIframe.validate();
				BMIframe.repaint();
			}
		});
		
		databtn=new JButton("Data");
		databtn.setBounds(261,110,65,20);
		panel.add(databtn);
		
		databtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				JFrame dataframe=new JFrame("Data");
				dataframe.setVisible(true);
				f.setVisible(false);
				dataframe.setLayout(null);
				dataframe.setSize(390,700);
				dataframe.setResizable(false);
				dataframe.getContentPane().setBackground(new Color(125,150,120));
				dataframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				datalbl=new JLabel("Data");
				datalbl.setBounds(175,5,70,20);
				dataframe.add(datalbl);
				
				datacbox1=new JComboBox<String>();
				datacbox1.setBounds(10,45,130,30);
				datacbox1.addItem("Byte B");
				datacbox1.addItem("Kilobyte KB");
				datacbox1.addItem("Megabyte MB");
				datacbox1.addItem("Gigabyte GB");
				datacbox1.addItem("Terabyte TB");
				datacbox1.addItem("Petabyte PB");
				dataframe.add(datacbox1);
				
				datacbox1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatedataText();
					}
				});
				
				datacbox2=new JComboBox<String>();
				datacbox2.setBounds(10,145,130,30);
				datacbox2.addItem("Byte B");
				datacbox2.addItem("Kilobyte KB");
				datacbox2.addItem("Megabyte MB");
				datacbox2.addItem("Gigabyte GB");
				datacbox2.addItem("Terabyte TB");
				datacbox2.addItem("Petabyte PB");
				dataframe.add(datacbox2);
				
				datacbox2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatedataText();
					}
				});
				
				datatxt1=new JTextField("0");
				datatxt1.setBounds(200,45,130,30);
				datatxt1.setHorizontalAlignment(JTextField.RIGHT);
				datatxt1.setFont(boldfont);
				datatxt1.setEditable(false);
				dataframe.add(datatxt1);
				
				datatxt1.getDocument().addDocumentListener(new DocumentListener()
				{
					public void insertUpdate(DocumentEvent de)
					{
						updatedataText();
					}
					public void removeUpdate(DocumentEvent de)
					{
						updatedataText();
					}
					public void changedUpdate(DocumentEvent de)
					{
						updatedataText();
					}
				});
				
				datatxt2=new JTextField("0");
				datatxt2.setBounds(200,145,130,30);
				datatxt2.setHorizontalAlignment(JTextField.RIGHT);
				datatxt2.setFont(boldfont);
				datatxt2.setEditable(false);
				dataframe.add(datatxt2);
				
				btn7=new JButton("7");
				btn7.setBounds(20,245,70,70);
				btn7.setFont(boldfont);
				dataframe.add(btn7);
				
				btn7.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(datatxt1.getText().equals("0"))
						{
							datatxt1.setText("");
						}
						String exp=datatxt1.getText();
						exp+="7";
						datatxt1.setText(exp);
					}
				});
				
				btn8=new JButton("8");
				btn8.setBounds(110,245,70,70);
				btn8.setFont(boldfont);
				dataframe.add(btn8);
				
				btn8.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(datatxt1.getText().equals("0"))
						{
							datatxt1.setText("");
						}
						String exp=datatxt1.getText();
						exp+="8";
						datatxt1.setText(exp);
					}
				});
				
				btn9=new JButton("9");
				btn9.setBounds(200,245,70,70);
				btn9.setFont(boldfont);
				dataframe.add(btn9);
				
				btn9.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(datatxt1.getText().equals("0"))
						{
							datatxt1.setText("");
						}
						String exp=datatxt1.getText();
						exp+="9";
						datatxt1.setText(exp);
					}
				});
				
				btn4=new JButton("4");
				btn4.setBounds(20,335,70,70);
				btn4.setFont(boldfont);
				dataframe.add(btn4);
				
				btn4.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(datatxt1.getText().equals("0"))
						{
							datatxt1.setText("");
						}
						String exp=datatxt1.getText();
						exp+="4";
						datatxt1.setText(exp);
					}
				});
				
				btn5=new JButton("5");
				btn5.setBounds(110,335,70,70);
				btn5.setFont(boldfont);
				dataframe.add(btn5);
				
				btn5.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(datatxt1.getText().equals("0"))
						{
							datatxt1.setText("");
						}
						String exp=datatxt1.getText();
						exp+="5";
						datatxt1.setText(exp);
					}
				});
				
				btn6=new JButton("6");
				btn6.setBounds(200,335,70,70);
				btn6.setFont(boldfont);
				dataframe.add(btn6);
				
				btn6.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(datatxt1.getText().equals("0"))
						{
							datatxt1.setText("");
						}
						String exp=datatxt1.getText();
						exp+="6";
						datatxt1.setText(exp);
					}
				});
				
				btn1=new JButton("1");
				btn1.setBounds(20,425,70,70);
				btn1.setFont(boldfont);
				dataframe.add(btn1);
				
				btn1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(datatxt1.getText().equals("0"))
						{
							datatxt1.setText("");
						}
						String exp=datatxt1.getText();
						exp+="1";
						datatxt1.setText(exp);
					}
				});
				
				btn2=new JButton("2");
				btn2.setBounds(110,425,70,70);
				btn2.setFont(boldfont);
				dataframe.add(btn2);
				
				btn2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(datatxt1.getText().equals("0"))
						{
							datatxt1.setText("");
						}
						String exp=datatxt1.getText();
						exp+="2";
						datatxt1.setText(exp);
					}
				});
				
				btn3=new JButton("3");
				btn3.setBounds(200,425,70,70);
				btn3.setFont(boldfont);
				dataframe.add(btn3);
				
				btn3.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(datatxt1.getText().equals("0"))
						{
							datatxt1.setText("");
						}
						String exp=datatxt1.getText();
						exp+="3";
						datatxt1.setText(exp);
					}
				});
				
				btn0=new JButton("0");
				btn0.setBounds(110,515,70,70);
				btn0.setFont(boldfont);
				dataframe.add(btn0);
				
				btn0.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(datatxt1.getText().equals("0"))
						{
							datatxt1.setText("");
						}
						String exp=datatxt1.getText();
						exp+="0";
						datatxt1.setText(exp);
					}
				});
				
				dotbtn=new JButton(".");
				dotbtn.setBounds(200,515,70,70);
				dotbtn.setFont(boldfont);
				dataframe.add(dotbtn);
				
				dotbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=datatxt1.getText();
						if(exp.contains("."))
						{
							return;
						}
						if((exp.lastIndexOf("")==exp.length()-1)||(exp.lastIndexOf("0")==exp.length()-1)||(exp.lastIndexOf("1")==exp.length()-1)|| (exp.lastIndexOf("2")==exp.length()-1)||(exp.lastIndexOf("3")==exp.length()-1)||(exp.lastIndexOf("4")==exp.length()-1)||(exp.lastIndexOf("5")==exp.length()-1)||(exp.lastIndexOf("6")==exp.length()-1)||(exp.lastIndexOf("7")==exp.length()-1)||(exp.lastIndexOf("8")==exp.length()-1)||(exp.lastIndexOf("9")==exp.length()-1))
						{
							exp+=".";
							datatxt1.setText(exp);
						}
					}
				});
				
				acbtn=new JButton("AC");
				acbtn.setBounds(290,245,60,160);
				dataframe.add(acbtn);
				
				acbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						datatxt1.setText("0");
					}
				});
				
				deletebtn=new JButton("Del");
				deletebtn.setBounds(290,425,60,160);
				dataframe.add(deletebtn);
				
				deletebtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=datatxt1.getText();
						if(exp.equals("0"))
						{
							return;
						}
						else
						{
							String tempexp=exp.substring(0,exp.length()-1);
							if(tempexp.isEmpty())
							{
								datatxt1.setText("0");
							}
							else
							{
								datatxt1.setText(tempexp);
							}
						}
					}
				});
				
				backbtn=new JButton("Back");
				backbtn.setBounds(10,5,70,20);
				dataframe.add(backbtn);
				
				backbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						dataframe.setVisible(false);
						f.setVisible(true);
					}
				});
				dataframe.validate();
				dataframe.repaint();
			}
		});
		
		discountbtn=new JButton("Discount");
		discountbtn.setBounds(19,255,95,20);
		panel.add(discountbtn);
		
		discountbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				JFrame discountframe=new JFrame("Discount");
				discountframe.setVisible(true);
				f.setVisible(false);
				discountframe.setLayout(null);
				discountframe.setSize(390,700);
				discountframe.setResizable(false);
				discountframe.getContentPane().setBackground(new Color(125,150,120));
				discountframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				discountlbl=new JLabel("Discount");
				discountlbl.setBounds(160,5,70,20);
				discountframe.add(discountlbl);
				
				originalpricelbl=new JLabel("Original price");
				originalpricelbl.setBounds(10,45,130,30);
				discountframe.add(originalpricelbl);
				
				discountpercentlbl=new JLabel("Discount(%off)");
				discountpercentlbl.setBounds(10,90,130,30);
				discountframe.add(discountpercentlbl);
				
				finalpricelbl=new JLabel("Final price");
				finalpricelbl.setBounds(10,135,130,30);
				discountframe.add(finalpricelbl);
				
				originalpricetxt=new JTextField("0");
				originalpricetxt.setBounds(200,45,130,30);
				originalpricetxt.setHorizontalAlignment(JTextField.RIGHT);
				originalpricetxt.setEditable(false);
				originalpricetxt.setFocusable(true);;
				originalpricetxt.setFont(boldfont);
				discountframe.add(originalpricetxt);
				
				discountpercenttxt=new JTextField("0");
				discountpercenttxt.setBounds(200,90,130,30);
				discountpercenttxt.setHorizontalAlignment(JTextField.RIGHT);
				discountpercenttxt.setEditable(false);
				discountpercenttxt.setFocusable(true);
				discountpercenttxt.setFont(boldfont);
				discountframe.add(discountpercenttxt);
				
				finalpricetxt=new JTextField("0");
				finalpricetxt.setBounds(200,135,130,30);
				finalpricetxt.setHorizontalAlignment(JTextField.RIGHT);
				finalpricetxt.setEditable(false);
				finalpricetxt.setFont(boldfont);
				discountframe.add(finalpricetxt);
				
				yousavelbl=new JLabel("You save");
				yousavelbl.setBounds(110,165,70,70);
				discountframe.add(yousavelbl);
				
				yousavetxt=new JTextField("0");
				yousavetxt.setBounds(180,185,100,30);
				yousavetxt.setHorizontalAlignment(JTextField.RIGHT);
				yousavetxt.setEditable(false);
				yousavetxt.setFont(boldfont);
				discountframe.add(yousavetxt);
				
				btn7=new JButton("7");
				btn7.setBounds(20,245,70,70);
				btn7.setFont(boldfont);
				btn7.setFocusable(false);
				discountframe.add(btn7);
				
				btn7.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(originalpricetxt.isFocusOwner())
						{
							if(originalpricetxt.getText().equals("0"))
							{
								originalpricetxt.setText("");
							}
							String exp=originalpricetxt.getText();
							exp+="7";
							originalpricetxt.setText(exp);
						}
						else if(discountpercenttxt.isFocusOwner())
						{
							if(discountpercenttxt.getText().equals("0"))
							{
								discountpercenttxt.setText("");
							}
							String exp=discountpercenttxt.getText();
							exp+="7";
							discountpercenttxt.setText(exp);
						}
					}
				});
				
				btn8=new JButton("8");
				btn8.setBounds(110,245,70,70);
				btn8.setFont(boldfont);
				btn8.setFocusable(false);
				discountframe.add(btn8);
				
				btn8.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(originalpricetxt.isFocusOwner())
						{
							if(originalpricetxt.getText().equals("0"))
							{
								originalpricetxt.setText("");
							}
							String exp=originalpricetxt.getText();
							exp+="8";
							originalpricetxt.setText(exp);
						}
						else if(discountpercenttxt.isFocusOwner())
						{
							if(discountpercenttxt.getText().equals("0"))
							{
								discountpercenttxt.setText("");
							}
							String exp=discountpercenttxt.getText();
							exp+="8";
							discountpercenttxt.setText(exp);
						}
					}
				});
				
				btn9=new JButton("9");
				btn9.setBounds(200,245,70,70);
				btn9.setFont(boldfont);
				btn9.setFocusable(false);
				discountframe.add(btn9);
				
				btn9.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(originalpricetxt.isFocusOwner())
						{
							if(originalpricetxt.getText().equals("0"))
							{
								originalpricetxt.setText("");
							}
							String exp=originalpricetxt.getText();
							exp+="9";
							originalpricetxt.setText(exp);
						}
						else if(discountpercenttxt.isFocusOwner())
						{
							if(discountpercenttxt.getText().equals("0"))
							{
								discountpercenttxt.setText("");
							}
							String exp=discountpercenttxt.getText();
							exp+="9";
							discountpercenttxt.setText(exp);
						}
					}
				});
				
				btn4=new JButton("4");
				btn4.setBounds(20,335,70,70);
				btn4.setFont(boldfont);
				btn4.setFocusable(false);
				discountframe.add(btn4);
				
				btn4.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(originalpricetxt.isFocusOwner())
						{
							if(originalpricetxt.getText().equals("0"))
							{
								originalpricetxt.setText("");
							}
							String exp=originalpricetxt.getText();
							exp+="4";
							originalpricetxt.setText(exp);
						}
						else if(discountpercenttxt.isFocusOwner())
						{
							if(discountpercenttxt.getText().equals("0"))
							{
								discountpercenttxt.setText("");
							}
							String exp=discountpercenttxt.getText();
							exp+="4";
							discountpercenttxt.setText(exp);
						}
					}
				});
				
				btn5=new JButton("5");
				btn5.setBounds(110,335,70,70);
				btn5.setFont(boldfont);
				btn5.setFocusable(false);
				discountframe.add(btn5);
				
				btn5.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(originalpricetxt.isFocusOwner())
						{
							if(originalpricetxt.getText().equals("0"))
							{
								originalpricetxt.setText("");
							}
							String exp=originalpricetxt.getText();
							exp+="5";
							originalpricetxt.setText(exp);
						}
						else if(discountpercenttxt.isFocusOwner())
						{
							if(discountpercenttxt.getText().equals("0"))
							{
								discountpercenttxt.setText("");
							}
							String exp=discountpercenttxt.getText();
							exp+="5";
							discountpercenttxt.setText(exp);
						}
					}
				});
				
				btn6=new JButton("6");
				btn6.setBounds(200,335,70,70);
				btn6.setFont(boldfont);
				btn6.setFocusable(false);
				discountframe.add(btn6);
				
				btn6.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(originalpricetxt.isFocusOwner())
						{
							if(originalpricetxt.getText().equals("0"))
							{
								originalpricetxt.setText("");
							}
							String exp=originalpricetxt.getText();
							exp+="6";
							originalpricetxt.setText(exp);
						}
						else if(discountpercenttxt.isFocusOwner())
						{
							if(discountpercenttxt.getText().equals("0"))
							{
								discountpercenttxt.setText("");
							}
							String exp=discountpercenttxt.getText();
							exp+="6";
							discountpercenttxt.setText(exp);
						}
					}
				});
				
				btn1=new JButton("1");
				btn1.setBounds(20,425,70,70);
				btn1.setFont(boldfont);
				btn1.setFocusable(false);
				discountframe.add(btn1);
				
				btn1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(originalpricetxt.isFocusOwner())
						{
							if(originalpricetxt.getText().equals("0"))
							{
								originalpricetxt.setText("");
							}
							String exp=originalpricetxt.getText();
							exp+="1";
							originalpricetxt.setText(exp);
						}
						else if(discountpercenttxt.isFocusOwner())
						{
							if(discountpercenttxt.getText().equals("0"))
							{
								discountpercenttxt.setText("");
							}
							String exp=discountpercenttxt.getText();
							exp+="1";
							discountpercenttxt.setText(exp);
						}
					}
				});
				
				btn2=new JButton("2");
				btn2.setBounds(110,425,70,70);
				btn2.setFont(boldfont);
				btn2.setFocusable(false);
				discountframe.add(btn2);
				
				btn2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(originalpricetxt.isFocusOwner())
						{
							if(originalpricetxt.getText().equals("0"))
							{
								originalpricetxt.setText("");
							}
							String exp=originalpricetxt.getText();
							exp+="2";
							originalpricetxt.setText(exp);
						}
						else if(discountpercenttxt.isFocusOwner())
						{
							if(discountpercenttxt.getText().equals("0"))
							{
								discountpercenttxt.setText("");
							}
							String exp=discountpercenttxt.getText();
							exp+="2";
							discountpercenttxt.setText(exp);
						}
					}
				});
				
				btn3=new JButton("3");
				btn3.setBounds(200,425,70,70);
				btn3.setFont(boldfont);
				btn3.setFocusable(false);
				discountframe.add(btn3);
				
				btn3.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(originalpricetxt.isFocusOwner())
						{
							if(originalpricetxt.getText().equals("0"))
							{
								originalpricetxt.setText("");
							}
							String exp=originalpricetxt.getText();
							exp+="3";
							originalpricetxt.setText(exp);
						}
						else if(discountpercenttxt.isFocusOwner())
						{
							if(discountpercenttxt.getText().equals("0"))
							{
								discountpercenttxt.setText("");
							}
							String exp=discountpercenttxt.getText();
							exp+="3";
							discountpercenttxt.setText(exp);
						}
					}
				});
				
				btn0=new JButton("0");
				btn0.setBounds(110,515,70,70);
				btn0.setFont(boldfont);
				btn0.setFocusable(false);
				discountframe.add(btn0);
				
				btn0.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(originalpricetxt.isFocusOwner())
						{
							if(originalpricetxt.getText().equals("0"))
							{
								originalpricetxt.setText("");
							}
							String exp=originalpricetxt.getText();
							exp+="0";
							originalpricetxt.setText(exp);
						}
						else if(discountpercenttxt.isFocusOwner())
						{
							if(discountpercenttxt.getText().equals("0"))
							{
								discountpercenttxt.setText("");
							}
							String exp=discountpercenttxt.getText();
							exp+="0";
							discountpercenttxt.setText(exp);
						}
					}
				});
				
				dotbtn=new JButton(".");
				dotbtn.setBounds(200,515,70,70);
				dotbtn.setFont(boldfont);
				dotbtn.setFocusable(false);
				discountframe.add(dotbtn);
				
				dotbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(originalpricetxt.isFocusOwner())
						{
							String exp=originalpricetxt.getText();
							if(exp.contains("."))
							{
								return;
							}
							if((exp.lastIndexOf("")==exp.length()-1)||(exp.lastIndexOf("0")==exp.length()-1)||(exp.lastIndexOf("1")==exp.length()-1)|| (exp.lastIndexOf("2")==exp.length()-1)||(exp.lastIndexOf("3")==exp.length()-1)||(exp.lastIndexOf("4")==exp.length()-1)||(exp.lastIndexOf("5")==exp.length()-1)||(exp.lastIndexOf("6")==exp.length()-1)||(exp.lastIndexOf("7")==exp.length()-1)||(exp.lastIndexOf("8")==exp.length()-1)||(exp.lastIndexOf("9")==exp.length()-1))
							{
								exp+=".";
								originalpricetxt.setText(exp);
							}
						}
						else if(discountpercenttxt.isFocusOwner())
						{
							String exp=discountpercenttxt.getText();
							if(exp.contains("."))
							{
								return;
							}
							if((exp.lastIndexOf("")==exp.length()-1)||(exp.lastIndexOf("0")==exp.length()-1)||(exp.lastIndexOf("1")==exp.length()-1)|| (exp.lastIndexOf("2")==exp.length()-1)||(exp.lastIndexOf("3")==exp.length()-1)||(exp.lastIndexOf("4")==exp.length()-1)||(exp.lastIndexOf("5")==exp.length()-1)||(exp.lastIndexOf("6")==exp.length()-1)||(exp.lastIndexOf("7")==exp.length()-1)||(exp.lastIndexOf("8")==exp.length()-1)||(exp.lastIndexOf("9")==exp.length()-1))
							{
								exp+=".";
								discountpercenttxt.setText(exp);
							}
						}
					}
				});
				
				acbtn=new JButton("AC");
				acbtn.setBounds(290,245,60,160);
				acbtn.setFocusable(false);
				discountframe.add(acbtn);
				
				acbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(originalpricetxt.isFocusOwner())
						{
							originalpricetxt.setText("0");
						}
						else if(discountpercenttxt.isFocusOwner())
						{
							discountpercenttxt.setText("0");
						}
					}
				});
				
				deletebtn=new JButton("Del");
				deletebtn.setBounds(290,425,60,160);
				deletebtn.setFocusable(false);
				discountframe.add(deletebtn);
				
				deletebtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(originalpricetxt.isFocusOwner())
						{
							String exp=originalpricetxt.getText();
							if(exp.equals("0"))
							{
								return;
							}
							else
							{
								String tempexp=exp.substring(0,exp.length()-1);
								if(tempexp.isEmpty())
								{
									originalpricetxt.setText("0");
								}
								else
								{
									originalpricetxt.setText(tempexp);
								}
							}
						}
						else if(discountpercenttxt.isFocusOwner())
						{
							String exp=discountpercenttxt.getText();
							if(exp.equals("0"))
							{
								return;
							}
							else
							{
								String tempexp=exp.substring(0,exp.length()-1);
								if(tempexp.isEmpty())
								{
									discountpercenttxt.setText("0");
								}
								else
								{
									discountpercenttxt.setText(tempexp);
								}
							}
						}
					}
				});
				
				discountpercenttxt.getDocument().addDocumentListener(new DocumentListener()
				{
					public void insertUpdate(DocumentEvent de)
					{
						updatediscountText();
					}
					public void removeUpdate(DocumentEvent de)
					{
						updatediscountText();
					}
					public void changedUpdate(DocumentEvent de)
					{
						updatediscountText();
					}
				});
				
				originalpricetxt.getDocument().addDocumentListener(new DocumentListener()
				{
					public void insertUpdate(DocumentEvent de)
					{
						updatediscountText();
					}
					public void removeUpdate(DocumentEvent de)
					{
						updatediscountText();
					}
					public void changedUpdate(DocumentEvent de)
					{
						updatediscountText();
					}
				});
				
				
				
				yousavetxt.getDocument().addDocumentListener(new DocumentListener()
				{
					public void insertUpdate(DocumentEvent de)
					{
						updatediscountText();
					}
					public void removeUpdate(DocumentEvent de)
					{
						updatediscountText();
					}
					public void changedUpdate(DocumentEvent de)
					{
						updatediscountText();
					}
				});
				
				backbtn=new JButton("Back");
				backbtn.setBounds(10,5,70,20);
				discountframe.add(backbtn);
				
				backbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						discountframe.setVisible(false);
						f.setVisible(true);
					}
				});
				
				
				discountframe.validate();
				discountframe.repaint();
			}
		});
		
		lengthbtn=new JButton("Length");
		lengthbtn.setBounds(144,255,75,20);
		panel.add(lengthbtn);
		
		lengthbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				JFrame lengthframe=new JFrame("Length");
				lengthframe.setVisible(true);
				f.setVisible(false);
				lengthframe.setLayout(null);
				lengthframe.setSize(390,700);
				lengthframe.setResizable(false);
				lengthframe.getContentPane().setBackground(new Color(125,150,120));
				lengthframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				lengthlbl=new JLabel("Length");
				lengthlbl.setBounds(165,5,70,20);
				lengthframe.add(lengthlbl);
				
				lengthcbox1=new JComboBox<String>();
				lengthcbox1.setBounds(10,45,130,30);
				lengthcbox1.addItem("Kilometer km");
				lengthcbox1.addItem("Meter m");
				lengthcbox1.addItem("Decimeter dm");
				lengthcbox1.addItem("Centimeter cm");
				lengthcbox1.addItem("Millimeter mm");
				lengthcbox1.addItem("Mile mi");
				lengthcbox1.addItem("Foot ft");
				lengthcbox1.addItem("Inch in");
				lengthcbox1.addItem("Yard yd");
				lengthframe.add(lengthcbox1);
				
				lengthcbox1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatelengthText();
					}
				});
				
				lengthcbox2=new JComboBox<String>();
				lengthcbox2.setBounds(10,145,130,30);
				lengthcbox2.addItem("Kilometer km");
				lengthcbox2.addItem("Meter m");
				lengthcbox2.addItem("Decimeter dm");
				lengthcbox2.addItem("Centimeter cm");
				lengthcbox2.addItem("Millimeter mm");
				lengthcbox2.addItem("Mile mi");
				lengthcbox2.addItem("Foot ft");
				lengthcbox2.addItem("Inch in");
				lengthcbox2.addItem("Yard yd");
				lengthframe.add(lengthcbox2);
				
				lengthcbox2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatelengthText();
					}
				});
				
				lengthtxt1=new JTextField("0");
				lengthtxt1.setBounds(200,45,130,30);
				lengthtxt1.setHorizontalAlignment(JTextField.RIGHT);
				lengthtxt1.setFont(boldfont);
				lengthtxt1.setEditable(false);
				lengthframe.add(lengthtxt1);
				
				lengthtxt1.getDocument().addDocumentListener(new DocumentListener()
				{
					public void insertUpdate(DocumentEvent de)
					{
						updatelengthText();
					}
					public void removeUpdate(DocumentEvent de)
					{
						updatelengthText();
					}
					public void changedUpdate(DocumentEvent de)
					{
						updatelengthText();
					}
				});
				
				lengthtxt2=new JTextField("0");
				lengthtxt2.setBounds(200,145,130,30);
				lengthtxt2.setHorizontalAlignment(JTextField.RIGHT);
				lengthtxt2.setFont(boldfont);
				lengthtxt2.setEditable(false);
				lengthframe.add(lengthtxt2);
				
				btn7=new JButton("7");
				btn7.setBounds(20,245,70,70);
				btn7.setFont(boldfont);
				lengthframe.add(btn7);
				
				btn7.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(lengthtxt1.getText().equals("0"))
						{
							lengthtxt1.setText("");
						}
						String exp=lengthtxt1.getText();
						exp+="7";
						lengthtxt1.setText(exp);
					}
				});
				
				btn8=new JButton("8");
				btn8.setBounds(110,245,70,70);
				btn8.setFont(boldfont);
				lengthframe.add(btn8);
				
				btn8.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(lengthtxt1.getText().equals("0"))
						{
							lengthtxt1.setText("");
						}
						String exp=lengthtxt1.getText();
						exp+="8";
						lengthtxt1.setText(exp);
					}
				});
				
				btn9=new JButton("9");
				btn9.setBounds(200,245,70,70);
				btn9.setFont(boldfont);
				lengthframe.add(btn9);
				
				btn9.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(lengthtxt1.getText().equals("0"))
						{
							lengthtxt1.setText("");
						}
						String exp=lengthtxt1.getText();
						exp+="9";
						lengthtxt1.setText(exp);
					}
				});
				
				btn4=new JButton("4");
				btn4.setBounds(20,335,70,70);
				btn4.setFont(boldfont);
				lengthframe.add(btn4);
				
				btn4.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(lengthtxt1.getText().equals("0"))
						{
							lengthtxt1.setText("");
						}
						String exp=lengthtxt1.getText();
						exp+="4";
						lengthtxt1.setText(exp);
					}
				});
				
				btn5=new JButton("5");
				btn5.setBounds(110,335,70,70);
				btn5.setFont(boldfont);
				lengthframe.add(btn5);
				
				btn5.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(lengthtxt1.getText().equals("0"))
						{
							lengthtxt1.setText("");
						}
						String exp=lengthtxt1.getText();
						exp+="5";
						lengthtxt1.setText(exp);
					}
				});
				
				btn6=new JButton("6");
				btn6.setBounds(200,335,70,70);
				btn6.setFont(boldfont);
				lengthframe.add(btn6);
				
				btn6.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(lengthtxt1.getText().equals("0"))
						{
							lengthtxt1.setText("");
						}
						String exp=lengthtxt1.getText();
						exp+="6";
						lengthtxt1.setText(exp);
					}
				});
				
				btn1=new JButton("1");
				btn1.setBounds(20,425,70,70);
				btn1.setFont(boldfont);
				lengthframe.add(btn1);
				
				btn1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(lengthtxt1.getText().equals("0"))
						{
							lengthtxt1.setText("");
						}
						String exp=lengthtxt1.getText();
						exp+="1";
						lengthtxt1.setText(exp);
					}
				});
				
				btn2=new JButton("2");
				btn2.setBounds(110,425,70,70);
				btn2.setFont(boldfont);
				lengthframe.add(btn2);
				
				btn2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(lengthtxt1.getText().equals("0"))
						{
							lengthtxt1.setText("");
						}
						String exp=lengthtxt1.getText();
						exp+="2";
						lengthtxt1.setText(exp);
					}
				});
				
				btn3=new JButton("3");
				btn3.setBounds(200,425,70,70);
				btn3.setFont(boldfont);
				lengthframe.add(btn3);
				
				btn3.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(lengthtxt1.getText().equals("0"))
						{
							lengthtxt1.setText("");
						}
						String exp=lengthtxt1.getText();
						exp+="3";
						lengthtxt1.setText(exp);
					}
				});
				
				btn0=new JButton("0");
				btn0.setBounds(110,515,70,70);
				btn0.setFont(boldfont);
				lengthframe.add(btn0);
				
				btn0.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(lengthtxt1.getText().equals("0"))
						{
							lengthtxt1.setText("");
						}
						String exp=lengthtxt1.getText();
						exp+="0";
						lengthtxt1.setText(exp);
					}
				});
				
				dotbtn=new JButton(".");
				dotbtn.setBounds(200,515,70,70);
				dotbtn.setFont(boldfont);
				lengthframe.add(dotbtn);
				
				dotbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=lengthtxt1.getText();
						if(exp.contains("."))
						{
							return;
						}
						if((exp.lastIndexOf("")==exp.length()-1)||(exp.lastIndexOf("0")==exp.length()-1)||(exp.lastIndexOf("1")==exp.length()-1)|| (exp.lastIndexOf("2")==exp.length()-1)||(exp.lastIndexOf("3")==exp.length()-1)||(exp.lastIndexOf("4")==exp.length()-1)||(exp.lastIndexOf("5")==exp.length()-1)||(exp.lastIndexOf("6")==exp.length()-1)||(exp.lastIndexOf("7")==exp.length()-1)||(exp.lastIndexOf("8")==exp.length()-1)||(exp.lastIndexOf("9")==exp.length()-1))
						{
							exp+=".";
							lengthtxt1.setText(exp);
						}
					}
				});
				
				acbtn=new JButton("AC");
				acbtn.setBounds(290,245,60,160);
				lengthframe.add(acbtn);
				
				acbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						lengthtxt1.setText("0");
					}
				});
				
				deletebtn=new JButton("Del");
				deletebtn.setBounds(290,425,60,160);
				lengthframe.add(deletebtn);
				
				deletebtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=lengthtxt1.getText();
						if(exp.equals("0"))
						{
							return;
						}
						else
						{
							String tempexp=exp.substring(0,exp.length()-1);
							if(tempexp.isEmpty())
							{
								lengthtxt1.setText("0");
							}
							else
							{
								lengthtxt1.setText(tempexp);
							}
						}
					}
				});
				
				backbtn=new JButton("Back");
				backbtn.setBounds(10,5,70,20);
				lengthframe.add(backbtn);
				
				backbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						lengthframe.setVisible(false);
						f.setVisible(true);
					}
				});
				
				lengthframe.validate();
				lengthframe.repaint();
			}
		});
		
		massbtn=new JButton("Mass");
		massbtn.setBounds(261,255,65,20);
		panel.add(massbtn);
		
		massbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				JFrame massframe=new JFrame("Mass");
				f.setVisible(false);
				massframe.setVisible(true);
				massframe.setLayout(null);
				massframe.setSize(390,700);
				massframe.setResizable(false);
				massframe.getContentPane().setBackground(new Color(125,150,120));
				massframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				masslbl=new JLabel("Mass");
				masslbl.setBounds(165,5,70,20);
				massframe.add(masslbl);
				
				masscbox1=new JComboBox<String>();
				masscbox1.setBounds(10,45,130,30);
				masscbox1.addItem("Tonne t");
				masscbox1.addItem("Kilogram kg");
				masscbox1.addItem("Gram g");
				masscbox1.addItem("Milligram mg");
				masscbox1.addItem("Quintal q");
				masscbox1.addItem("Pound lb");
				masscbox1.addItem("Ounce oz");
				masscbox1.addItem("Carat ct");
				massframe.add(masscbox1);
				
				masscbox1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatemassText();
					}
				});
				
				masscbox2=new JComboBox<String>();
				masscbox2.setBounds(10,145,130,30);
				masscbox2.addItem("Tonne t");
				masscbox2.addItem("Kilogram kg");
				masscbox2.addItem("Gram g");
				masscbox2.addItem("Milligram mg");
				masscbox2.addItem("Quintal q");
				masscbox2.addItem("Pound lb");
				masscbox2.addItem("Ounce oz");
				masscbox2.addItem("Carat ct");
				massframe.add(masscbox2);
				
				masscbox2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatemassText();
					}
				});
				
				masstxt1=new JTextField("0");
				masstxt1.setBounds(200,45,130,30);
				masstxt1.setHorizontalAlignment(JTextField.RIGHT);
				masstxt1.setFont(boldfont);
				masstxt1.setEditable(false);
				massframe.add(masstxt1);
				
				masstxt1.getDocument().addDocumentListener(new DocumentListener()
				{
					public void insertUpdate(DocumentEvent de)
					{
						updatemassText();
					}
					public void removeUpdate(DocumentEvent de)
					{
						updatemassText();
					}
					public void changedUpdate(DocumentEvent de)
					{
						updatemassText();
					}
				});
				
				masstxt2=new JTextField("0");
				masstxt2.setBounds(200,145,130,30);
				masstxt2.setHorizontalAlignment(JTextField.RIGHT);
				masstxt2.setFont(boldfont);
				masstxt2.setEditable(false);
				massframe.add(masstxt2);
				
				btn7=new JButton("7");
				btn7.setBounds(20,245,70,70);
				btn7.setFont(boldfont);
				massframe.add(btn7);
				
				btn7.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(masstxt1.getText().equals("0"))
						{
							masstxt1.setText("");
						}
						String exp=masstxt1.getText();
						exp+="7";
						masstxt1.setText(exp);
					}
				});
				
				btn8=new JButton("8");
				btn8.setBounds(110,245,70,70);
				btn8.setFont(boldfont);
				massframe.add(btn8);
				
				btn8.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(masstxt1.getText().equals("0"))
						{
							masstxt1.setText("");
						}
						String exp=masstxt1.getText();
						exp+="8";
						masstxt1.setText(exp);
					}
				});
				
				btn9=new JButton("9");
				btn9.setBounds(200,245,70,70);
				btn9.setFont(boldfont);
				massframe.add(btn9);
				
				btn9.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(masstxt1.getText().equals("0"))
						{
							masstxt1.setText("");
						}
						String exp=masstxt1.getText();
						exp+="9";
						masstxt1.setText(exp);
					}
				});
				
				btn4=new JButton("4");
				btn4.setBounds(20,335,70,70);
				btn4.setFont(boldfont);
				massframe.add(btn4);
				
				btn4.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(masstxt1.getText().equals("0"))
						{
							masstxt1.setText("");
						}
						String exp=masstxt1.getText();
						exp+="4";
						masstxt1.setText(exp);
					}
				});
				
				btn5=new JButton("5");
				btn5.setBounds(110,335,70,70);
				btn5.setFont(boldfont);
				massframe.add(btn5);
				
				btn5.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(masstxt1.getText().equals("0"))
						{
							masstxt1.setText("");
						}
						String exp=masstxt1.getText();
						exp+="5";
						masstxt1.setText(exp);
					}
				});
				
				btn6=new JButton("6");
				btn6.setBounds(200,335,70,70);
				btn6.setFont(boldfont);
				massframe.add(btn6);
				
				btn6.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(masstxt1.getText().equals("0"))
						{
							masstxt1.setText("");
						}
						String exp=masstxt1.getText();
						exp+="6";
						masstxt1.setText(exp);
					}
				});
				
				btn1=new JButton("1");
				btn1.setBounds(20,425,70,70);
				btn1.setFont(boldfont);
				massframe.add(btn1);
				
				btn1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(masstxt1.getText().equals("0"))
						{
							masstxt1.setText("");
						}
						String exp=masstxt1.getText();
						exp+="1";
						masstxt1.setText(exp);
					}
				});
				
				btn2=new JButton("2");
				btn2.setBounds(110,425,70,70);
				btn2.setFont(boldfont);
				massframe.add(btn2);
				
				btn2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(masstxt1.getText().equals("0"))
						{
							masstxt1.setText("");
						}
						String exp=masstxt1.getText();
						exp+="2";
						masstxt1.setText(exp);
					}
				});
				
				btn3=new JButton("3");
				btn3.setBounds(200,425,70,70);
				btn3.setFont(boldfont);
				massframe.add(btn3);
				
				btn3.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(masstxt1.getText().equals("0"))
						{
							masstxt1.setText("");
						}
						String exp=masstxt1.getText();
						exp+="3";
						masstxt1.setText(exp);
					}
				});
				
				btn0=new JButton("0");
				btn0.setBounds(110,515,70,70);
				btn0.setFont(boldfont);
				massframe.add(btn0);
				
				btn0.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(masstxt1.getText().equals("0"))
						{
							masstxt1.setText("");
						}
						String exp=masstxt1.getText();
						exp+="0";
						masstxt1.setText(exp);
					}
				});
				
				dotbtn=new JButton(".");
				dotbtn.setBounds(200,515,70,70);
				dotbtn.setFont(boldfont);
				massframe.add(dotbtn);
				
				dotbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=masstxt1.getText();
						if(exp.contains("."))
						{
							return;
						}
						if((exp.lastIndexOf("")==exp.length()-1)||(exp.lastIndexOf("0")==exp.length()-1)||(exp.lastIndexOf("1")==exp.length()-1)|| (exp.lastIndexOf("2")==exp.length()-1)||(exp.lastIndexOf("3")==exp.length()-1)||(exp.lastIndexOf("4")==exp.length()-1)||(exp.lastIndexOf("5")==exp.length()-1)||(exp.lastIndexOf("6")==exp.length()-1)||(exp.lastIndexOf("7")==exp.length()-1)||(exp.lastIndexOf("8")==exp.length()-1)||(exp.lastIndexOf("9")==exp.length()-1))
						{
							exp+=".";
							masstxt1.setText(exp);
						}
					}
				});
				
				acbtn=new JButton("AC");
				acbtn.setBounds(290,245,60,160);
				massframe.add(acbtn);
				
				acbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						masstxt1.setText("0");
					}
				});
				
				deletebtn=new JButton("Del");
				deletebtn.setBounds(290,425,60,160);
				massframe.add(deletebtn);
				
				deletebtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=masstxt1.getText();
						if(exp.equals("0"))
						{
							return;
						}
						else
						{
							String tempexp=exp.substring(0,exp.length()-1);
							if(tempexp.isEmpty())
							{
								masstxt1.setText("0");
							}
							else
							{
								masstxt1.setText(tempexp);
							}
						}
					}
				});
				
				backbtn=new JButton("Back");
				backbtn.setBounds(10,5,70,20);
				massframe.add(backbtn);
				
				backbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						massframe.setVisible(false);
						f.setVisible(true);
					}
				});
				
				massframe.validate();
				massframe.repaint();
			}
		});
		
		numsystembtn=new JButton("Numeral system");
		numsystembtn.setBounds(11,395,124,20);
		panel.add(numsystembtn);
		
		numsystembtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				JFrame numsystemframe=new JFrame("Numeral System");
				f.setVisible(false);
				numsystemframe.setVisible(true);
				numsystemframe.setLayout(null);
				numsystemframe.setSize(390,700);
				numsystemframe.setResizable(false);
				numsystemframe.getContentPane().setBackground(new Color(125,150,120));
				numsystemframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				numsystemlbl=new JLabel("Numeral System");
				numsystemlbl.setBounds(135,5,120,20);
				numsystemframe.add(numsystemlbl);
				
				numsystemcbox1=new JComboBox<String>();
				numsystemcbox1.setBounds(10,45,130,30);
				numsystemcbox1.addItem("Binary BIN");
				numsystemcbox1.addItem("Octal OCT");
				numsystemcbox1.addItem("Decimal DEC");
				numsystemcbox1.addItem("Hexadecimal HEX");
				numsystemframe.add(numsystemcbox1);
				
				numsystemcbox1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						numsystemtxt1.setText("0");
						updatenumsystemText();
					}
				});
				
				numsystemcbox2=new JComboBox<String>();
				numsystemcbox2.setBounds(10,145,130,30);
				numsystemcbox2.addItem("Binary BIN");
				numsystemcbox2.addItem("Octal OCT");
				numsystemcbox2.addItem("Decimal DEC");
				numsystemcbox2.addItem("Hexadecimal HEX");
				numsystemframe.add(numsystemcbox2);
				
				numsystemcbox2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						numsystemtxt1.setText("0");
						updatenumsystemText();
					}
				});
				
				numsystemtxt1=new JTextField("0");
				numsystemtxt1.setBounds(200,45,130,30);
				numsystemtxt1.setHorizontalAlignment(JTextField.RIGHT);
				numsystemtxt1.setFont(boldfont);
				numsystemtxt1.setEditable(false);
				numsystemframe.add(numsystemtxt1);
				
				numsystemtxt1.getDocument().addDocumentListener(new DocumentListener()
				{
					public void insertUpdate(DocumentEvent de)
					{
						updatenumsystemText();
					}
					public void removeUpdate(DocumentEvent de)
					{
						updatenumsystemText();
					}
					public void changedUpdate(DocumentEvent de)
					{
						updatenumsystemText();
					}
				});
				
				numsystemtxt2=new JTextField("0");
				numsystemtxt2.setBounds(200,145,130,30);
				numsystemtxt2.setHorizontalAlignment(JTextField.RIGHT);
				numsystemtxt2.setFont(boldfont);
				numsystemtxt2.setEditable(false);
				numsystemframe.add(numsystemtxt2);
				
				acbtn=new JButton("AC");
				acbtn.setBounds(20,245,60,50);
				numsystemframe.add(acbtn);
				
				acbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						numsystemtxt1.setText("0");
					}
				});
				
				deletebtn=new JButton("Del");
				deletebtn.setBounds(110,245,60,50);
				numsystemframe.add(deletebtn);
				
				deletebtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=numsystemtxt1.getText();
						if(exp.equals("0"))
						{
							return;
						}
						else
						{
							String tempexp=exp.substring(0,exp.length()-1);
							if(tempexp.isEmpty())
							{
								numsystemtxt1.setText("0");
							}
							else
							{
								numsystemtxt1.setText(tempexp);
							}
						}
					}
				});
				
				btn7=new JButton("7");
				btn7.setBounds(20,315,60,50);
				btn7.setFont(boldfont);
				btn7.setVisible(false);
				numsystemframe.add(btn7);
				
				btn7.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="7";
						numsystemtxt1.setText(exp);
					}
				});
				
				btn8=new JButton("8");
				btn8.setBounds(110,315,60,50);
				btn8.setFont(boldfont);
				btn8.setVisible(false);
				numsystemframe.add(btn8);
				
				btn8.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="8";
						numsystemtxt1.setText(exp);
					}
				});
				
				btn9=new JButton("9");
				btn9.setBounds(200,315,60,50);
				btn9.setFont(boldfont);
				btn9.setVisible(false);
				numsystemframe.add(btn9);
				
				btn9.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="9";
						numsystemtxt1.setText(exp);
					}
				});
				
				btn4=new JButton("4");
				btn4.setBounds(20,385,60,50);
				btn4.setFont(boldfont);
				btn4.setVisible(false);
				numsystemframe.add(btn4);
				
				btn4.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="4";
						numsystemtxt1.setText(exp);
					}
				});
				
				btn5=new JButton("5");
				btn5.setBounds(110,385,60,50);
				btn5.setFont(boldfont);
				btn5.setVisible(false);
				numsystemframe.add(btn5);
				
				btn5.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="5";
						numsystemtxt1.setText(exp);
					}
				});
				
				btn6=new JButton("6");
				btn6.setBounds(200,385,60,50);
				btn6.setFont(boldfont);
				btn6.setVisible(false);
				numsystemframe.add(btn6);
				
				btn6.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="6";
						numsystemtxt1.setText(exp);
					}
				});
				
				btn1=new JButton("1");
				btn1.setBounds(20,455,60,50);
				btn1.setFont(boldfont);
				numsystemframe.add(btn1);
				
				btn1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="1";
						numsystemtxt1.setText(exp);
					}
				});
				
				btn2=new JButton("2");
				btn2.setBounds(110,455,60,50);
				btn2.setFont(boldfont);
				btn2.setVisible(false);
				numsystemframe.add(btn2);
				
				btn2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="2";
						numsystemtxt1.setText(exp);
					}
				});
				
				btn3=new JButton("3");
				btn3.setBounds(200,455,60,50);
				btn3.setFont(boldfont);
				btn3.setVisible(false);
				numsystemframe.add(btn3);
				
				btn3.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="3";
						numsystemtxt1.setText(exp);
					}
				});
				
				btn0=new JButton("0");
				btn0.setBounds(110,525,60,50);
				btn0.setFont(boldfont);
				numsystemframe.add(btn0);
				
				btn0.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="0";
						numsystemtxt1.setText(exp);
					}
				});
				
				Fbtn=new JButton("F");
				Fbtn.setBounds(200,245,60,50);
				Fbtn.setFont(boldfont);
				Fbtn.setVisible(false);
				numsystemframe.add(Fbtn);
				
				Fbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="F";
						numsystemtxt1.setText(exp);
					}
				});
				
				Ebtn=new JButton("E");
				Ebtn.setBounds(290,245,60,50);
				Ebtn.setFont(boldfont);
				Ebtn.setVisible(false);
				numsystemframe.add(Ebtn);
				
				Ebtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="E";
						numsystemtxt1.setText(exp);
					}
				});
				
				Dbtn=new JButton("D");
				Dbtn.setBounds(290,315,60,50);
				Dbtn.setFont(boldfont);
				Dbtn.setVisible(false);
				numsystemframe.add(Dbtn);
				
				Dbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="D";
						numsystemtxt1.setText(exp);
					}
				});
				
				Cbtn=new JButton("C");
				Cbtn.setBounds(290,385,60,50);
				Cbtn.setFont(boldfont);
				Cbtn.setVisible(false);
				numsystemframe.add(Cbtn);
				
				Cbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="C";
						numsystemtxt1.setText(exp);
					}
				});
				
				Bbtn=new JButton("B");
				Bbtn.setBounds(290,455,60,50);
				Bbtn.setFont(boldfont);
				Bbtn.setVisible(false);
				numsystemframe.add(Bbtn);
				
				Bbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="B";
						numsystemtxt1.setText(exp);
					}
				});
				
				Abtn=new JButton("A");
				Abtn.setBounds(290,525,60,50);
				Abtn.setFont(boldfont);
				Abtn.setVisible(false);
				numsystemframe.add(Abtn);
				
				Abtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(numsystemtxt1.getText().equals("0"))
						{
							numsystemtxt1.setText("");
						}
						String exp=numsystemtxt1.getText();
						exp+="A";
						numsystemtxt1.setText(exp);
					}
				});
				
				backbtn=new JButton("Back");
				backbtn.setBounds(10,5,70,20);
				numsystemframe.add(backbtn);
				
				backbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						numsystemframe.setVisible(false);
						f.setVisible(true);
					}
				});
				
				numsystemframe.validate();
				numsystemframe.repaint();
			}
		});
		
		speedbtn=new JButton("Speed");
		speedbtn.setBounds(145,395,80,20);
		panel.add(speedbtn);
		
		speedbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				JFrame speedframe=new JFrame("Speed");
				f.setVisible(false);
				speedframe.setVisible(true);
				speedframe.setLayout(null);
				speedframe.setSize(390,700);
				speedframe.setResizable(false);
				speedframe.getContentPane().setBackground(new Color(125,150,120));
				speedframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				speedlbl=new JLabel("Speed");
				speedlbl.setBounds(165,5,70,20);
				speedframe.add(speedlbl);
				
				speedcbox1=new JComboBox<String>();
				speedcbox1.setBounds(10,45,180,30);
				speedcbox1.addItem("Meter per second m/s");
				speedcbox1.addItem("Kilometer per hour km/h");
				speedcbox1.addItem("Kilometer per second km/s");
				speedcbox1.addItem("Mile per hour mph");
				speedframe.add(speedcbox1);
				
				speedcbox1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatespeedText();
					}
				});
				
				speedcbox2=new JComboBox<String>();
				speedcbox2.setBounds(10,145,180,30);
				speedcbox2.addItem("Meter per second m/s");
				speedcbox2.addItem("Kilometer per hour km/h");
				speedcbox2.addItem("Kilometer per second km/s");
				speedcbox2.addItem("Mile per hour mph");
				speedframe.add(speedcbox2);
				
				speedcbox2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatespeedText();
					}
				});
				
				speedtxt1=new JTextField("0");
				speedtxt1.setBounds(200,45,130,30);
				speedtxt1.setHorizontalAlignment(JTextField.RIGHT);
				speedtxt1.setFont(boldfont);
				speedtxt1.setEditable(false);
				speedframe.add(speedtxt1);
				
				speedtxt1.getDocument().addDocumentListener(new DocumentListener()
				{
					public void insertUpdate(DocumentEvent de)
					{
						updatespeedText();
					}
					public void removeUpdate(DocumentEvent de)
					{
						updatespeedText();
					}
					public void changedUpdate(DocumentEvent de)
					{
						updatespeedText();
					}
				});
				
				speedtxt2=new JTextField("0");
				speedtxt2.setBounds(200,145,130,30);
				speedtxt2.setHorizontalAlignment(JTextField.RIGHT);
				speedtxt2.setFont(boldfont);
				speedtxt2.setEditable(false);
				speedframe.add(speedtxt2);
				
				btn7=new JButton("7");
				btn7.setBounds(20,245,70,70);
				btn7.setFont(boldfont);
				speedframe.add(btn7);
				
				btn7.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(speedtxt1.getText().equals("0"))
						{
							speedtxt1.setText("");
						}
						String exp=speedtxt1.getText();
						exp+="7";
						speedtxt1.setText(exp);
					}
				});
				
				btn8=new JButton("8");
				btn8.setBounds(110,245,70,70);
				btn8.setFont(boldfont);
				speedframe.add(btn8);
				
				btn8.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(speedtxt1.getText().equals("0"))
						{
							speedtxt1.setText("");
						}
						String exp=speedtxt1.getText();
						exp+="8";
						speedtxt1.setText(exp);
					}
				});
				
				btn9=new JButton("9");
				btn9.setBounds(200,245,70,70);
				btn9.setFont(boldfont);
				speedframe.add(btn9);
				
				btn9.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(speedtxt1.getText().equals("0"))
						{
							speedtxt1.setText("");
						}
						String exp=speedtxt1.getText();
						exp+="9";
						speedtxt1.setText(exp);
					}
				});
				
				btn4=new JButton("4");
				btn4.setBounds(20,335,70,70);
				btn4.setFont(boldfont);
				speedframe.add(btn4);
				
				btn4.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(speedtxt1.getText().equals("0"))
						{
							speedtxt1.setText("");
						}
						String exp=speedtxt1.getText();
						exp+="4";
						speedtxt1.setText(exp);
					}
				});
				
				btn5=new JButton("5");
				btn5.setBounds(110,335,70,70);
				btn5.setFont(boldfont);
				speedframe.add(btn5);
				
				btn5.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(speedtxt1.getText().equals("0"))
						{
							speedtxt1.setText("");
						}
						String exp=speedtxt1.getText();
						exp+="5";
						speedtxt1.setText(exp);
					}
				});
				
				btn6=new JButton("6");
				btn6.setBounds(200,335,70,70);
				btn6.setFont(boldfont);
				speedframe.add(btn6);
				
				btn6.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(speedtxt1.getText().equals("0"))
						{
							speedtxt1.setText("");
						}
						String exp=speedtxt1.getText();
						exp+="6";
						speedtxt1.setText(exp);
					}
				});
				
				btn1=new JButton("1");
				btn1.setBounds(20,425,70,70);
				btn1.setFont(boldfont);
				speedframe.add(btn1);
				
				btn1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(speedtxt1.getText().equals("0"))
						{
							speedtxt1.setText("");
						}
						String exp=speedtxt1.getText();
						exp+="1";
						speedtxt1.setText(exp);
					}
				});
				
				btn2=new JButton("2");
				btn2.setBounds(110,425,70,70);
				btn2.setFont(boldfont);
				speedframe.add(btn2);
				
				btn2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(speedtxt1.getText().equals("0"))
						{
							speedtxt1.setText("");
						}
						String exp=speedtxt1.getText();
						exp+="2";
						speedtxt1.setText(exp);
					}
				});
				
				btn3=new JButton("3");
				btn3.setBounds(200,425,70,70);
				btn3.setFont(boldfont);
				speedframe.add(btn3);
				
				btn3.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(speedtxt1.getText().equals("0"))
						{
							speedtxt1.setText("");
						}
						String exp=speedtxt1.getText();
						exp+="3";
						speedtxt1.setText(exp);
					}
				});
				
				btn0=new JButton("0");
				btn0.setBounds(110,515,70,70);
				btn0.setFont(boldfont);
				speedframe.add(btn0);
				
				btn0.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(speedtxt1.getText().equals("0"))
						{
							speedtxt1.setText("");
						}
						String exp=speedtxt1.getText();
						exp+="0";
						speedtxt1.setText(exp);
					}
				});
				
				dotbtn=new JButton(".");
				dotbtn.setBounds(200,515,70,70);
				dotbtn.setFont(boldfont);
				speedframe.add(dotbtn);
				
				dotbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=speedtxt1.getText();
						if(exp.contains("."))
						{
							return;
						}
						if((exp.lastIndexOf("")==exp.length()-1)||(exp.lastIndexOf("0")==exp.length()-1)||(exp.lastIndexOf("1")==exp.length()-1)|| (exp.lastIndexOf("2")==exp.length()-1)||(exp.lastIndexOf("3")==exp.length()-1)||(exp.lastIndexOf("4")==exp.length()-1)||(exp.lastIndexOf("5")==exp.length()-1)||(exp.lastIndexOf("6")==exp.length()-1)||(exp.lastIndexOf("7")==exp.length()-1)||(exp.lastIndexOf("8")==exp.length()-1)||(exp.lastIndexOf("9")==exp.length()-1))
						{
							exp+=".";
							speedtxt1.setText(exp);
						}
					}
				});
				
				acbtn=new JButton("AC");
				acbtn.setBounds(290,245,60,160);
				speedframe.add(acbtn);
				
				acbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						speedtxt1.setText("0");
					}
				});
				
				deletebtn=new JButton("Del");
				deletebtn.setBounds(290,425,60,160);
				speedframe.add(deletebtn);
				
				deletebtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=speedtxt1.getText();
						if(exp.equals("0"))
						{
							return;
						}
						else
						{
							String tempexp=exp.substring(0,exp.length()-1);
							if(tempexp.isEmpty())
							{
								speedtxt1.setText("0");
							}
							else
							{
								speedtxt1.setText(tempexp);
							}
						}
					}
				});
				
				backbtn=new JButton("Back");
				backbtn.setBounds(10,5,70,20);
				speedframe.add(backbtn);
				
				backbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						speedframe.setVisible(false);
						f.setVisible(true);
					}
				});
				
				speedframe.validate();
				speedframe.repaint();
			}
		});
		
		temperaturebtn=new JButton("Temperature");
		temperaturebtn.setBounds(235,395,110,20);
		panel.add(temperaturebtn);
		
		temperaturebtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				JFrame temperatureframe=new JFrame("Temperature");
				f.setVisible(false);
				temperatureframe.setVisible(true);
				temperatureframe.setLayout(null);
				temperatureframe.setSize(390,700);
				temperatureframe.setResizable(false);
				temperatureframe.getContentPane().setBackground(new Color(125,150,120));
				temperatureframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				temperaturelbl=new JLabel("Temperature");
				temperaturelbl.setBounds(145,5,90,20);
				temperatureframe.add(temperaturelbl);
				
				temperaturecbox1=new JComboBox<String>();
				temperaturecbox1.setBounds(10,45,130,30);
				temperaturecbox1.addItem("Celsius C");
				temperaturecbox1.addItem("Fahrenheit F");
				temperaturecbox1.addItem("Kelvin K");
				temperatureframe.add(temperaturecbox1);
				
				temperaturecbox1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatetemperatureText();
					}
				});
				
				temperaturecbox2=new JComboBox<String>();
				temperaturecbox2.setBounds(10,145,130,30);
				temperaturecbox2.addItem("Celsius C");
				temperaturecbox2.addItem("Fahrenheit F");
				temperaturecbox2.addItem("Kelvin K");
				temperatureframe.add(temperaturecbox2);
				
				temperaturecbox2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatetemperatureText();
					}
				});
				
				temperaturetxt1=new JTextField("0");
				temperaturetxt1.setBounds(200,45,130,30);
				temperaturetxt1.setHorizontalAlignment(JTextField.RIGHT);
				temperaturetxt1.setFont(boldfont);
				temperaturetxt1.setEditable(false);
				temperatureframe.add(temperaturetxt1);
				
				temperaturetxt1.getDocument().addDocumentListener(new DocumentListener()
				{
					public void insertUpdate(DocumentEvent de)
					{
						updatetemperatureText();
					}
					public void removeUpdate(DocumentEvent de)
					{
						updatetemperatureText();
					}
					public void changedUpdate(DocumentEvent de)
					{
						updatetemperatureText();
					}
				});
				
				temperaturetxt2=new JTextField("0");
				temperaturetxt2.setBounds(200,145,130,30);
				temperaturetxt2.setHorizontalAlignment(JTextField.RIGHT);
				temperaturetxt2.setFont(boldfont);
				temperaturetxt2.setEditable(false);
				temperatureframe.add(temperaturetxt2);
				
				btn7=new JButton("7");
				btn7.setBounds(20,245,70,70);
				btn7.setFont(boldfont);
				temperatureframe.add(btn7);
				
				btn7.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(temperaturetxt1.getText().equals("0"))
						{
							temperaturetxt1.setText("");
						}
						String exp=temperaturetxt1.getText();
						exp+="7";
						temperaturetxt1.setText(exp);
					}
				});
				
				btn8=new JButton("8");
				btn8.setBounds(110,245,70,70);
				btn8.setFont(boldfont);
				temperatureframe.add(btn8);
				
				btn8.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(temperaturetxt1.getText().equals("0"))
						{
							temperaturetxt1.setText("");
						}
						String exp=temperaturetxt1.getText();
						exp+="8";
						temperaturetxt1.setText(exp);
					}
				});
				
				btn9=new JButton("9");
				btn9.setBounds(200,245,70,70);
				btn9.setFont(boldfont);
				temperatureframe.add(btn9);
				
				btn9.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(temperaturetxt1.getText().equals("0"))
						{
							temperaturetxt1.setText("");
						}
						String exp=temperaturetxt1.getText();
						exp+="9";
						temperaturetxt1.setText(exp);
					}
				});
				
				btn4=new JButton("4");
				btn4.setBounds(20,335,70,70);
				btn4.setFont(boldfont);
				temperatureframe.add(btn4);
				
				btn4.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(temperaturetxt1.getText().equals("0"))
						{
							temperaturetxt1.setText("");
						}
						String exp=temperaturetxt1.getText();
						exp+="4";
						temperaturetxt1.setText(exp);
					}
				});
				
				btn5=new JButton("5");
				btn5.setBounds(110,335,70,70);
				btn5.setFont(boldfont);
				temperatureframe.add(btn5);
				
				btn5.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(temperaturetxt1.getText().equals("0"))
						{
							temperaturetxt1.setText("");
						}
						String exp=temperaturetxt1.getText();
						exp+="5";
						temperaturetxt1.setText(exp);
					}
				});
				
				btn6=new JButton("6");
				btn6.setBounds(200,335,70,70);
				btn6.setFont(boldfont);
				temperatureframe.add(btn6);
				
				btn6.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(temperaturetxt1.getText().equals("0"))
						{
							temperaturetxt1.setText("");
						}
						String exp=temperaturetxt1.getText();
						exp+="6";
						temperaturetxt1.setText(exp);
					}
				});
				
				btn1=new JButton("1");
				btn1.setBounds(20,425,70,70);
				btn1.setFont(boldfont);
				temperatureframe.add(btn1);
				
				btn1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(temperaturetxt1.getText().equals("0"))
						{
							temperaturetxt1.setText("");
						}
						String exp=temperaturetxt1.getText();
						exp+="1";
						temperaturetxt1.setText(exp);
					}
				});
				
				btn2=new JButton("2");
				btn2.setBounds(110,425,70,70);
				btn2.setFont(boldfont);
				temperatureframe.add(btn2);
				
				btn2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(temperaturetxt1.getText().equals("0"))
						{
							temperaturetxt1.setText("");
						}
						String exp=temperaturetxt1.getText();
						exp+="2";
						temperaturetxt1.setText(exp);
					}
				});
				
				btn3=new JButton("3");
				btn3.setBounds(200,425,70,70);
				btn3.setFont(boldfont);
				temperatureframe.add(btn3);
				
				btn3.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(temperaturetxt1.getText().equals("0"))
						{
							temperaturetxt1.setText("");
						}
						String exp=temperaturetxt1.getText();
						exp+="3";
						temperaturetxt1.setText(exp);
					}
				});
				
				btn0=new JButton("0");
				btn0.setBounds(110,515,70,70);
				btn0.setFont(boldfont);
				temperatureframe.add(btn0);
				
				btn0.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(temperaturetxt1.getText().equals("0"))
						{
							temperaturetxt1.setText("");
						}
						String exp=temperaturetxt1.getText();
						exp+="0";
						temperaturetxt1.setText(exp);
					}
				});
				
				dotbtn=new JButton(".");
				dotbtn.setBounds(200,515,70,70);
				dotbtn.setFont(boldfont);
				temperatureframe.add(dotbtn);
				
				dotbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=temperaturetxt1.getText();
						if(exp.contains("."))
						{
							return;
						}
						if((exp.lastIndexOf("")==exp.length()-1)||(exp.lastIndexOf("0")==exp.length()-1)||(exp.lastIndexOf("1")==exp.length()-1)|| (exp.lastIndexOf("2")==exp.length()-1)||(exp.lastIndexOf("3")==exp.length()-1)||(exp.lastIndexOf("4")==exp.length()-1)||(exp.lastIndexOf("5")==exp.length()-1)||(exp.lastIndexOf("6")==exp.length()-1)||(exp.lastIndexOf("7")==exp.length()-1)||(exp.lastIndexOf("8")==exp.length()-1)||(exp.lastIndexOf("9")==exp.length()-1))
						{
							exp+=".";
							temperaturetxt1.setText(exp);
						}
					}
				});
				
				acbtn=new JButton("AC");
				acbtn.setBounds(290,245,70,70);
				temperatureframe.add(acbtn);
				
				acbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						temperaturetxt1.setText("0");
					}
				});
				
				deletebtn=new JButton("Del");
				deletebtn.setBounds(290,335,70,70);
				temperatureframe.add(deletebtn);
				
				deletebtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=temperaturetxt1.getText();
						if(exp.equals("0"))
						{
							return;
						}
						else
						{
							String tempexp=exp.substring(0,exp.length()-1);
							if(tempexp.isEmpty())
							{
								temperaturetxt1.setText("0");
							}
							else
							{
								temperaturetxt1.setText(tempexp);
							}
						}
					}
				});
				
				negatebtn=new JButton("(-)");
				negatebtn.setBounds(290,425,70,70);
				temperatureframe.add(negatebtn);
		
				negatebtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						try
						{
							String exp=temperaturetxt1.getText();
							if(exp.equals(""))
							{
								temperaturetxt1.setText("Error");
							}
							if(exp.equals("0"))
							{
								temperaturetxt1.setText("0");
							}
							else
							{
								double t1=Double.parseDouble(exp);
								double t2=(-1)*t1;
								temperaturetxt1.setText(String.valueOf(t2));
							}
						}
						catch(NumberFormatException ne)
						{
							temperaturetxt1.setText("Error");
						}
					}
				});
				
				backbtn=new JButton("Back");
				backbtn.setBounds(10,5,70,20);
				temperatureframe.add(backbtn);
				
				backbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						temperatureframe.setVisible(false);
						f.setVisible(true);
					}
				});
				
				temperatureframe.validate();
				temperatureframe.repaint();
			}
		});
		
		timebtn=new JButton("Time");
		timebtn.setBounds(25,535,80,20);
		panel.add(timebtn);
		
		timebtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				JFrame timeframe=new JFrame("Time");
				timeframe.setVisible(true);
				f.setVisible(false);
				timeframe.setLayout(null);
				timeframe.setSize(390,700);
				timeframe.setResizable(false);
				timeframe.getContentPane().setBackground(new Color(125,150,120));
				timeframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				timelbl=new JLabel("Time");
				timelbl.setBounds(165,5,70,20);
				timeframe.add(timelbl);
				
				timecbox1=new JComboBox<String>();
				timecbox1.setBounds(10,45,130,30);
				timecbox1.addItem("Year y");
				timecbox1.addItem("Week wk");
				timecbox1.addItem("Day d");
				timecbox1.addItem("Hour h");
				timecbox1.addItem("Minute min");
				timecbox1.addItem("Second s");
				timecbox1.addItem("Millisecond ms");
				timeframe.add(timecbox1);
				
				timecbox1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatetimeText();
					}
				});
				
				timecbox2=new JComboBox<String>();
				timecbox2.setBounds(10,145,130,30);
				timecbox2.addItem("Year y");
				timecbox2.addItem("Week wk");
				timecbox2.addItem("Day d");
				timecbox2.addItem("Hour h");
				timecbox2.addItem("Minute min");
				timecbox2.addItem("Second s");
				timecbox2.addItem("Millisecond ms");
				timeframe.add(timecbox2);
				
				timecbox2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatetimeText();
					}
				});
				
				timetxt1=new JTextField("0");
				timetxt1.setBounds(200,45,130,30);
				timetxt1.setHorizontalAlignment(JTextField.RIGHT);
				timetxt1.setFont(boldfont);
				timetxt1.setEditable(false);
				timeframe.add(timetxt1);
				
				timetxt1.getDocument().addDocumentListener(new DocumentListener()
				{
					public void insertUpdate(DocumentEvent de)
					{
						updatetimeText();
					}
					public void removeUpdate(DocumentEvent de)
					{
						updatetimeText();
					}
					public void changedUpdate(DocumentEvent de)
					{
						updatetimeText();
					}
				});
				
				timetxt2=new JTextField("0");
				timetxt2.setBounds(200,145,130,30);
				timetxt2.setHorizontalAlignment(JTextField.RIGHT);
				timetxt2.setFont(boldfont);
				timetxt2.setEditable(false);
				timeframe.add(timetxt2);
				
				btn7=new JButton("7");
				btn7.setBounds(20,245,70,70);
				btn7.setFont(boldfont);
				timeframe.add(btn7);
				
				btn7.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(timetxt1.getText().equals("0"))
						{
							timetxt1.setText("");
						}
						String exp=timetxt1.getText();
						exp+="7";
						timetxt1.setText(exp);
					}
				});
				
				btn8=new JButton("8");
				btn8.setBounds(110,245,70,70);
				btn8.setFont(boldfont);
				timeframe.add(btn8);
				
				btn8.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(timetxt1.getText().equals("0"))
						{
							timetxt1.setText("");
						}
						String exp=timetxt1.getText();
						exp+="8";
						timetxt1.setText(exp);
					}
				});
				
				btn9=new JButton("9");
				btn9.setBounds(200,245,70,70);
				btn9.setFont(boldfont);
				timeframe.add(btn9);
				
				btn9.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(timetxt1.getText().equals("0"))
						{
							timetxt1.setText("");
						}
						String exp=timetxt1.getText();
						exp+="9";
						timetxt1.setText(exp);
					}
				});
				
				btn4=new JButton("4");
				btn4.setBounds(20,335,70,70);
				btn4.setFont(boldfont);
				timeframe.add(btn4);
				
				btn4.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(timetxt1.getText().equals("0"))
						{
							timetxt1.setText("");
						}
						String exp=timetxt1.getText();
						exp+="4";
						timetxt1.setText(exp);
					}
				});
				
				btn5=new JButton("5");
				btn5.setBounds(110,335,70,70);
				btn5.setFont(boldfont);
				timeframe.add(btn5);
				
				btn5.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(timetxt1.getText().equals("0"))
						{
							timetxt1.setText("");
						}
						String exp=timetxt1.getText();
						exp+="5";
						timetxt1.setText(exp);
					}
				});
				
				btn6=new JButton("6");
				btn6.setBounds(200,335,70,70);
				btn6.setFont(boldfont);
				timeframe.add(btn6);
				
				btn6.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(timetxt1.getText().equals("0"))
						{
							timetxt1.setText("");
						}
						String exp=timetxt1.getText();
						exp+="6";
						timetxt1.setText(exp);
					}
				});
				
				btn1=new JButton("1");
				btn1.setBounds(20,425,70,70);
				btn1.setFont(boldfont);
				timeframe.add(btn1);
				
				btn1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(timetxt1.getText().equals("0"))
						{
							timetxt1.setText("");
						}
						String exp=timetxt1.getText();
						exp+="1";
						timetxt1.setText(exp);
					}
				});
				
				btn2=new JButton("2");
				btn2.setBounds(110,425,70,70);
				btn2.setFont(boldfont);
				timeframe.add(btn2);
				
				btn2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(timetxt1.getText().equals("0"))
						{
							timetxt1.setText("");
						}
						String exp=timetxt1.getText();
						exp+="2";
						timetxt1.setText(exp);
					}
				});
				
				btn3=new JButton("3");
				btn3.setBounds(200,425,70,70);
				btn3.setFont(boldfont);
				timeframe.add(btn3);
				
				btn3.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(timetxt1.getText().equals("0"))
						{
							timetxt1.setText("");
						}
						String exp=timetxt1.getText();
						exp+="3";
						timetxt1.setText(exp);
					}
				});
				
				btn0=new JButton("0");
				btn0.setBounds(110,515,70,70);
				btn0.setFont(boldfont);
				timeframe.add(btn0);
				
				btn0.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(timetxt1.getText().equals("0"))
						{
							timetxt1.setText("");
						}
						String exp=timetxt1.getText();
						exp+="0";
						timetxt1.setText(exp);
					}
				});
				
				dotbtn=new JButton(".");
				dotbtn.setBounds(200,515,70,70);
				dotbtn.setFont(boldfont);
				timeframe.add(dotbtn);
				
				dotbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=timetxt1.getText();
						if(exp.contains("."))
						{
							return;
						}
						if((exp.lastIndexOf("")==exp.length()-1)||(exp.lastIndexOf("0")==exp.length()-1)||(exp.lastIndexOf("1")==exp.length()-1)|| (exp.lastIndexOf("2")==exp.length()-1)||(exp.lastIndexOf("3")==exp.length()-1)||(exp.lastIndexOf("4")==exp.length()-1)||(exp.lastIndexOf("5")==exp.length()-1)||(exp.lastIndexOf("6")==exp.length()-1)||(exp.lastIndexOf("7")==exp.length()-1)||(exp.lastIndexOf("8")==exp.length()-1)||(exp.lastIndexOf("9")==exp.length()-1))
						{
							exp+=".";
							timetxt1.setText(exp);
						}
					}
				});
				
				acbtn=new JButton("AC");
				acbtn.setBounds(290,245,60,160);
				timeframe.add(acbtn);
				
				acbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						timetxt1.setText("0");
					}
				});
				
				deletebtn=new JButton("Del");
				deletebtn.setBounds(290,425,60,160);
				timeframe.add(deletebtn);
				
				deletebtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=timetxt1.getText();
						if(exp.equals("0"))
						{
							return;
						}
						else
						{
							String tempexp=exp.substring(0,exp.length()-1);
							if(tempexp.isEmpty())
							{
								timetxt1.setText("0");
							}
							else
							{
								timetxt1.setText(tempexp);
							}
						}
					}
				});
				
				backbtn=new JButton("Back");
				backbtn.setBounds(10,5,70,20);
				timeframe.add(backbtn);
				
				backbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						timeframe.setVisible(false);
						f.setVisible(true);
					}
				});
				
				timeframe.validate();
				timeframe.repaint();
			}
		});
		
		volumebtn=new JButton("Volume");
		volumebtn.setBounds(142,535,80,20);
		panel.add(volumebtn);
		
		volumebtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				JFrame volumeframe=new JFrame("Volume");
				volumeframe.setVisible(true);
				f.setVisible(false);
				volumeframe.setLayout(null);
				volumeframe.setSize(390,700);
				volumeframe.setResizable(false);
				volumeframe.getContentPane().setBackground(new Color(125,150,120));
				volumeframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				
				volumelbl=new JLabel("Volume");
				volumelbl.setBounds(165,5,70,20);
				volumeframe.add(volumelbl);
				
				volumecbox1=new JComboBox<String>();
				volumecbox1.setBounds(10,45,130,30);
				volumecbox1.addItem("Cubic meter");
				volumecbox1.addItem("Cubic decimeter");
				volumecbox1.addItem("Cubic centimeter");
				volumecbox1.addItem("Cubic millimeter");
				volumecbox1.addItem("Liter l");
				volumecbox1.addItem("Milliliter ml");
				volumeframe.add(volumecbox1);
				
				volumecbox1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatevolumeText();
					}
				});
				
				volumecbox2=new JComboBox<String>();
				volumecbox2.setBounds(10,145,130,30);
				volumecbox2.addItem("Cubic meter");
				volumecbox2.addItem("Cubic decimeter");
				volumecbox2.addItem("Cubic centimeter");
				volumecbox2.addItem("Cubic millimeter");
				volumecbox2.addItem("Liter l");
				volumecbox2.addItem("Milliliter ml");
				volumeframe.add(volumecbox2);
				
				volumecbox2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						updatevolumeText();
					}
				});
				
				volumetxt1=new JTextField("0");
				volumetxt1.setBounds(200,45,130,30);
				volumetxt1.setHorizontalAlignment(JTextField.RIGHT);
				volumetxt1.setFont(boldfont);
				volumetxt1.setEditable(false);
				volumeframe.add(volumetxt1);
				
				volumetxt1.getDocument().addDocumentListener(new DocumentListener()
				{
					public void insertUpdate(DocumentEvent de)
					{
						updatevolumeText();
					}
					public void removeUpdate(DocumentEvent de)
					{
						updatevolumeText();
					}
					public void changedUpdate(DocumentEvent de)
					{
						updatevolumeText();
					}
				});
				
				volumetxt2=new JTextField("0");
				volumetxt2.setBounds(200,145,130,30);
				volumetxt2.setHorizontalAlignment(JTextField.RIGHT);
				volumetxt2.setFont(boldfont);
				volumetxt2.setEditable(false);
				volumeframe.add(volumetxt2);
				
				btn7=new JButton("7");
				btn7.setBounds(20,245,70,70);
				btn7.setFont(boldfont);
				volumeframe.add(btn7);
				
				btn7.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(volumetxt1.getText().equals("0"))
						{
							volumetxt1.setText("");
						}
						String exp=volumetxt1.getText();
						exp+="7";
						volumetxt1.setText(exp);
					}
				});
				
				btn8=new JButton("8");
				btn8.setBounds(110,245,70,70);
				btn8.setFont(boldfont);
				volumeframe.add(btn8);
				
				btn8.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(volumetxt1.getText().equals("0"))
						{
							volumetxt1.setText("");
						}
						String exp=volumetxt1.getText();
						exp+="8";
						volumetxt1.setText(exp);
					}
				});
				
				btn9=new JButton("9");
				btn9.setBounds(200,245,70,70);
				btn9.setFont(boldfont);
				volumeframe.add(btn9);
				
				btn9.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(volumetxt1.getText().equals("0"))
						{
							volumetxt1.setText("");
						}
						String exp=volumetxt1.getText();
						exp+="9";
						volumetxt1.setText(exp);
					}
				});
				
				btn4=new JButton("4");
				btn4.setBounds(20,335,70,70);
				btn4.setFont(boldfont);
				volumeframe.add(btn4);
				
				btn4.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(volumetxt1.getText().equals("0"))
						{
							volumetxt1.setText("");
						}
						String exp=volumetxt1.getText();
						exp+="4";
						volumetxt1.setText(exp);
					}
				});
				
				btn5=new JButton("5");
				btn5.setBounds(110,335,70,70);
				btn5.setFont(boldfont);
				volumeframe.add(btn5);
				
				btn5.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(volumetxt1.getText().equals("0"))
						{
							volumetxt1.setText("");
						}
						String exp=volumetxt1.getText();
						exp+="5";
						volumetxt1.setText(exp);
					}
				});
				
				btn6=new JButton("6");
				btn6.setBounds(200,335,70,70);
				btn6.setFont(boldfont);
				volumeframe.add(btn6);
				
				btn6.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(volumetxt1.getText().equals("0"))
						{
							volumetxt1.setText("");
						}
						String exp=volumetxt1.getText();
						exp+="6";
						volumetxt1.setText(exp);
					}
				});
				
				btn1=new JButton("1");
				btn1.setBounds(20,425,70,70);
				btn1.setFont(boldfont);
				volumeframe.add(btn1);
				
				btn1.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(volumetxt1.getText().equals("0"))
						{
							volumetxt1.setText("");
						}
						String exp=volumetxt1.getText();
						exp+="1";
						volumetxt1.setText(exp);
					}
				});
				
				btn2=new JButton("2");
				btn2.setBounds(110,425,70,70);
				btn2.setFont(boldfont);
				volumeframe.add(btn2);
				
				btn2.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(volumetxt1.getText().equals("0"))
						{
							volumetxt1.setText("");
						}
						String exp=volumetxt1.getText();
						exp+="2";
						volumetxt1.setText(exp);
					}
				});
				
				btn3=new JButton("3");
				btn3.setBounds(200,425,70,70);
				btn3.setFont(boldfont);
				volumeframe.add(btn3);
				
				btn3.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(volumetxt1.getText().equals("0"))
						{
							volumetxt1.setText("");
						}
						String exp=volumetxt1.getText();
						exp+="3";
						volumetxt1.setText(exp);
					}
				});
				
				btn0=new JButton("0");
				btn0.setBounds(110,515,70,70);
				btn0.setFont(boldfont);
				volumeframe.add(btn0);
				
				btn0.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						if(volumetxt1.getText().equals("0"))
						{
							volumetxt1.setText("");
						}
						String exp=volumetxt1.getText();
						exp+="0";
						volumetxt1.setText(exp);
					}
				});
				
				dotbtn=new JButton(".");
				dotbtn.setBounds(200,515,70,70);
				dotbtn.setFont(boldfont);
				volumeframe.add(dotbtn);
				
				dotbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=volumetxt1.getText();
						if(exp.contains("."))
						{
							return;
						}
						if((exp.lastIndexOf("")==exp.length()-1)||(exp.lastIndexOf("0")==exp.length()-1)||(exp.lastIndexOf("1")==exp.length()-1)|| (exp.lastIndexOf("2")==exp.length()-1)||(exp.lastIndexOf("3")==exp.length()-1)||(exp.lastIndexOf("4")==exp.length()-1)||(exp.lastIndexOf("5")==exp.length()-1)||(exp.lastIndexOf("6")==exp.length()-1)||(exp.lastIndexOf("7")==exp.length()-1)||(exp.lastIndexOf("8")==exp.length()-1)||(exp.lastIndexOf("9")==exp.length()-1))
						{
							exp+=".";
							volumetxt1.setText(exp);
						}
					}
				});
				
				acbtn=new JButton("AC");
				acbtn.setBounds(290,245,60,160);
				volumeframe.add(acbtn);
				
				acbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						volumetxt1.setText("0");
					}
				});
				
				deletebtn=new JButton("Del");
				deletebtn.setBounds(290,425,60,160);
				volumeframe.add(deletebtn);
				
				deletebtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						String exp=volumetxt1.getText();
						if(exp.equals("0"))
						{
							return;
						}
						else
						{
							String tempexp=exp.substring(0,exp.length()-1);
							if(tempexp.isEmpty())
							{
								volumetxt1.setText("0");
							}
							else
							{
								volumetxt1.setText(tempexp);
							}
						}
					}
				});
				
				backbtn=new JButton("Back");
				backbtn.setBounds(10,5,70,20);
				volumeframe.add(backbtn);
				
				backbtn.addActionListener(new ActionListener()
				{
					public void actionPerformed(ActionEvent ae)
					{
						volumeframe.setVisible(false);
						f.setVisible(true);
					}
				});
				
				volumeframe.validate();
				volumeframe.repaint();
			}
		});
		
		f.validate();
		f.repaint();
	}
	
	void updateareaText()
	{
		try
		{
			if(areacbox1.getSelectedItem().equals(areacbox2.getSelectedItem()))
			{
				areatxt2.setText(areatxt1.getText());
			}
			else if(areacbox1.getSelectedItem().equals("Square kilometer") && areacbox2.getSelectedItem().equals("Hectare"))
			{
				String source=areatxt1.getText();
				BigDecimal sourcevalue=new BigDecimal(source);
				BigDecimal factor=new BigDecimal("100.0");
				BigDecimal result=sourcevalue.multiply(factor);
				String dest=result.toString();
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square kilometer") && areacbox2.getSelectedItem().equals("Square meter"))
			{
				String source=areatxt1.getText();
				BigDecimal sourcevalue=new BigDecimal(source);
				BigDecimal factor=new BigDecimal("1000000.0");
				BigDecimal result=sourcevalue.multiply(factor);
				String dest=result.toString();
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square kilometer") && areacbox2.getSelectedItem().equals("Square decimeter"))
			{
				String source=areatxt1.getText();
				BigDecimal sourcevalue=new BigDecimal(source);
				BigDecimal factor=new BigDecimal("100000000.0");
				BigDecimal result=sourcevalue.multiply(factor);
				String dest=result.toString();
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square kilometer") && areacbox2.getSelectedItem().equals("Square centimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*10000000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square kilometer") && areacbox2.getSelectedItem().equals("Square millimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000000000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square kilometer") && areacbox2.getSelectedItem().equals("Square foot"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*10763910.4;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square kilometer") && areacbox2.getSelectedItem().equals("Acre"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*247.105407;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Hectare") && areacbox2.getSelectedItem().equals("Square kilometer"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/100.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Hectare") && areacbox2.getSelectedItem().equals("Square meter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*10000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Hectare") && areacbox2.getSelectedItem().equals("Square decimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Hectare") && areacbox2.getSelectedItem().equals("Square centimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*100000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Hectare") && areacbox2.getSelectedItem().equals("Square millimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*10000000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Hectare") && areacbox2.getSelectedItem().equals("Square foot"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*107639.104;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Hectare") && areacbox2.getSelectedItem().equals("Acre"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*2.47105407;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square meter") && areacbox2.getSelectedItem().equals("Square kilometer"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square meter") && areacbox2.getSelectedItem().equals("Hectare"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/10000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square meter") && areacbox2.getSelectedItem().equals("Square decimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*100.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square meter") && areacbox2.getSelectedItem().equals("Square centimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*10000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square meter") && areacbox2.getSelectedItem().equals("Square millimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square meter") && areacbox2.getSelectedItem().equals("Square foot"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*10.7639104;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square meter") && areacbox2.getSelectedItem().equals("Acre"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000247105407;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square decimeter") && areacbox2.getSelectedItem().equals("Square kilometer"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/100000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square decimeter") && areacbox2.getSelectedItem().equals("Hectare"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square decimeter") && areacbox2.getSelectedItem().equals("Square meter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/100.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square decimeter") && areacbox2.getSelectedItem().equals("Square centimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*100.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square decimeter") && areacbox2.getSelectedItem().equals("Square millimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*10000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square decimeter") && areacbox2.getSelectedItem().equals("Square foot"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.107639104;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square decimeter") && areacbox2.getSelectedItem().equals("Acre"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00000247105407;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square centimeter") && areacbox2.getSelectedItem().equals("Square kilometer"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/10000000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square centimeter") && areacbox2.getSelectedItem().equals("Hectare"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/100000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square centimeter") && areacbox2.getSelectedItem().equals("Square meter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/10000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square centimeter") && areacbox2.getSelectedItem().equals("Square decimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/100.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square centimeter") && areacbox2.getSelectedItem().equals("Square millimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*100.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square centimeter") && areacbox2.getSelectedItem().equals("Square foot"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00107639104;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square centimeter") && areacbox2.getSelectedItem().equals("Acre"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0000000247105407;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square millimeter") && areacbox2.getSelectedItem().equals("Square kilometer"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000000000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square millimeter") && areacbox2.getSelectedItem().equals("Hectare"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/10000000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square millimeter") && areacbox2.getSelectedItem().equals("Square meter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square millimeter") && areacbox2.getSelectedItem().equals("Square decimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/10000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square millimeter") && areacbox2.getSelectedItem().equals("Square centimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/100.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square millimeter") && areacbox2.getSelectedItem().equals("Square foot"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0000107639104;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square millimeter") && areacbox2.getSelectedItem().equals("Acre"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000000000247105407;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square foot") && areacbox2.getSelectedItem().equals("Square kilometer"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00000009290304;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square foot") && areacbox2.getSelectedItem().equals("Hectare"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000009290304;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square foot") && areacbox2.getSelectedItem().equals("Square meter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.09290304;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square foot") && areacbox2.getSelectedItem().equals("Square decimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*9.290304;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square foot") && areacbox2.getSelectedItem().equals("Square centimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*929.0304;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square foot") && areacbox2.getSelectedItem().equals("Square millimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*92903.04;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Square foot") && areacbox2.getSelectedItem().equals("Acre"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0000229568435;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Acre") && areacbox2.getSelectedItem().equals("Square kilometer"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.004046856;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Acre") && areacbox2.getSelectedItem().equals("Hectare"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.4046856;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Acre") && areacbox2.getSelectedItem().equals("Square meter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*4046.856;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Acre") && areacbox2.getSelectedItem().equals("Square decimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*404685.6;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Acre") && areacbox2.getSelectedItem().equals("Square centimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*40468560.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Acre") && areacbox2.getSelectedItem().equals("Square millimeter"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*4046856000.0;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else if(areacbox1.getSelectedItem().equals("Acre") && areacbox2.getSelectedItem().equals("Square foot"))
			{
				String source=areatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*43559.9955;
				String dest=String.valueOf(result);
				areatxt2.setText(dest);
			}
			else
			{
				areatxt2.setText("0");
			}
		}
		catch(Exception e)
		{
		}
	}
	
	void updatedataText()
	{
		try
		{
			if(datacbox1.getSelectedItem().equals(datacbox2.getSelectedItem()))
			{
				datatxt2.setText(datatxt1.getText());
			}
			else if(datacbox1.getSelectedItem().equals("Byte B") && datacbox2.getSelectedItem().equals("Kilobyte KB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1024.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Byte B") && datacbox2.getSelectedItem().equals("Megabyte MB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1048576.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Byte B") && datacbox2.getSelectedItem().equals("Gigabyte GB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000000000931322575;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Byte B") && datacbox2.getSelectedItem().equals("Terabyte TB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000000000000909494702;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Byte B") && datacbox2.getSelectedItem().equals("Petabyte PB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00000000000000088817842;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Kilobyte KB") && datacbox2.getSelectedItem().equals("Byte B"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1024.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Kilobyte KB") && datacbox2.getSelectedItem().equals("Megabyte MB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0009765625;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Kilobyte KB") && datacbox2.getSelectedItem().equals("Gigabyte GB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000000953674316;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Kilobyte KB") && datacbox2.getSelectedItem().equals("Terabyte TB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000000000931322575;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Kilobyte KB") && datacbox2.getSelectedItem().equals("Petabyte PB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000000000000909494702;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Megabyte MB") && datacbox2.getSelectedItem().equals("Byte B"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1048576.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Megabyte MB") && datacbox2.getSelectedItem().equals("Kilobyte KB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1024.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Megabyte MB") && datacbox2.getSelectedItem().equals("Gigabyte GB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0009765625;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Megabyte MB") && datacbox2.getSelectedItem().equals("Terabyte TB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000000953674316;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Megabyte MB") && datacbox2.getSelectedItem().equals("Petabyte PB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000000000931322575;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Gigabyte GB") && datacbox2.getSelectedItem().equals("Byte B"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1073741820;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Gigabyte GB") && datacbox2.getSelectedItem().equals("Kilobyte KB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1048576.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Gigabyte GB") && datacbox2.getSelectedItem().equals("Megabyte MB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1024.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Gigabyte GB") && datacbox2.getSelectedItem().equals("Terabyte TB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0009765625;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Gigabyte GB") && datacbox2.getSelectedItem().equals("Petabyte PB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000000953674316;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Terabyte TB") && datacbox2.getSelectedItem().equals("Byte B"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1099511630000.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Terabyte TB") && datacbox2.getSelectedItem().equals("Kilobyte KB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1073741820.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Terabyte TB") && datacbox2.getSelectedItem().equals("Megabyte MB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1048576.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Terabyte TB") && datacbox2.getSelectedItem().equals("Gigabyte GB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1024.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Terabyte TB") && datacbox2.getSelectedItem().equals("Petabyte PB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0009765625;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Petabyte PB") && datacbox2.getSelectedItem().equals("Byte B"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1125899910000000.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Petabyte PB") && datacbox2.getSelectedItem().equals("Kilobyte KB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1099511630000.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Petabyte PB") && datacbox2.getSelectedItem().equals("Megabyte MB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1073741820.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Petabyte PB") && datacbox2.getSelectedItem().equals("Gigabyte GB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1048576.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
			else if(datacbox1.getSelectedItem().equals("Petabyte PB") && datacbox2.getSelectedItem().equals("Terabyte TB"))
			{
				String source=datatxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1024.0;
				String dest=String.valueOf(result);
				datatxt2.setText(dest);
			}
		}
		catch(Exception e)
		{
		}
	}
	
	void updatediscountText()
	{
		try
		{
			double originalpricetemp=Double.parseDouble(originalpricetxt.getText());
			double discountpercenttemp=Double.parseDouble(discountpercenttxt.getText());
			
			if(discountpercenttemp>=100)
			{
				JOptionPane.showMessageDialog(null,"Enter a valid discount percentage");
				discountpercenttxt.setText("0");
				return;
			}
			else
			{
				double reducedamt=(discountpercenttemp/100)*originalpricetemp;
				double finalamt=originalpricetemp-reducedamt;
				finalpricetxt.setText(String.valueOf(finalamt));
				yousavetxt.setText(String.valueOf(reducedamt));
			}
		}
		catch(Exception e)
		{
		}
	}
	
	void updatelengthText()
	{
		try
		{
			if(lengthcbox1.getSelectedItem().equals(lengthcbox2.getSelectedItem()))
			{
				lengthtxt2.setText(lengthtxt1.getText());
			}
			else if(lengthcbox1.getSelectedItem().equals("Kilometer km") && lengthcbox2.getSelectedItem().equals("Meter m"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Kilometer km") && lengthcbox2.getSelectedItem().equals("Decimeter dm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*10000.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Kilometer km") && lengthcbox2.getSelectedItem().equals("Centimeter cm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*100000.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Kilometer km") && lengthcbox2.getSelectedItem().equals("Millimeter mm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000000.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Kilometer km") && lengthcbox2.getSelectedItem().equals("Mile mi"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.621371192;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Kilometer km") && lengthcbox2.getSelectedItem().equals("Foot ft"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*3280.8399;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Kilometer km") && lengthcbox2.getSelectedItem().equals("Inch in"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*39370.0787;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Kilometer km") && lengthcbox2.getSelectedItem().equals("Yard yd"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1093.6133;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Meter m") && lengthcbox2.getSelectedItem().equals("Kilometer km"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Meter m") && lengthcbox2.getSelectedItem().equals("Decimeter dm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*10.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Meter m") && lengthcbox2.getSelectedItem().equals("Centimeter cm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*100.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Meter m") && lengthcbox2.getSelectedItem().equals("Millimeter mm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Meter m") && lengthcbox2.getSelectedItem().equals("Mile mi"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000621371192;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Meter m") && lengthcbox2.getSelectedItem().equals("Foot ft"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*3.2808399;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Meter m") && lengthcbox2.getSelectedItem().equals("Inch in"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*39.3700787;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Meter m") && lengthcbox2.getSelectedItem().equals("Yard yd"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1.0936133;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Decimeter dm") && lengthcbox2.getSelectedItem().equals("Kilometer km"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0001;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Decimeter dm") && lengthcbox2.getSelectedItem().equals("Meter m"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.1;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Decimeter dm") && lengthcbox2.getSelectedItem().equals("Centimeter cm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*10.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Decimeter dm") && lengthcbox2.getSelectedItem().equals("Millimeter mm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*100.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Decimeter dm") && lengthcbox2.getSelectedItem().equals("Mile mi"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0000621371192;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Decimeter dm") && lengthcbox2.getSelectedItem().equals("Foot ft"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.32808399;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Decimeter dm") && lengthcbox2.getSelectedItem().equals("Inch in"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*3.93700787;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Decimeter dm") && lengthcbox2.getSelectedItem().equals("Yard yd"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.10936133;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Centimeter cm") && lengthcbox2.getSelectedItem().equals("Kilometer km"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/100000.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Centimeter cm") && lengthcbox2.getSelectedItem().equals("Meter m"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/100.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Centimeter cm") && lengthcbox2.getSelectedItem().equals("Decimeter dm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.1;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Centimeter cm") && lengthcbox2.getSelectedItem().equals("Millimeter mm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*10.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Centimeter cm") && lengthcbox2.getSelectedItem().equals("Mile mi"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00000621371192;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Centimeter cm") && lengthcbox2.getSelectedItem().equals("Foot ft"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.032808399;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Centimeter cm") && lengthcbox2.getSelectedItem().equals("Inch in"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.393700787;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Centimeter cm") && lengthcbox2.getSelectedItem().equals("Yard yd"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.010936133;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Millimeter mm") && lengthcbox2.getSelectedItem().equals("Kilometer km"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000000.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Millimeter mm") && lengthcbox2.getSelectedItem().equals("Meter m"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Millimeter mm") && lengthcbox2.getSelectedItem().equals("Decimeter dm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/100.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Millimeter mm") && lengthcbox2.getSelectedItem().equals("Centimeter cm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/10.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Millimeter mm") && lengthcbox2.getSelectedItem().equals("Mile mi"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000000621371192;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Millimeter mm") && lengthcbox2.getSelectedItem().equals("Foot ft"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0032808399;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Millimeter mm") && lengthcbox2.getSelectedItem().equals("Inch in"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0393700787;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Millimeter mm") && lengthcbox2.getSelectedItem().equals("Yard yd"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0010936133;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Mile mi") && lengthcbox2.getSelectedItem().equals("Kilometer km"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1.609344;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Mile mi") && lengthcbox2.getSelectedItem().equals("Meter m"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1609.344;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Mile mi") && lengthcbox2.getSelectedItem().equals("Decimeter dm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*16093.44;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Mile mi") && lengthcbox2.getSelectedItem().equals("Centimeter cm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*160934.4;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Mile mi") && lengthcbox2.getSelectedItem().equals("Millimeter mm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1609344.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Mile mi") && lengthcbox2.getSelectedItem().equals("Foot ft"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*5280.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Mile mi") && lengthcbox2.getSelectedItem().equals("Inch in"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*63360.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Mile mi") && lengthcbox2.getSelectedItem().equals("Yard yd"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1760.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Foot ft") && lengthcbox2.getSelectedItem().equals("Kilometer km"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0003048;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Foot ft") && lengthcbox2.getSelectedItem().equals("Meter m"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.3048;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Foot ft") && lengthcbox2.getSelectedItem().equals("Decimeter dm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*3.048;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Foot ft") && lengthcbox2.getSelectedItem().equals("Centimeter cm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*30.48;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Foot ft") && lengthcbox2.getSelectedItem().equals("Millimeter mm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*304.8;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Foot ft") && lengthcbox2.getSelectedItem().equals("Mile mi"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000189393939;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Foot ft") && lengthcbox2.getSelectedItem().equals("Inch in"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*12.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Foot ft") && lengthcbox2.getSelectedItem().equals("Yard yd"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.333333333;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Inch in") && lengthcbox2.getSelectedItem().equals("Kilometer km"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0000254;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Inch in") && lengthcbox2.getSelectedItem().equals("Meter m"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0254;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Inch in") && lengthcbox2.getSelectedItem().equals("Decimeter dm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.254;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Inch in") && lengthcbox2.getSelectedItem().equals("Centimeter cm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*2.54;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Inch in") && lengthcbox2.getSelectedItem().equals("Millimeter mm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*25.4;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Inch in") && lengthcbox2.getSelectedItem().equals("Mile mi"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0000157828283;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Inch in") && lengthcbox2.getSelectedItem().equals("Foot ft"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0833333333;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Inch in") && lengthcbox2.getSelectedItem().equals("Yard yd"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0277777778;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Yard yd") && lengthcbox2.getSelectedItem().equals("Kilometer km"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0009144;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Yard yd") && lengthcbox2.getSelectedItem().equals("Meter m"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.9144;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Yard yd") && lengthcbox2.getSelectedItem().equals("Decimeter dm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*9.144;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Yard yd") && lengthcbox2.getSelectedItem().equals("Centimeter cm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*91.44;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Yard yd") && lengthcbox2.getSelectedItem().equals("Millimeter mm"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*914.4;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Yard yd") && lengthcbox2.getSelectedItem().equals("Mile mi"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000568181818;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Yard yd") && lengthcbox2.getSelectedItem().equals("Foot ft"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*3.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
			else if(lengthcbox1.getSelectedItem().equals("Yard yd") && lengthcbox2.getSelectedItem().equals("Inch in"))
			{
				String source=lengthtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*36.0;
				String dest=String.valueOf(result);
				lengthtxt2.setText(dest);
			}
		}
		catch(Exception e)
		{
		}
		
	}
	
	void updatemassText()
	{
		try
		{
			if(masscbox1.getSelectedItem().equals(masscbox2.getSelectedItem()))
			{
				masstxt2.setText(masstxt1.getText());
			}
			else if(masscbox1.getSelectedItem().equals("Tonne t") && masscbox2.getSelectedItem().equals("Kilogram kg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Tonne t") && masscbox2.getSelectedItem().equals("Gram g"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Tonne t") && masscbox2.getSelectedItem().equals("Milligram mg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000000000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Tonne t") && masscbox2.getSelectedItem().equals("Quintal q"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*10.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Tonne t") && masscbox2.getSelectedItem().equals("Pound lb"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*2204.62262;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Tonne t") && masscbox2.getSelectedItem().equals("Ounce oz"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*35273.9619;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Tonne t") && masscbox2.getSelectedItem().equals("Carat ct"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*5000000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Kilogram kg") && masscbox2.getSelectedItem().equals("Tonne t"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Kilogram kg") && masscbox2.getSelectedItem().equals("Gram g"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Kilogram kg") && masscbox2.getSelectedItem().equals("Milligram mg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Kilogram kg") && masscbox2.getSelectedItem().equals("Quintal q"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/100.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Kilogram kg") && masscbox2.getSelectedItem().equals("Pound lb"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*2.20462262;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Kilogram kg") && masscbox2.getSelectedItem().equals("Ounce oz"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*35.2739619;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Kilogram kg") && masscbox2.getSelectedItem().equals("Carat ct"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*5000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Gram g") && masscbox2.getSelectedItem().equals("Tonne t"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Gram g") && masscbox2.getSelectedItem().equals("Kilogram kg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Gram g") && masscbox2.getSelectedItem().equals("Milligram mg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Gram g") && masscbox2.getSelectedItem().equals("Quintal q"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/100000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Gram g") && masscbox2.getSelectedItem().equals("Pound lb"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00220462262;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Gram g") && masscbox2.getSelectedItem().equals("Ounce oz"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0352739619;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Gram g") && masscbox2.getSelectedItem().equals("Carat ct"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*5.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Milligram mg") && masscbox2.getSelectedItem().equals("Tonne t"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000000000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Milligram mg") && masscbox2.getSelectedItem().equals("Kilogram kg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Milligram mg") && masscbox2.getSelectedItem().equals("Gram g"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Milligram mg") && masscbox2.getSelectedItem().equals("Quintal q"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/100000000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Milligram mg") && masscbox2.getSelectedItem().equals("Pound lb"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00000220462262;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Milligram mg") && masscbox2.getSelectedItem().equals("Ounce oz"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0000352739619;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Milligram mg") && masscbox2.getSelectedItem().equals("Carat ct"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/200.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Quintal q") && masscbox2.getSelectedItem().equals("Tonne t"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/10.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Quintal q") && masscbox2.getSelectedItem().equals("Kilogram kg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*100.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Quintal q") && masscbox2.getSelectedItem().equals("Gram g"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*100000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Quintal q") && masscbox2.getSelectedItem().equals("Milligram mg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*100000000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Quintal q") && masscbox2.getSelectedItem().equals("Pound lb"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*220.462262;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Quintal q") && masscbox2.getSelectedItem().equals("Ounce oz"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*3527.39619;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Quintal q") && masscbox2.getSelectedItem().equals("Carat ct"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*500000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Pound lb") && masscbox2.getSelectedItem().equals("Tonne t"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00045359237;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Pound lb") && masscbox2.getSelectedItem().equals("Kilogram kg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.45359237;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Pound lb") && masscbox2.getSelectedItem().equals("Gram g"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*453.59237;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Pound lb") && masscbox2.getSelectedItem().equals("Milligram mg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*453592.37;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Pound lb") && masscbox2.getSelectedItem().equals("Quintal q"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0045359237;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Pound lb") && masscbox2.getSelectedItem().equals("Ounce oz"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*16.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Pound lb") && masscbox2.getSelectedItem().equals("Carat ct"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*2267.96185;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Ounce oz") && masscbox2.getSelectedItem().equals("Tonne t"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0000283495231;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Ounce oz") && masscbox2.getSelectedItem().equals("Kilogram kg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0283495231;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Ounce oz") && masscbox2.getSelectedItem().equals("Gram g"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*28.3495231;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Ounce oz") && masscbox2.getSelectedItem().equals("Milligram mg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*28349.5231;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Ounce oz") && masscbox2.getSelectedItem().equals("Quintal q"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000283495231;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Ounce oz") && masscbox2.getSelectedItem().equals("Pound lb"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0625;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Ounce oz") && masscbox2.getSelectedItem().equals("Carat ct"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*141.747616;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Carat ct") && masscbox2.getSelectedItem().equals("Tonne t"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/5000000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Carat ct") && masscbox2.getSelectedItem().equals("Kilogram kg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/5000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Carat ct") && masscbox2.getSelectedItem().equals("Gram g"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.2;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Carat ct") && masscbox2.getSelectedItem().equals("Milligram mg"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*200.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Carat ct") && masscbox2.getSelectedItem().equals("Quintal q"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/500000.0;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Carat ct") && masscbox2.getSelectedItem().equals("Pound lb"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000440924524;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
			else if(masscbox1.getSelectedItem().equals("Carat ct") && masscbox2.getSelectedItem().equals("Ounce oz"))
			{
				String source=masstxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00705479239;
				String dest=String.valueOf(result);
				masstxt2.setText(dest);
			}
		}
		catch(Exception e)
		{
		}
	}
	
	void updatespeedText()
	{
		try
		{
			if(speedcbox1.getSelectedItem().equals(speedcbox2.getSelectedItem()))
			{
				speedtxt2.setText(speedtxt1.getText());
			}
			else if(speedcbox1.getSelectedItem().equals("Meter per second m/s") && speedcbox2.getSelectedItem().equals("Kilometer per hour km/h"))
			{
				String source=speedtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*3.6;
				String dest=String.valueOf(result);
				speedtxt2.setText(dest);
			}
			else if(speedcbox1.getSelectedItem().equals("Meter per second m/s") && speedcbox2.getSelectedItem().equals("Kilometer per second km/s"))
			{
				String source=speedtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				speedtxt2.setText(dest);
			}
			else if(speedcbox1.getSelectedItem().equals("Meter per second m/s") && speedcbox2.getSelectedItem().equals("Mile per hour mph"))
			{
				String source=speedtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*2.23693629;
				String dest=String.valueOf(result);
				speedtxt2.setText(dest);
			}
			else if(speedcbox1.getSelectedItem().equals("Kilometer per hour km/h") && speedcbox2.getSelectedItem().equals("Meter per second m/s"))
			{
				String source=speedtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.277777778;
				String dest=String.valueOf(result);
				speedtxt2.setText(dest);
			}
			else if(speedcbox1.getSelectedItem().equals("Kilometer per hour km/h") && speedcbox2.getSelectedItem().equals("Kilometer per second km/s"))
			{
				String source=speedtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000277777778;
				String dest=String.valueOf(result);
				speedtxt2.setText(dest);
			}
			else if(speedcbox1.getSelectedItem().equals("Kilometer per hour km/h") && speedcbox2.getSelectedItem().equals("Mile per hour mph"))
			{
				String source=speedtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.621371192;
				String dest=String.valueOf(result);
				speedtxt2.setText(dest);
			}
			else if(speedcbox1.getSelectedItem().equals("Kilometer per second km/s") && speedcbox2.getSelectedItem().equals("Meter per second m/s"))
			{
				String source=speedtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				speedtxt2.setText(dest);
			}
			else if(speedcbox1.getSelectedItem().equals("Kilometer per second km/s") && speedcbox2.getSelectedItem().equals("Kilometer per hour km/h"))
			{
				String source=speedtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*3600.0;
				String dest=String.valueOf(result);
				speedtxt2.setText(dest);
			}
			else if(speedcbox1.getSelectedItem().equals("Kilometer per second km/s") && speedcbox2.getSelectedItem().equals("Mile per hour mph"))
			{
				String source=speedtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*2236.93629;
				String dest=String.valueOf(result);
				speedtxt2.setText(dest);
			}
			else if(speedcbox1.getSelectedItem().equals("Mile per hour mph") && speedcbox2.getSelectedItem().equals("Meter per second m/s"))
			{
				String source=speedtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.44704;
				String dest=String.valueOf(result);
				speedtxt2.setText(dest);
			}
			else if(speedcbox1.getSelectedItem().equals("Mile per hour mph") && speedcbox2.getSelectedItem().equals("Kilometer per hour km/h"))
			{
				String source=speedtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1.609344;
				String dest=String.valueOf(result);
				speedtxt2.setText(dest);
			}
			else if(speedcbox1.getSelectedItem().equals("Mile per hour mph") && speedcbox2.getSelectedItem().equals("Kilometer per second km/s"))
			{
				String source=speedtxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00044704;
				String dest=String.valueOf(result);
				speedtxt2.setText(dest);
			}
		}
		catch(Exception e)
		{
		}
	}
	
	void updatetemperatureText()
	{
		try
		{
			if(temperaturecbox1.getSelectedItem().equals(temperaturecbox2.getSelectedItem()))
			{
				temperaturetxt2.setText(temperaturetxt1.getText());
			}
			else if(temperaturecbox1.getSelectedItem().equals("Celsius C") && temperaturecbox2.getSelectedItem().equals("Fahrenheit F"))
			{
				String source=temperaturetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=((9*sourcevalue)/5)+32.0;
				String dest=String.valueOf(result);
				temperaturetxt2.setText(dest);
			}
			else if(temperaturecbox1.getSelectedItem().equals("Celsius C") && temperaturecbox2.getSelectedItem().equals("Kelvin K"))
			{
				String source=temperaturetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue+273.15;
				String dest=String.valueOf(result);
				temperaturetxt2.setText(dest);
			}
			else if(temperaturecbox1.getSelectedItem().equals("Fahrenheit F") && temperaturecbox2.getSelectedItem().equals("Celsius C"))
			{
				String source=temperaturetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=(sourcevalue-32)*(5.0/9.0);
				String dest=String.valueOf(result);
				temperaturetxt2.setText(dest);
			}
			else if(temperaturecbox1.getSelectedItem().equals("Fahrenheit F") && temperaturecbox2.getSelectedItem().equals("Kelvin K"))
			{
				String source=temperaturetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=((sourcevalue-32)*(5.0/9.0))+273.15;
				String dest=String.valueOf(result);
				temperaturetxt2.setText(dest);
			}
			else if(temperaturecbox1.getSelectedItem().equals("Kelvin K") && temperaturecbox2.getSelectedItem().equals("Celsius C"))
			{
				String source=temperaturetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue-273.15;
				String dest=String.valueOf(result);
				temperaturetxt2.setText(dest);
			}
			else if(temperaturecbox1.getSelectedItem().equals("Kelvin K") && temperaturecbox2.getSelectedItem().equals("Fahrenheit F"))
			{
				String source=temperaturetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=(sourcevalue-273.15)*1.8+32.0;
				String dest=String.valueOf(result);
				temperaturetxt2.setText(dest);
			}
		}
		catch(Exception e)
		{
		}
	}
	
	void updatetimeText()
	{
		try
		{
			if(timecbox1.getSelectedItem().equals(timecbox2.getSelectedItem()))
			{
				timetxt2.setText(timetxt1.getText());
			}
			else if(timecbox1.getSelectedItem().equals("Year y") && timecbox2.getSelectedItem().equals("Week wk"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*52.1428571;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Year y") && timecbox2.getSelectedItem().equals("Day d"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*365.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Year y") && timecbox2.getSelectedItem().equals("Hour h"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*8760.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Year y") && timecbox2.getSelectedItem().equals("Minute min"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*525600.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Year y") && timecbox2.getSelectedItem().equals("Second s"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*31536000.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Year y") && timecbox2.getSelectedItem().equals("Millisecond ms"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*31536000000.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Week wk") && timecbox2.getSelectedItem().equals("Year y"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0191780822;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Week wk") && timecbox2.getSelectedItem().equals("Day d"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*7.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Week wk") && timecbox2.getSelectedItem().equals("Hour h"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*168.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Week wk") && timecbox2.getSelectedItem().equals("Minute min"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*10080.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Week wk") && timecbox2.getSelectedItem().equals("Second s"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*604800.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Week wk") && timecbox2.getSelectedItem().equals("Millisecond ms"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*604800000.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Day d") && timecbox2.getSelectedItem().equals("Year y"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00273972603;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Day d") && timecbox2.getSelectedItem().equals("Week wk"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.142857143;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Day d") && timecbox2.getSelectedItem().equals("Hour h"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*24.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Day d") && timecbox2.getSelectedItem().equals("Minute min"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1440.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Day d") && timecbox2.getSelectedItem().equals("Second s"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*86400.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Day d") && timecbox2.getSelectedItem().equals("Millisecond ms"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*86400000.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Hour h") && timecbox2.getSelectedItem().equals("Year y"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000114155251;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Hour h") && timecbox2.getSelectedItem().equals("Week wk"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00595238095;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Hour h") && timecbox2.getSelectedItem().equals("Day d"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/24.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Hour h") && timecbox2.getSelectedItem().equals("Minute min"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*60.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Hour h") && timecbox2.getSelectedItem().equals("Second s"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*3600.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Hour h") && timecbox2.getSelectedItem().equals("Millisecond ms"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*3600000.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Minute min") && timecbox2.getSelectedItem().equals("Year y"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00000190258752;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Minute min") && timecbox2.getSelectedItem().equals("Week wk"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0000992063492;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Minute min") && timecbox2.getSelectedItem().equals("Day d"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000694444444;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Minute min") && timecbox2.getSelectedItem().equals("Hour h"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0166666667;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Minute min") && timecbox2.getSelectedItem().equals("Second s"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*60.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Minute min") && timecbox2.getSelectedItem().equals("Millisecond ms"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*60000.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Second s") && timecbox2.getSelectedItem().equals("Year y"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000000031709792;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Second s") && timecbox2.getSelectedItem().equals("Week wk"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00000165343915;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Second s") && timecbox2.getSelectedItem().equals("Day d"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0000115740741;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Second s") && timecbox2.getSelectedItem().equals("Hour h"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000277777778;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Second s") && timecbox2.getSelectedItem().equals("Minute min"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0166666667;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Second s") && timecbox2.getSelectedItem().equals("Millisecond ms"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Millisecond ms") && timecbox2.getSelectedItem().equals("Year y"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.000000000031709792;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Millisecond ms") && timecbox2.getSelectedItem().equals("Week wk"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00000000165343915;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Millisecond ms") && timecbox2.getSelectedItem().equals("Day d"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0000000115740741;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Millisecond ms") && timecbox2.getSelectedItem().equals("Hour h"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.00000027777777;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Millisecond ms") && timecbox2.getSelectedItem().equals("Minute min"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.0000166666667;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
			else if(timecbox1.getSelectedItem().equals("Millisecond ms") && timecbox2.getSelectedItem().equals("Second s"))
			{
				String source=timetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*0.001;
				String dest=String.valueOf(result);
				timetxt2.setText(dest);
			}
		}
		catch(Exception e)
		{
		}
	}
	
	void updatevolumeText()
	{
		try
		{
			if(volumecbox1.getSelectedItem().equals(volumecbox2.getSelectedItem()))
			{
				volumetxt2.setText(volumetxt1.getText());
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic meter") && volumecbox2.getSelectedItem().equals("Cubic decimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic meter") && volumecbox2.getSelectedItem().equals("Cubic centimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic meter") && volumecbox2.getSelectedItem().equals("Cubic millimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000000000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic meter") && volumecbox2.getSelectedItem().equals("Liter l"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic meter") && volumecbox2.getSelectedItem().equals("Milliliter ml"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic decimeter") && volumecbox2.getSelectedItem().equals("Cubic meter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic decimeter") && volumecbox2.getSelectedItem().equals("Cubic centimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic decimeter") && volumecbox2.getSelectedItem().equals("Cubic millimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic decimeter") && volumecbox2.getSelectedItem().equals("Liter l"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic decimeter") && volumecbox2.getSelectedItem().equals("Milliliter ml"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic centimeter") && volumecbox2.getSelectedItem().equals("Cubic meter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic centimeter") && volumecbox2.getSelectedItem().equals("Cubic decimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic centimeter") && volumecbox2.getSelectedItem().equals("Cubic millimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic centimeter") && volumecbox2.getSelectedItem().equals("Liter l"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic centimeter") && volumecbox2.getSelectedItem().equals("Milliliter ml"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic millimeter") && volumecbox2.getSelectedItem().equals("Cubic meter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000000000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic millimeter") && volumecbox2.getSelectedItem().equals("Cubic decimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic millimeter") && volumecbox2.getSelectedItem().equals("Cubic centimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic millimeter") && volumecbox2.getSelectedItem().equals("Liter l"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Cubic millimeter") && volumecbox2.getSelectedItem().equals("Milliliter ml"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Liter l") && volumecbox2.getSelectedItem().equals("Cubic meter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Liter l") && volumecbox2.getSelectedItem().equals("Cubic decimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Liter l") && volumecbox2.getSelectedItem().equals("Cubic centimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Liter l") && volumecbox2.getSelectedItem().equals("Cubic millimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Liter l") && volumecbox2.getSelectedItem().equals("Milliliter ml"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Milliliter ml") && volumecbox2.getSelectedItem().equals("Cubic meter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Milliliter ml") && volumecbox2.getSelectedItem().equals("Cubic decimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Milliliter ml") && volumecbox2.getSelectedItem().equals("Cubic centimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Milliliter ml") && volumecbox2.getSelectedItem().equals("Cubic millimeter"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue*1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
			else if(volumecbox1.getSelectedItem().equals("Milliliter ml") && volumecbox2.getSelectedItem().equals("Liter l"))
			{
				String source=volumetxt1.getText();
				double sourcevalue=Double.parseDouble(source);
				double result=sourcevalue/1000.0;
				String dest=String.valueOf(result);
				volumetxt2.setText(dest);
			}
		}
		catch(Exception e)
		{
		}
	}
	
	void updatenumsystemText()
	{
		try
		{
			if(numsystemcbox1.getSelectedItem().equals("Binary BIN") && numsystemcbox2.getSelectedItem().equals("Binary BIN"))
			{
				btn2.setVisible(false);
				btn3.setVisible(false);
				btn4.setVisible(false);
				btn5.setVisible(false);
				btn6.setVisible(false);
				btn7.setVisible(false);
				btn8.setVisible(false);
				btn9.setVisible(false);
				Abtn.setVisible(false);
				Bbtn.setVisible(false);
				Cbtn.setVisible(false);
				Dbtn.setVisible(false);
				Ebtn.setVisible(false);
				Fbtn.setVisible(false);
				numsystemtxt2.setText(numsystemtxt1.getText());
			}
			else if(numsystemcbox1.getSelectedItem().equals("Octal OCT") && numsystemcbox2.getSelectedItem().equals("Octal OCT"))
			{
				btn2.setVisible(true);
				btn3.setVisible(true);
				btn4.setVisible(true);
				btn5.setVisible(true);
				btn6.setVisible(true);
				btn7.setVisible(true);
				btn8.setVisible(false);
				btn9.setVisible(false);
				Abtn.setVisible(false);
				Bbtn.setVisible(false);
				Cbtn.setVisible(false);
				Dbtn.setVisible(false);
				Ebtn.setVisible(false);
				Fbtn.setVisible(false);
				numsystemtxt2.setText(numsystemtxt1.getText());
			}
			else if(numsystemcbox1.getSelectedItem().equals("Decimal DEC") && numsystemcbox2.getSelectedItem().equals("Decimal DEC"))
			{
				btn2.setVisible(true);
				btn3.setVisible(true);
				btn4.setVisible(true);
				btn5.setVisible(true);
				btn6.setVisible(true);
				btn7.setVisible(true);
				btn8.setVisible(true);
				btn9.setVisible(true);
				Abtn.setVisible(false);
				Bbtn.setVisible(false);
				Cbtn.setVisible(false);
				Dbtn.setVisible(false);
				Ebtn.setVisible(false);
				Fbtn.setVisible(false);
				numsystemtxt2.setText(numsystemtxt1.getText());
			}
			else if(numsystemcbox1.getSelectedItem().equals("Hexadecimal HEX") && numsystemcbox2.getSelectedItem().equals("Hexadecimal HEX"))
			{
				btn2.setVisible(true);
				btn3.setVisible(true);
				btn4.setVisible(true);
				btn5.setVisible(true);
				btn6.setVisible(true);
				btn7.setVisible(true);
				btn8.setVisible(true);
				btn9.setVisible(true);
				Abtn.setVisible(true);
				Bbtn.setVisible(true);
				Cbtn.setVisible(true);
				Dbtn.setVisible(true);
				Ebtn.setVisible(true);
				Fbtn.setVisible(true);
				numsystemtxt2.setText(numsystemtxt1.getText());
			}
			else if(numsystemcbox1.getSelectedItem().equals("Binary BIN") && numsystemcbox2.getSelectedItem().equals("Decimal DEC"))
			{
				btn2.setVisible(false);
				btn3.setVisible(false);
				btn4.setVisible(false);
				btn5.setVisible(false);
				btn6.setVisible(false);
				btn7.setVisible(false);
				btn8.setVisible(false);
				btn9.setVisible(false);
				Abtn.setVisible(false);
				Bbtn.setVisible(false);
				Cbtn.setVisible(false);
				Dbtn.setVisible(false);
				Ebtn.setVisible(false);
				Fbtn.setVisible(false);
				String source=numsystemtxt1.getText();
				int decimal=Integer.parseInt(source,2);
				numsystemtxt2.setText(String.valueOf(decimal));
			}
			else if(numsystemcbox1.getSelectedItem().equals("Binary BIN") && numsystemcbox2.getSelectedItem().equals("Octal OCT"))
			{
				btn2.setVisible(false);
				btn3.setVisible(false);
				btn4.setVisible(false);
				btn5.setVisible(false);
				btn6.setVisible(false);
				btn7.setVisible(false);
				btn8.setVisible(false);
				btn9.setVisible(false);
				Abtn.setVisible(false);
				Bbtn.setVisible(false);
				Cbtn.setVisible(false);
				Dbtn.setVisible(false);
				Ebtn.setVisible(false);
				Fbtn.setVisible(false);
				String source=numsystemtxt1.getText();
				int decimal=Integer.parseInt(source,2);
				String octal=Integer.toOctalString(decimal);
				numsystemtxt2.setText(String.valueOf(octal));
			}
			else if(numsystemcbox1.getSelectedItem().equals("Binary BIN") && numsystemcbox2.getSelectedItem().equals("Hexadecimal HEX"))
			{
				btn2.setVisible(false);
				btn3.setVisible(false);
				btn4.setVisible(false);
				btn5.setVisible(false);
				btn6.setVisible(false);
				btn7.setVisible(false);
				btn8.setVisible(false);
				btn9.setVisible(false);
				Abtn.setVisible(false);
				Bbtn.setVisible(false);
				Cbtn.setVisible(false);
				Dbtn.setVisible(false);
				Ebtn.setVisible(false);
				Fbtn.setVisible(false);
				String source=numsystemtxt1.getText();
				int decimal=Integer.parseInt(source,2);
				String hexadecimal=Integer.toHexString(decimal);
				numsystemtxt2.setText(String.valueOf(hexadecimal));
			}
			else if(numsystemcbox1.getSelectedItem().equals("Octal OCT") && numsystemcbox2.getSelectedItem().equals("Binary BIN"))
			{
				btn2.setVisible(true);
				btn3.setVisible(true);
				btn4.setVisible(true);
				btn5.setVisible(true);
				btn6.setVisible(true);
				btn7.setVisible(true);
				btn8.setVisible(false);
				btn9.setVisible(false);
				Abtn.setVisible(false);
				Bbtn.setVisible(false);
				Cbtn.setVisible(false);
				Dbtn.setVisible(false);
				Ebtn.setVisible(false);
				Fbtn.setVisible(false);
				String source=numsystemtxt1.getText();
				int octal=Integer.parseInt(source,8);
				String binary=Integer.toBinaryString(octal);
				numsystemtxt2.setText(String.valueOf(binary));
			}
			else if(numsystemcbox1.getSelectedItem().equals("Octal OCT") && numsystemcbox2.getSelectedItem().equals("Decimal DEC"))
			{
				btn2.setVisible(true);
				btn3.setVisible(true);
				btn4.setVisible(true);
				btn5.setVisible(true);
				btn6.setVisible(true);
				btn7.setVisible(true);
				btn8.setVisible(false);
				btn9.setVisible(false);
				Abtn.setVisible(false);
				Bbtn.setVisible(false);
				Cbtn.setVisible(false);
				Dbtn.setVisible(false);
				Ebtn.setVisible(false);
				Fbtn.setVisible(false);
				String source=numsystemtxt1.getText();
				int decimal=Integer.parseInt(source,8);
				numsystemtxt2.setText(String.valueOf(decimal));
			}
			else if(numsystemcbox1.getSelectedItem().equals("Octal OCT") && numsystemcbox2.getSelectedItem().equals("Hexadecimal HEX"))
			{
				btn2.setVisible(true);
				btn3.setVisible(true);
				btn4.setVisible(true);
				btn5.setVisible(true);
				btn6.setVisible(true);
				btn7.setVisible(true);
				btn8.setVisible(false);
				btn9.setVisible(false);
				Abtn.setVisible(false);
				Bbtn.setVisible(false);
				Cbtn.setVisible(false);
				Dbtn.setVisible(false);
				Ebtn.setVisible(false);
				Fbtn.setVisible(false);
				String source=numsystemtxt1.getText();
				int decimal=Integer.parseInt(source,8);
				String hexadecimal=Integer.toHexString(decimal);
				numsystemtxt2.setText(String.valueOf(hexadecimal));
			}
			else if(numsystemcbox1.getSelectedItem().equals("Decimal DEC") && numsystemcbox2.getSelectedItem().equals("Binary BIN"))
			{
				btn2.setVisible(true);
				btn3.setVisible(true);
				btn4.setVisible(true);
				btn5.setVisible(true);
				btn6.setVisible(true);
				btn7.setVisible(true);
				btn8.setVisible(true);
				btn9.setVisible(true);
				Abtn.setVisible(false);
				Bbtn.setVisible(false);
				Cbtn.setVisible(false);
				Dbtn.setVisible(false);
				Ebtn.setVisible(false);
				Fbtn.setVisible(false);
				String source=numsystemtxt1.getText();
				int decimal=Integer.parseInt(source);
				String binary=Integer.toBinaryString(decimal);
				numsystemtxt2.setText(binary);
			}
			else if(numsystemcbox1.getSelectedItem().equals("Decimal DEC") && numsystemcbox2.getSelectedItem().equals("Octal OCT"))
			{
				btn2.setVisible(true);
				btn3.setVisible(true);
				btn4.setVisible(true);
				btn5.setVisible(true);
				btn6.setVisible(true);
				btn7.setVisible(true);
				btn8.setVisible(true);
				btn9.setVisible(true);
				Abtn.setVisible(false);
				Bbtn.setVisible(false);
				Cbtn.setVisible(false);
				Dbtn.setVisible(false);
				Ebtn.setVisible(false);
				Fbtn.setVisible(false);
				String source=numsystemtxt1.getText();
				int decimal=Integer.parseInt(source);
				String octal=Integer.toOctalString(decimal);
				numsystemtxt2.setText(octal);
			}
			else if(numsystemcbox1.getSelectedItem().equals("Decimal DEC") && numsystemcbox2.getSelectedItem().equals("Hexadecimal HEX"))
			{
				btn2.setVisible(true);
				btn3.setVisible(true);
				btn4.setVisible(true);
				btn5.setVisible(true);
				btn6.setVisible(true);
				btn7.setVisible(true);
				btn8.setVisible(true);
				btn9.setVisible(true);
				Abtn.setVisible(false);
				Bbtn.setVisible(false);
				Cbtn.setVisible(false);
				Dbtn.setVisible(false);
				Ebtn.setVisible(false);
				Fbtn.setVisible(false);
				String source=numsystemtxt1.getText();
				int decimal=Integer.parseInt(source);
				String hexadecimal=Integer.toHexString(decimal);
				numsystemtxt2.setText(hexadecimal);
			}
			else if(numsystemcbox1.getSelectedItem().equals("Hexadecimal HEX") && numsystemcbox2.getSelectedItem().equals("Binary BIN"))
			{
				btn2.setVisible(true);
				btn3.setVisible(true);
				btn4.setVisible(true);
				btn5.setVisible(true);
				btn6.setVisible(true);
				btn7.setVisible(true);
				btn8.setVisible(true);
				btn9.setVisible(true);
				Abtn.setVisible(true);
				Bbtn.setVisible(true);
				Cbtn.setVisible(true);
				Dbtn.setVisible(true);
				Ebtn.setVisible(true);
				Fbtn.setVisible(true);
				String source=numsystemtxt1.getText();
				int decimal=Integer.parseInt(source,16);
				String binary=Integer.toBinaryString(decimal);
				numsystemtxt2.setText(binary);
			}
			else if(numsystemcbox1.getSelectedItem().equals("Hexadecimal HEX") && numsystemcbox2.getSelectedItem().equals("Octal OCT"))
			{
				btn2.setVisible(true);
				btn3.setVisible(true);
				btn4.setVisible(true);
				btn5.setVisible(true);
				btn6.setVisible(true);
				btn7.setVisible(true);
				btn8.setVisible(true);
				btn9.setVisible(true);
				Abtn.setVisible(true);
				Bbtn.setVisible(true);
				Cbtn.setVisible(true);
				Dbtn.setVisible(true);
				Ebtn.setVisible(true);
				Fbtn.setVisible(true);
				String source=numsystemtxt1.getText();
				int decimal=Integer.parseInt(source,16);
				String octal=Integer.toOctalString(decimal);
				numsystemtxt2.setText(octal);
			}
			else if(numsystemcbox1.getSelectedItem().equals("Hexadecimal HEX") && numsystemcbox2.getSelectedItem().equals("Decimal DEC"))
			{
				btn2.setVisible(true);
				btn3.setVisible(true);
				btn4.setVisible(true);
				btn5.setVisible(true);
				btn6.setVisible(true);
				btn7.setVisible(true);
				btn8.setVisible(true);
				btn9.setVisible(true);
				Abtn.setVisible(true);
				Bbtn.setVisible(true);
				Cbtn.setVisible(true);
				Dbtn.setVisible(true);
				Ebtn.setVisible(true);
				Fbtn.setVisible(true);
				String source=numsystemtxt1.getText();
				int decimal=Integer.parseInt(source,16);
				numsystemtxt2.setText(String.valueOf(decimal));
			}
		}
		catch(Exception e)
		{
		}
	}
	
	public class Panel extends JPanel
	{
		public void paintComponent(Graphics g)
		{
			g.setColor(getBackground());
			g.fillRect(0, 0, getWidth(), getHeight());

			ImageIcon areaImage=new ImageIcon("C:\\Users\\govin\\OneDrive\\Pictures\\Saved Pictures\\IMG-20241213-WA0004.jpg");
			g.drawImage(areaImage.getImage(),40,50,50,50,null);
			ImageIcon bmiImage=new ImageIcon("C:\\Users\\govin\\OneDrive\\Pictures\\Saved Pictures\\IMG-20241213-WA0001.jpg");
			g.drawImage(bmiImage.getImage(),150,50,65,55,null);
			ImageIcon dataImage=new ImageIcon("C:\\Users\\govin\\OneDrive\\Pictures\\Saved Pictures\\IMG-20241213-WA0003.jpg");
			g.drawImage(dataImage.getImage(),260,50,65,55,null);
			ImageIcon discountImage=new ImageIcon("C:\\Users\\govin\\OneDrive\\Pictures\\Saved Pictures\\IMG-20241213-WA0005.jpg");
			g.drawImage(discountImage.getImage(),40,190,55,55,null);
			ImageIcon lengthImage=new ImageIcon("C:\\Users\\govin\\OneDrive\\Pictures\\Saved Pictures\\IMG-20241213-WA0002.jpg");
			g.drawImage(lengthImage.getImage(),150,190,65,55,null);
			ImageIcon massImage=new ImageIcon("C:\\Users\\govin\\OneDrive\\Pictures\\Saved Pictures\\IMG-20241213-WA0006.jpg");
			g.drawImage(massImage.getImage(),260,190,65,55,null);
			ImageIcon numSystemImage=new ImageIcon("C:\\Users\\govin\\OneDrive\\Pictures\\Saved Pictures\\IMG-20241213-WA0007.jpg");
			g.drawImage(numSystemImage.getImage(),40,330,55,55,null);
			ImageIcon speedImage=new ImageIcon("C:\\Users\\govin\\OneDrive\\Pictures\\Saved Pictures\\IMG-20241213-WA0009.jpg");
			g.drawImage(speedImage.getImage(),150,330,65,55,null);
			ImageIcon temperatureImage=new ImageIcon("C:\\Users\\govin\\OneDrive\\Pictures\\Saved Pictures\\IMG-20241213-WA0008.jpg");
			g.drawImage(temperatureImage.getImage(),260,330,65,55,null);
			ImageIcon timeImage=new ImageIcon("C:\\Users\\govin\\OneDrive\\Pictures\\Saved Pictures\\IMG-20241213-WA0012.jpg");
			g.drawImage(timeImage.getImage(),40,470,55,55,null);
			ImageIcon volumeImage=new ImageIcon("C:\\Users\\govin\\OneDrive\\Pictures\\Saved Pictures\\IMG-20241213-WA0013.jpg");
			g.drawImage(volumeImage.getImage(),150,470,65,55,null);
		}
	}
	
	public static void main(String args[])
	{
		new ConverterApp();
	}
}