package inverseoff;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class InverseOfflineApp extends JFrame {

    // Stored signup data
    String savedName = "";
    String savedEmail = "";
    String savedPassword = "";

    CardLayout card = new CardLayout();
    JPanel mainPanel = new JPanel(card);

    JLabel likeCountLabel = new JLabel("Likes: 0");
    int likeCount = 0;

    public InverseOfflineApp() {
        setTitle("Inverse Offline");
        setSize(420, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        mainPanel.add(signupPage(), "signup");
        mainPanel.add(loginPage(), "login");
        mainPanel.add(homePage(), "home");
        mainPanel.add(friendsPage(), "friends");
        mainPanel.add(messengerPage(), "messenger");

        add(mainPanel);
        card.show(mainPanel, "signup");
        setVisible(true);
    }

    // ---------------- SIGNUP PAGE ----------------
    JPanel signupPage() {
        JPanel p = new JPanel(null);
        p.setBackground(Color.WHITE);

        JLabel title = new JLabel("Welcome to Inverse Offline");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(80, 30, 300, 30);

        JLabel sub = new JLabel("First Create an account");
        sub.setBounds(120, 70, 200, 20);

        JTextField name = new JTextField();
        JTextField email = new JTextField();
        JPasswordField pass = new JPasswordField();

        JLabel nameErr = errorLabel();
        JLabel emailErr = errorLabel();
        JLabel passErr1 = errorLabel();
        JLabel passErr2 = errorLabel();

        JButton signup = new JButton("Signup");
        signup.setEnabled(false);

        addField(p, "NAME", name, 120);
        nameErr.setBounds(60, 170, 300, 15);

        addField(p, "EMAIL", email, 190);
        emailErr.setBounds(60, 240, 300, 15);

        addField(p, "PASSWORD", pass, 260);
        passErr1.setBounds(60, 310, 300, 15);
        passErr2.setBounds(60, 325, 300, 15);

        signup.setBounds(140, 360, 120, 35);

        KeyAdapter validator = new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                boolean ok = true;

                // Name
                if (!name.getText().matches("[a-zA-Z ]+")) {
                    nameErr.setText("• Invalid name");
                    ok = false;
                } else nameErr.setText("");

                // Email
                if (!email.getText().matches("[a-z0-9]+@gmail\\.com")) {
                    emailErr.setText("• Invalid email");
                    ok = false;
                } else emailErr.setText("");

                // Password
                String pw = new String(pass.getPassword());
                passErr1.setText("");
                passErr2.setText("");

                if (!pw.matches(".*[A-Za-z].*")) {
                    passErr1.setText("• Password must contain Character");
                    ok = false;
                }
                if (!pw.matches(".*[0-9].*")) {
                    passErr2.setText("• Password must contain Number");
                    ok = false;
                }

                signup.setEnabled(ok);
            }
        };

        name.addKeyListener(validator);
        email.addKeyListener(validator);
        pass.addKeyListener(validator);

        signup.addActionListener(e -> {
            savedName = name.getText();
            savedEmail = email.getText();
            savedPassword = new String(pass.getPassword());

            JOptionPane.showMessageDialog(this, "Signup Successful");
            card.show(mainPanel, "login");
        });

        p.add(title); p.add(sub);
        p.add(nameErr); p.add(emailErr); p.add(passErr1); p.add(passErr2);
        p.add(signup);
        return p;
    }

    // ---------------- LOGIN PAGE ----------------
    JPanel loginPage() {
        JPanel p = new JPanel(null);
        p.setBackground(Color.WHITE);

        JLabel t = new JLabel("Login");
        t.setFont(new Font("Arial", Font.BOLD, 18));
        t.setBounds(180, 40, 100, 30);

        JTextField email = new JTextField();
        JPasswordField pass = new JPasswordField();
        JLabel err = errorLabel();

        addField(p, "EMAIL", email, 120);
        addField(p, "PASSWORD", pass, 190);
        err.setBounds(60, 240, 300, 20);

        JButton login = new JButton("Login");
        login.setBounds(150, 280, 100, 35);

        login.addActionListener(e -> {
            if (!email.getText().equals(savedEmail) ||
                !new String(pass.getPassword()).equals(savedPassword)) {
                err.setText("• Incorrect email or password");
            } else {
                JOptionPane.showMessageDialog(this, "Login Successful");
                card.show(mainPanel, "home");
            }
        });

        p.add(t); p.add(err); p.add(login);
        return p;
    }

    // ---------------- HOME PAGE ----------------
    
    // ---------------- HOME PAGE (MERGED & FIXED) ----------------
