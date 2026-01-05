package Workshop;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Calculator extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField a;
	private JTextField b;
	private JTextField c;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Calculator frame = new Calculator();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Calculator() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Calculator");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel.setBounds(175, 11, 72, 14);
		contentPane.add(lblNewLabel);
		
		JLabel Number2 = new JLabel("Number2");
		Number2.setBounds(41, 99, 48, 14);
		contentPane.add(Number2);
		
		JLabel Number1 = new JLabel("Number1");
		Number1.setBounds(41, 74, 48, 14);
		contentPane.add(Number1);
		
		a = new JTextField();
		a.setBounds(114, 71, 96, 20);
		contentPane.add(a);
		a.setColumns(10);
		
		b = new JTextField();
		b.setColumns(10);
		b.setBounds(114, 96, 96, 20);
		contentPane.add(b);
		
		JLabel Result = new JLabel("Result");
		Result.setFont(new Font("Tahoma", Font.PLAIN, 12));
		Result.setBounds(41, 137, 48, 14);
		contentPane.add(Result);
		
		c = new JTextField();
		c.setColumns(10);
		c.setBounds(114, 135, 96, 20);
		contentPane.add(c);
		
		JButton add = new JButton("ADD");
		add.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
										double num1 = Double.parseDouble(a.getText());
						double num2 = Double.parseDouble(b.getText());
						double result = num1 + num2;
						c.setText(String.valueOf(result));

			}
		});
		add.setFont(new Font("Tahoma", Font.BOLD, 11));
		add.setBounds(258, 70, 72, 32);
		contentPane.add(add);
		
		JButton sub = new JButton("SUB");
		sub.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double num1 = Double.parseDouble(a.getText());
				double num2 = Double.parseDouble(b.getText());
				double result = num1 - num2;
				c.setText(String.valueOf(result));
			}
		});
		sub.setFont(new Font("Tahoma", Font.BOLD, 11));
		sub.setBounds(340, 69, 72, 32);
		contentPane.add(sub);
		
		JButton mul = new JButton("MUL");
		mul.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double num1 = Double.parseDouble(a.getText());
				double num2 = Double.parseDouble(b.getText());
				double result = num1 * num2;
				c.setText(String.valueOf(result));
			}
		});
		mul.setFont(new Font("Tahoma", Font.BOLD, 11));
		mul.setBounds(258, 113, 72, 38);
		contentPane.add(mul);
		
		JButton div = new JButton("DIV");
		div.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double num1 = Double.parseDouble(a.getText());
				double num2 = Double.parseDouble(b.getText());

				if (num2 == 0) {
					c.setText("Error");
				} else {
					double result = num1 / num2;
					c.setText(String.valueOf(result));
				}
			}
		});
		div.setFont(new Font("Tahoma", Font.BOLD, 11));
		div.setBounds(340, 112, 72, 39);
		contentPane.add(div);

	}

}
