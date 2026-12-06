package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.DefaultComboBoxModel;

public class ejercicio01 implements ActionListener {

	private JFrame frmMochila;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JComboBox comboBox;
	private JTextField textField;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JTextArea textArea;
	private JScrollPane scrollPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ejercicio01 window = new ejercicio01();
					window.frmMochila.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public ejercicio01() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmMochila = new JFrame();
		frmMochila.setTitle("Mochila");
		frmMochila.setBounds(100, 100, 450, 300);
		frmMochila.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmMochila.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Modelo");
		lblNewLabel.setBounds(10, 10, 44, 12);
		frmMochila.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 46, 71, 16);
		frmMochila.getContentPane().add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Sherman ", "Faguo ", "Aldo ", "Suburban"}));
		comboBox.setBounds(91, 6, 96, 16);
		frmMochila.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(91, 45, 96, 18);
		frmMochila.getContentPane().add(textField);
		textField.setColumns(10);
		
		btnNewButton = new JButton("Ejecutar");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(319, 6, 84, 20);
		frmMochila.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Limpiar");
		btnNewButton_1.addActionListener(this);
		btnNewButton_1.setBounds(319, 44, 84, 20);
		frmMochila.getContentPane().add(btnNewButton_1);
		
		textArea = new JTextArea();
		textArea.setBounds(10, 67, 416, 166);
		frmMochila.getContentPane().add(textArea);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 67, 416, 166);
		frmMochila.getContentPane().add(scrollPane);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnNewButton_1) {
			do_btnNewButton_1_actionPerformed(e);
		}
		if (e.getSource() == btnNewButton) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	protected static void do_btnNewButton_actionPerformed(ActionEvent e) {
	}
	protected static void do_btnNewButton_1_actionPerformed(ActionEvent e) {
	}
}
