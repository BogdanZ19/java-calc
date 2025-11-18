package calc;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import net.objecthunter.exp4j.ValidationResult;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JTextArea;
import java.awt.SystemColor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat;
import javax.swing.JTextField;
import java.awt.Color;

public class Main extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	String getButtonName(ActionEvent e) {
		return ((JButton) e.getSource()).getText();
	}

	Boolean isOp(String str) {
		String opList = "+-*/";

		if (opList.contains(str)) {
			return true;
		}
		return false;
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main frame = new Main();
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
	public Main() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 480, 653);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.controlDkShadow);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JButton btn0 = new JButton("0");
		btn0.setForeground(SystemColor.text);
		btn0.setBackground(SystemColor.textInactiveText);
		btn0.setFont(new Font("Dialog", Font.BOLD, 17));
		btn0.setBounds(22, 435, 120, 65);
		contentPane.add(btn0);

		JButton btn1 = new JButton("1");
		btn1.setForeground(SystemColor.text);
		btn1.setBackground(SystemColor.textInactiveText);
		btn1.setFont(new Font("Dialog", Font.BOLD, 17));
		btn1.setBounds(22, 371, 120, 65);
		contentPane.add(btn1);

		JButton btn2 = new JButton("2");
		btn2.setForeground(SystemColor.text);
		btn2.setBackground(SystemColor.textInactiveText);
		btn2.setFont(new Font("Dialog", Font.BOLD, 17));
		btn2.setBounds(141, 371, 120, 65);
		contentPane.add(btn2);

		JButton btn3 = new JButton("3");
		btn3.setForeground(SystemColor.text);
		btn3.setBackground(SystemColor.textInactiveText);
		btn3.setFont(new Font("Dialog", Font.BOLD, 17));
		btn3.setBounds(260, 371, 120, 65);
		contentPane.add(btn3);

		JButton btn4 = new JButton("4");
		btn4.setForeground(SystemColor.text);
		btn4.setBackground(SystemColor.textInactiveText);
		btn4.setFont(new Font("Dialog", Font.BOLD, 17));
		btn4.setBounds(22, 308, 120, 65);
		contentPane.add(btn4);

		JButton btn5 = new JButton("5");
		btn5.setForeground(SystemColor.text);
		btn5.setBackground(SystemColor.textInactiveText);
		btn5.setFont(new Font("Dialog", Font.BOLD, 17));
		btn5.setBounds(141, 308, 120, 65);
		contentPane.add(btn5);

		JButton btn6 = new JButton("6");
		btn6.setForeground(SystemColor.text);
		btn6.setBackground(SystemColor.textInactiveText);
		btn6.setFont(new Font("Dialog", Font.BOLD, 17));
		btn6.setBounds(260, 308, 120, 65);
		contentPane.add(btn6);

		JButton btn7 = new JButton("7");
		btn7.setForeground(SystemColor.text);
		btn7.setBackground(SystemColor.textInactiveText);
		btn7.setFont(new Font("Dialog", Font.BOLD, 17));
		btn7.setBounds(22, 244, 120, 65);
		contentPane.add(btn7);

		JButton btn8 = new JButton("8");
		btn8.setForeground(SystemColor.text);
		btn8.setBackground(SystemColor.textInactiveText);
		btn8.setFont(new Font("Dialog", Font.BOLD, 17));
		btn8.setBounds(141, 244, 120, 65);
		contentPane.add(btn8);

		JButton btn9 = new JButton("9");
		btn9.setForeground(SystemColor.text);
		btn9.setBackground(SystemColor.textInactiveText);
		btn9.setFont(new Font("Dialog", Font.BOLD, 17));
		btn9.setBounds(260, 244, 120, 65);
		contentPane.add(btn9);

		JButton btnDot = new JButton(".");
		btnDot.setForeground(SystemColor.text);
		btnDot.setBackground(SystemColor.textInactiveText);
		btnDot.setFont(new Font("Dialog", Font.BOLD, 17));
		btnDot.setBounds(141, 435, 120, 65);
		contentPane.add(btnDot);

		JButton btnEq = new JButton("=");
		btnEq.setForeground(SystemColor.text);
		btnEq.setBackground(SystemColor.textInactiveText);
		btnEq.setFont(new Font("Dialog", Font.BOLD, 17));
		btnEq.setBounds(260, 435, 120, 65);
		contentPane.add(btnEq);

		JButton btnDiv = new JButton("/");
		btnDiv.setForeground(SystemColor.text);
		btnDiv.setBackground(SystemColor.controlShadow);
		btnDiv.setFont(new Font("Dialog", Font.BOLD, 17));
		btnDiv.setBounds(377, 244, 80, 65);
		contentPane.add(btnDiv);

		JButton btnMlt = new JButton("*");
		btnMlt.setForeground(SystemColor.text);
		btnMlt.setBackground(SystemColor.controlShadow);
		btnMlt.setFont(new Font("Dialog", Font.BOLD, 17));
		btnMlt.setBounds(377, 308, 80, 65);
		contentPane.add(btnMlt);

		JButton btnSub = new JButton("-");
		btnSub.setForeground(SystemColor.text);
		btnSub.setBackground(SystemColor.controlShadow);
		btnSub.setFont(new Font("Dialog", Font.BOLD, 17));
		btnSub.setBounds(377, 371, 80, 65);
		contentPane.add(btnSub);

		JButton btnAdd = new JButton("+");
		btnAdd.setForeground(SystemColor.text);
		btnAdd.setBackground(SystemColor.controlShadow);
		btnAdd.setFont(new Font("Dialog", Font.BOLD, 17));
		btnAdd.setBounds(377, 435, 80, 65);
		contentPane.add(btnAdd);

		JButton btnClear = new JButton("Clear");
		btnClear.setForeground(SystemColor.text);
		btnClear.setFont(new Font("Dialog", Font.BOLD, 17));
		btnClear.setBackground(SystemColor.controlShadow);
		btnClear.setBounds(260, 497, 197, 65);
		contentPane.add(btnClear);

		JButton btnOpenParenth = new JButton("(");
		btnOpenParenth.setForeground(SystemColor.text);
		btnOpenParenth.setFont(new Font("Dialog", Font.BOLD, 17));
		btnOpenParenth.setBackground(SystemColor.textInactiveText);
		btnOpenParenth.setBounds(22, 497, 120, 65);
		contentPane.add(btnOpenParenth);

		JButton btnCloseParenth = new JButton(")");
		btnCloseParenth.setForeground(SystemColor.text);
		btnCloseParenth.setFont(new Font("Dialog", Font.BOLD, 17));
		btnCloseParenth.setBackground(SystemColor.textInactiveText);
		btnCloseParenth.setBounds(141, 497, 120, 65);
		contentPane.add(btnCloseParenth);

		// Box afisare
		JTextArea textArea = new JTextArea();
		textArea.setForeground(SystemColor.text);
		textArea.setFont(new Font("Dialog", Font.BOLD, 17));
		textArea.setBackground(SystemColor.controlShadow);
		textArea.setBounds(94, 90, 279, 88);
		textArea.setMargin(new Insets(10, 20, 10, 10));

		JPanel wrapper = new JPanel(new GridBagLayout());
		wrapper.setBackground(SystemColor.controlShadow);

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.anchor = GridBagConstraints.WEST; // aliniaza la stanga
		gbc.weightx = 1.0;

		wrapper.add(textArea, gbc);
		wrapper.setBounds(94, 90, 279, 88);
		contentPane.add(wrapper);

		// Box afisare erori
		JTextArea errorMessageBox = new JTextArea();
		errorMessageBox.setFont(new Font("Dialog", Font.PLAIN, 15));
		errorMessageBox.setLineWrap(true); // setez lineWrap
		errorMessageBox.setWrapStyleWord(true); // mut lineWrap pe wordWrap
		errorMessageBox.setForeground(new Color(255, 0, 0));
		errorMessageBox.setBackground(SystemColor.controlDkShadow);
		errorMessageBox.setBounds(94, 177, 279, 65);
		contentPane.add(errorMessageBox);

		ActionListener myAction = e -> {
			String btn = getButtonName(e);
			String ints = "1234567890";
			try {
				Exception pressClear = new Exception("Press \"Clear\" before entering new expression");
				String textAreaContent = textArea.getText();
				if (btn.equals("=")) {
					if (textAreaContent.contains("=")) { // caz: apas egal cand este deja un rezultat afisat -> trebuie
															// sa apas clear
						throw pressClear;
					}
					// Calcul expresie
					Expression exp = new ExpressionBuilder(textAreaContent).build();

					ValidationResult expValidity = exp.validate();

					if (!expValidity.isValid()) {
						throw new IllegalArgumentException("Invalid expression: " + expValidity.getErrors());
					}

					double result = exp.evaluate();
					DecimalFormat df = new DecimalFormat("#.##########"); // pentru a omite . cand dupa el urmeaza 0
																			// (ex: 8.00)

					textArea.append(" = " + df.format(result));

				} else if (btn == "Clear") { // functionalitate buton clear
					textArea.setText("");
					errorMessageBox.setText("");

				} else if (ints.contains(btn) && textAreaContent.contains("=")) {
					errorMessageBox.setText(""); // daca afisez un rezultat dar apas o cifra ->
					textArea.setText(btn); // clear iar dupa, cifra apasata = prima cifra din noul calcul
				} else {
					if (textAreaContent.contains("=")) {
						throw pressClear;
					}
					textArea.append(btn); // functionalitate basic de adaugare a butonului apasat in textArea
				}
			} catch (Exception exception) {
				errorMessageBox.setText("Error: " + exception.getMessage());

			}
		};

		btn0.addActionListener(myAction);
		btn1.addActionListener(myAction);
		btn2.addActionListener(myAction);
		btn3.addActionListener(myAction);
		btn4.addActionListener(myAction);
		btn5.addActionListener(myAction);
		btn6.addActionListener(myAction);
		btn7.addActionListener(myAction);
		btn8.addActionListener(myAction);
		btn9.addActionListener(myAction);
		btnClear.addActionListener(myAction);
		btnAdd.addActionListener(myAction);
		btnSub.addActionListener(myAction);
		btnDiv.addActionListener(myAction);
		btnMlt.addActionListener(myAction);
		btnDot.addActionListener(myAction);
		btnEq.addActionListener(myAction);
		btnOpenParenth.addActionListener(myAction);
		btnCloseParenth.addActionListener(myAction);
	}
}
