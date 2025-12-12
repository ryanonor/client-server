import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import com.formdev.flatlaf.themes.FlatMacLightLaf;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.util.Objects;


class gui extends JPanel {
    private static ImageIcon eyecross;
    private static ImageIcon eye;
    private static ImageIcon circle;

    //gui fields
    private static JTextField usernameField = new JTextField("username");
    private static JLabel gifLabel = new JLabel(new ImageIcon("img/circle.gif"));
    private static JPasswordField passwordField = new JPasswordField("password");
    private static JCheckBox credCheckBox = new JCheckBox("save login");
    private static JButton submitButton = new JButton("login");
    private static JCheckBox passwordHideCheckbox = new JCheckBox();
    private static JToggleButton uiColorToggle = new JToggleButton();
    private static JFrame frame = new JFrame();


    public static void main(String[] args) throws UnsupportedLookAndFeelException, IOException {
        buildUi();
        frame.setSize(275, 300);

        passwordField.setEchoChar((char) 0);

        uiColorToggle.setIcon(eyecross);

        frame.add(gifLabel);


        assert gifLabel.getIcon() != null;

        frame.add(uiColorToggle);
        frame.add(passwordHideCheckbox);
        frame.add(usernameField);
        frame.add(passwordField);
        frame.add(credCheckBox);
        frame.add(submitButton);

        //setup bounds
        gifLabel.setBounds(frame.getWidth() / 4 + 45, frame.getHeight() / 2 + 30, 50, 50);
        uiColorToggle.setBounds(frame.getWidth() / 2 + 70, frame.getHeight() / 2 + 60, 50, 50);
        usernameField.setBounds(frame.getWidth() / 4, frame.getHeight() / 2 - 110, frame.getWidth() / 2, 30);
        passwordField.setBounds(frame.getWidth() / 4, frame.getHeight() / 2 - 70, frame.getWidth() / 2, 30);
        passwordHideCheckbox.setBounds(frame.getWidth() / 4 + 110, frame.getHeight() / 2 - 70, 30, 30);
        credCheckBox.setBounds(frame.getWidth() / 4, frame.getHeight() / 2 - 30, 100, 25);
        submitButton.setBounds(frame.getWidth() / 4, frame.getHeight() / 2, frame.getWidth() / 2, 20);


        uiColorToggle.setBackground(new Color(30, 30, 30));
        uiColorToggle.setBorderPainted(false);
        gifLabel.setVisible(true);

        submitButton.setFocusable(false);
        credCheckBox.setFocusable(false);
        setupListeners();

        frame.setLayout(null);
        passwordHideCheckbox.setSelected(true);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        SwingUtilities.updateComponentTreeUI(frame);
        frame.setVisible(true);
    }

    private static void buildUi() throws UnsupportedLookAndFeelException, IOException {
        FlatLightLaf.setup();
        UIManager.setLookAndFeel(new FlatMacDarkLaf());
        eyecross = new ImageIcon(ImageIO.read(Objects.requireNonNull(gui.class.getResource("img/eyecross.png"))));
        eye = new ImageIcon(ImageIO.read(Objects.requireNonNull(gui.class.getResource("img/eye.png"))));
    }


    public static void setupListeners() {
        submitButton.addActionListener(e -> {
            try {
                DatagramSocket serverSocket = new DatagramSocket();
            } catch (SocketException ex) {
                throw new RuntimeException(ex);
            }
        });
        usernameField.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (!usernameField.getText().contains("username"))
                    return;
                usernameField.setText("");
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (!usernameField.getText().contains("username") || usernameField.getText().isEmpty() || usernameField.getText().equals(" "))
                    return;
                else usernameField.setText("username");
            }
        });

        passwordField.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (!passwordField.getText().contains("password"))
                    return;
                passwordField.setText("");
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (!passwordField.getText().contains("password"))
                    return;
                else {
                    passwordField.setText("password");
                }
            }
        });

        //for hiding the password with *'s
        passwordHideCheckbox.addActionListener(e -> {
            if (passwordHideCheckbox.isSelected()) {
                passwordField.setEchoChar('*');
            } else {
                passwordField.setEchoChar((char) 0);
            }
        });

        uiColorToggle.addActionListener(e -> {
            if (uiColorToggle.isSelected()) {
                try {
                    UIManager.setLookAndFeel(new FlatMacLightLaf());
                } catch (UnsupportedLookAndFeelException ex) {
                    throw new RuntimeException(ex);
                }
                uiColorToggle.setIcon(eye);
                uiColorToggle.setBackground(Color.WHITE);
                SwingUtilities.updateComponentTreeUI(frame);
            } else {
                try {
                    UIManager.setLookAndFeel(new FlatMacDarkLaf());
                } catch (UnsupportedLookAndFeelException ex) {
                    throw new RuntimeException(ex);
                }
                uiColorToggle.setIcon(eyecross);
                uiColorToggle.setBackground(new Color(30, 30, 30));
                SwingUtilities.updateComponentTreeUI(frame);
            }
        });

    }


}