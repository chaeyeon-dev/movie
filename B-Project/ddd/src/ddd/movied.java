package Pro;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import javax.swing.JPanel;

public class movie {

	private JFrame frmLogin;
	private JTextField textField;
	private JTextField txtDd;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					movie window = new movie();
					window.frmLogin.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public movie() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmLogin = new JFrame();
		frmLogin.setTitle("Login");
		frmLogin.setBounds(100, 100, 450, 300);
		frmLogin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmLogin.getContentPane().setLayout(null);
		
		textField = new JTextField();
		textField.setBounds(36, 72, 219, 32);
		frmLogin.getContentPane().add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton = new JButton("로그인");
		btnNewButton.setBounds(282, 72, 123, 94);
		frmLogin.getContentPane().add(btnNewButton);
		
		txtDd = new JTextField();
		txtDd.setColumns(10);
		txtDd.setBounds(36, 134, 219, 32);
		frmLogin.getContentPane().add(txtDd);
		
		JLabel lblNewLabel = new JLabel("비밀번호 찾기");
		lblNewLabel.setFont(new Font("굴림", Font.PLAIN, 15));
		lblNewLabel.setBounds(54, 206, 118, 32);
		frmLogin.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("|");
		lblNewLabel_1.setFont(new Font("굴림", Font.PLAIN, 15));
		lblNewLabel_1.setBounds(162, 210, 50, 25);
		frmLogin.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("아이디 찾기");
		lblNewLabel_2.setFont(new Font("굴림", Font.PLAIN, 15));
		lblNewLabel_2.setBounds(184, 206, 77, 32);
		frmLogin.getContentPane().add(lblNewLabel_2);
		
		JLabel lblNewLabel_1_1 = new JLabel("|");
		lblNewLabel_1_1.setFont(new Font("굴림", Font.PLAIN, 15));
		lblNewLabel_1_1.setBounds(282, 210, 50, 25);
		frmLogin.getContentPane().add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_2_1 = new JLabel("회원가입");
		lblNewLabel_2_1.setFont(new Font("굴림", Font.PLAIN, 15));
		lblNewLabel_2_1.setBounds(313, 206, 95, 32);
		frmLogin.getContentPane().add(lblNewLabel_2_1);
		
		JLabel img = new JLabel("");
		img.setFont(new Font("굴림", Font.PLAIN, 5));
		img.setIcon(new ImageIcon("C:\\Users\\USER\\Downloads\\free-icon-cinema-2809529.png"));
		img.setBounds(162, 10, 77, 62);
		frmLogin.getContentPane().add(img);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 436, 263);
		frmLogin.getContentPane().add(panel);
	}
}