// ---------------- HOME PAGE (COMMENTS SHOW ENABLED) ----------------
JPanel homePage() {
    JPanel p = new JPanel(null);
    p.setBackground(Color.WHITE);

    // Header
    JLabel top = new JLabel("Inverse Offline");
    top.setFont(new Font("Arial", Font.BOLD, 18));
    top.setBounds(20, 10, 250, 30);
    p.add(top);

    JButton home = new JButton("Home");
    JButton friend = new JButton("Friends");
    JButton msg = new JButton("Messenger");

    home.setBounds(20, 50, 100, 30);
    friend.setBounds(140, 50, 100, 30);
    msg.setBounds(260, 50, 120, 30);

    p.add(home); p.add(friend); p.add(msg);

    home.addActionListener(e ->
        JOptionPane.showMessageDialog(this, "Loading...")
    );
    friend.addActionListener(e ->
        card.show(mainPanel, "friends")
    );
    msg.addActionListener(e ->
        card.show(mainPanel, "messenger")
    );

    // Post box
    JTextField postField = new JTextField();
    postField.setBounds(20, 100, 260, 35);
    JButton postBtn = new JButton("Post");
    postBtn.setBounds(290, 100, 80, 35);

    p.add(postField);
    p.add(postBtn);

    // Feed
    JLabel profileName = new JLabel("Mr. Mozdaher Abdul Quader");
    profileName.setFont(new Font("Arial", Font.BOLD, 14));
    profileName.setBounds(20, 150, 300, 25);
    p.add(profileName);

    JLabel postLabel = new JLabel("Nice picture");
    postLabel.setBounds(20, 180, 350, 25);
    p.add(postLabel);

    JButton like = new JButton("Like");
    JButton commentBtn = new JButton("Comment");
    JButton share = new JButton("Share");

    like.setBounds(20, 215, 80, 30);
    commentBtn.setBounds(120, 215, 100, 30);
    share.setBounds(240, 215, 80, 30);

    p.add(like);
    p.add(commentBtn);
    p.add(share);

    likeCountLabel.setBounds(20, 250, 150, 20);
    p.add(likeCountLabel);

    // Comment display area
    JTextArea commentArea = new JTextArea();
    commentArea.setEditable(false);
    commentArea.setLineWrap(true);
    commentArea.setWrapStyleWord(true);

    JScrollPane commentScroll = new JScrollPane(commentArea);
    commentScroll.setBounds(20, 280, 360, 120);
    p.add(commentScroll);

    // Actions
    like.addActionListener(e -> {
        likeCount++;
        likeCountLabel.setText("Likes: " + likeCount);
        JOptionPane.showMessageDialog(this, "Liked");
    });

    commentBtn.addActionListener(e -> {
        String c = JOptionPane.showInputDialog("Write comment");
        if (c != null && !c.isEmpty()) {
            commentArea.append("• " + c + "\n");
        }
    });

    postBtn.addActionListener(e -> {
        if (!postField.getText().isEmpty()) {
            postLabel.setText(postField.getText());
            commentArea.setText(""); // new post → clear comments
            JOptionPane.showMessageDialog(this, "Posted");
        }
    });

    return p;
}



    // ---------------- FRIENDS PAGE ----------------
    JPanel friendsPage() {
        JPanel p = new JPanel(null);
        p.setBackground(Color.WHITE);

        JLabel t = new JLabel("Friends");
        t.setFont(new Font("Arial", Font.BOLD, 18));
        t.setBounds(160, 30, 200, 30);

        String[] names = {"Arnob", "Adib", "Pritom", "Dipon", "Hati"};
        int y = 90;

        for (String n : names) {
            JLabel name = new JLabel(n);
            JButton follow = new JButton("Follow");

            name.setBounds(80, y, 150, 30);
            follow.setBounds(240, y, 80, 30);

            follow.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Followed " + n)
            );

            p.add(name);
            p.add(follow);
            y += 50;
        }

        JButton back = new JButton("Back");
        back.setBounds(20, 20, 70, 30);
        back.addActionListener(e -> card.show(mainPanel, "home"));

        p.add(t); p.add(back);
        return p;
    }

    // ---------------- MESSENGER PAGE ----------------
    // ---------------- MESSENGER PAGE (SMS ENABLED) ----------------
JPanel messengerPage() {
    JPanel p = new JPanel(null);
    p.setBackground(Color.WHITE);

    JLabel title = new JLabel("Messenger");
    title.setFont(new Font("Arial", Font.BOLD, 18));
    title.setBounds(150, 10, 200, 30);
    p.add(title);

    JTextField search = new JTextField("Search...");
    search.setBounds(20, 50, 260, 30);
    p.add(search);

    JButton back = new JButton("Back");
    back.setBounds(290, 50, 80, 30);
    back.addActionListener(e -> card.show(mainPanel, "home"));
    p.add(back);

    String[] names = {"Arnob", "Adib", "Pritom", "Dipon"};
    int y = 110;

    for (String n : names) {
        JButton profileBtn = new JButton(n);
        profileBtn.setBounds(40, y, 200, 35);

        JButton chatBtn = new JButton("Chat");
        chatBtn.setBounds(250, y, 80, 35);

        // Same action for both
        ActionListener openChat = e -> {
            JTextField msgField = new JTextField();
            Object[] content = {
                "Message to " + n + ":", msgField
            };

            int option = JOptionPane.showConfirmDialog(
                this,
                content,
                "Chat",
                JOptionPane.OK_CANCEL_OPTION
            );

            if (option == JOptionPane.OK_OPTION && !msgField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sent");
            }
        };

        profileBtn.addActionListener(openChat);
        chatBtn.addActionListener(openChat);

        p.add(profileBtn);
        p.add(chatBtn);

        y += 60;
    }

    return p;
}


    // ---------------- HELPERS ----------------
    JLabel errorLabel() {
        JLabel l = new JLabel();
        l.setForeground(Color.RED);
        return l;
    }

    void addField(JPanel p, String label, JComponent f, int y) {
        JLabel l = new JLabel(label);
        l.setBounds(60, y, 200, 20);
        f.setBounds(60, y + 25, 280, 30);
        p.add(l);
        p.add(f);
    }

    JButton iconBtn(String text, int x) {
        JButton b = new JButton(text);
        b.setBounds(x, 50, 90, 30);
        return b;
    }

    public static void main(String[] args) {
        new InverseOfflineApp();
    }
}