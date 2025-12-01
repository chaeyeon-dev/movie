package hw_4;

import java.awt.EventQueue;
import java.awt.Color;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.UIManager;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class Ls06 {

    private JFrame frame;
    private JTextField textFieldID;
    private JPasswordField passwordField;
    private JPasswordField passwordFieldConfirm;
    private JTextField textFieldName;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Ls06 window = new Ls06();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public Ls06() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.setTitle("로그인");
        frame.setBounds(100, 100, 450, 300);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JPanel startPage = new JPanel();
        startPage.setBounds(0, 0, 436, 263);
        frame.getContentPane().add(startPage);
        startPage.setLayout(null);

        JButton btnNext = new JButton("로그인");
        btnNext.setBounds(312, 71, 112, 97);
        startPage.add(btnNext);

        textFieldID = new JTextField("아이디 입력");
        textFieldID.setForeground(Color.GRAY);
        textFieldID.setBounds(88, 83, 198, 28);
        startPage.add(textFieldID);
        textFieldID.setColumns(10);

        JPasswordField textFieldPassword = new JPasswordField("비밀번호 입력");
        textFieldPassword.setForeground(Color.GRAY);
        textFieldPassword.setBounds(88, 140, 198, 28);
        startPage.add(textFieldPassword);

        JButton btnNewButton = new JButton("비밀번호 찾기");
        btnNewButton.setBackground(new Color(240, 240, 240));
        btnNewButton.setBounds(33, 210, 126, 23);
        startPage.add(btnNewButton);

        JButton btnNewButton_1 = new JButton("회원가입");
        btnNewButton_1.setBackground(UIManager.getColor("Button.background"));
        btnNewButton_1.setBounds(171, 210, 126, 23);
        startPage.add(btnNewButton_1);

        JLabel lblpw = new JLabel("password");
        lblpw.setBounds(12, 146, 72, 15);
        startPage.add(lblpw);

        JLabel lbid = new JLabel("ID");
        lbid.setBounds(52, 89, 72, 15);
        startPage.add(lbid);

        JPanel signUpPage = new JPanel();
        signUpPage.setBounds(0, 0, 436, 263);
        frame.getContentPane().add(signUpPage);
        signUpPage.setLayout(null);

        JButton btnBackToStart = new JButton("뒤로가기");
        btnBackToStart.setBounds(116, 232, 173, 21);
        signUpPage.add(btnBackToStart);

        JLabel lblName = new JLabel("이름");
        lblName.setBounds(55, 36, 50, 15);
        signUpPage.add(lblName);

        textFieldName = new JTextField("이름(닉네임)");
        textFieldName.setForeground(Color.GRAY);
        textFieldName.setBounds(129, 33, 96, 21);
        signUpPage.add(textFieldName);
        textFieldName.setColumns(10);

        JTextField textFieldUserID = new JTextField("아이디 입력");
        textFieldUserID.setForeground(Color.GRAY);
        textFieldUserID.setBounds(129, 79, 96, 21);
        signUpPage.add(textFieldUserID);
        textFieldUserID.setColumns(10);

        JPasswordField textFieldUserPassword = new JPasswordField("비밀번호 입력");
        textFieldUserPassword.setForeground(Color.GRAY);
        textFieldUserPassword.setBounds(129, 128, 96, 21);
        signUpPage.add(textFieldUserPassword);

        JPasswordField textFieldUserPasswordConfirm = new JPasswordField("비밀번호 확인");
        textFieldUserPasswordConfirm.setForeground(Color.GRAY);
        textFieldUserPasswordConfirm.setBounds(129, 159, 96, 21);
        signUpPage.add(textFieldUserPasswordConfirm);

        signUpPage.setVisible(false);

        JPanel endPage = new JPanel();
        endPage.setBounds(0, 0, 436, 263);
        frame.getContentPane().add(endPage);
        endPage.setLayout(null);

        JButton btnBefore = new JButton("GO TO LAST");
        btnBefore.setBounds(232, 47, 173, 170);
        endPage.add(btnBefore);

        endPage.setVisible(false);

        // Action listener for "로그인" button to switch to endPage
        btnNext.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setTitle("로그인 성공");  // Update title when switching to endPage
                startPage.setVisible(false);
                endPage.setVisible(true);
            }
        });

        // Action listener for "회원가입" button to switch to signUpPage
        btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setTitle("회원가입");  // Update title when switching to signUpPage
                startPage.setVisible(false);
                signUpPage.setVisible(true);
            }
        });

        // Action listener for "GO TO LAST" button to switch back to startPage
        btnBefore.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setTitle("로그인");  // Update title when switching back to startPage
                endPage.setVisible(false);
                startPage.setVisible(true);
            }
        });

        // Action listener for "뒤로가기" button to switch back to startPage
        btnBackToStart.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "회원가입을 축하드립니다.");
                frame.setTitle("로그인");  // Update title when switching back to startPage
                signUpPage.setVisible(false);
                startPage.setVisible(true);
            }
        });

        // Adding placeholder logic
        addPlaceholder(textFieldID, "아이디 입력");
        addPlaceholder(textFieldPassword, "비밀번호 입력");
        addPlaceholder(textFieldUserID, "아이디 입력");
        addPlaceholder(textFieldUserPassword, "비밀번호 입력");
        addPlaceholder(textFieldUserPasswordConfirm, "비밀번호 확인");
        addPlaceholder(textFieldName, "이름(닉네임)");
    }

    private void addPlaceholder(JTextField textField, String placeholder) {
        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (textField.getText().equals(placeholder)) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (textField.getText().isEmpty()) {
                    textField.setText(placeholder);
                    textField.setForeground(Color.GRAY);
                }
            }
        });
    }

    private void addPlaceholder(JPasswordField passwordField, String placeholder) {
        passwordField.setEchoChar((char) 0);
        passwordField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                String password = new String(passwordField.getPassword());
                if (password.equals(placeholder)) {
                    passwordField.setText("");
                    passwordField.setForeground(Color.BLACK);
                    passwordField.setEchoChar('●');
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                String password = new String(passwordField.getPassword());
                if (password.isEmpty()) {
                    passwordField.setText(placeholder);
                    passwordField.setForeground(Color.GRAY);
                    passwordField.setEchoChar((char) 0);
                }
            }
        });
    }
}
