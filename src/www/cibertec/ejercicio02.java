package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;

public class ejercicio02 {

	private JFrame frmLibreria;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JTextField textField;
	private JComboBox comboBox;
	private JScrollPane scrollPane;
	private JTextArea textArea;
	private JButton btnNewButton;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ejercicio02 window = new ejercicio02();
					window.frmLibreria.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public ejercicio02() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmLibreria = new JFrame();
		frmLibreria.setTitle("LIBRERIA");
		frmLibreria.setBounds(100, 100, 555, 359);
		frmLibreria.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmLibreria.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Marca");
		lblNewLabel.setBounds(10, 10, 64, 12);
		frmLibreria.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 35, 64, 15);
		frmLibreria.getContentPane().add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setBounds(84, 32, 96, 18);
		frmLibreria.getContentPane().add(textField);
		textField.setColumns(10);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Standford", "Alpha", "Justus", "Loro."}));
		comboBox.setBounds(86, 6, 94, 20);
		frmLibreria.getContentPane().add(comboBox);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 92, 416, 161);
		frmLibreria.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		btnNewButton = new JButton("Procesar");
		btnNewButton.setBounds(342, 10, 84, 20);
		frmLibreria.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Borrar");
		btnNewButton_1.setBounds(342, 32, 84, 20);
		frmLibreria.getContentPane().add(btnNewButton_1);
	}
}
