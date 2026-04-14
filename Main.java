import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Random;

public class Main {

    static ArrayList<String> moods = new ArrayList<>();
    static double angle = 0;

    public static void main(String[] args) {

        // default moods
        moods.add("Happy 😊");
        moods.add("Sad 😢");
        moods.add("Chill 🎧");
        moods.add("Angry 😡");
        moods.add("Excited ✨");

        // ================= MAIN SCREEN =================
        JFrame frame = new JFrame("Mood Music Player");
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel bg = new JLabel(new ImageIcon("C:\\Users\\HP\\MoodMusicApp\\bg.png.jpeg"));
        bg.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);

        JLabel title = new JLabel("Mood Music 🎀");
        title.setFont(new Font("Serif", Font.BOLD, 45));
        title.setForeground(Color.WHITE);

        JButton login = new JButton("Login 💖");
        JButton signup = new JButton("Signup 💖");

        login.setPreferredSize(new Dimension(250, 60));
        signup.setPreferredSize(new Dimension(250, 60));

        gbc.gridy = 0;
        bg.add(title, gbc);

        gbc.gridy = 1;
        bg.add(login, gbc);

        gbc.gridy = 2;
        bg.add(signup, gbc);

        frame.setContentPane(bg);
        frame.setVisible(true);

        // ================= LOGIN =================
        login.addActionListener(e -> {

            JFrame loginFrame = new JFrame("Login");
            loginFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            loginFrame.setLayout(new GridLayout(1, 2));

            JPanel left = new JPanel(new GridBagLayout());
            left.setBackground(new Color(245, 235, 240));

            GridBagConstraints g = new GridBagConstraints();
            g.insets = new Insets(15, 100, 15, 15);
            g.gridx = 0;

            JLabel t = new JLabel("Login 💖");
            t.setFont(new Font("Serif", Font.BOLD, 32));

            JTextField user = new JTextField(20);
            JPasswordField pass = new JPasswordField(20);

            JButton btn = new JButton("Login");

            g.gridy = 0; left.add(t, g);
            g.gridy = 1; left.add(new JLabel("Username"), g);
            g.gridy = 2; left.add(user, g);
            g.gridy = 3; left.add(new JLabel("Password"), g);
            g.gridy = 4; left.add(pass, g);
            g.gridy = 5; left.add(btn, g);

            JPanel right = new JPanel();
            ImageIcon icon = new ImageIcon("C:\\Users\\HP\\MoodMusicApp\\cat.png.jpeg");
            Image img = icon.getImage().getScaledInstance(500, 600, Image.SCALE_SMOOTH);
            right.add(new JLabel(new ImageIcon(img)));

            loginFrame.add(left);
            loginFrame.add(right);
            loginFrame.setVisible(true);

            btn.addActionListener(ev -> {
                String u = user.getText();
                String p = new String(pass.getPassword());

                boolean found = false;

                try {
                    BufferedReader br = new BufferedReader(new FileReader("users.txt"));
                    String line;
                    while ((line = br.readLine()) != null) {
                        String[] data = line.split(",");
                        if (data[0].equals(u) && data[1].equals(p)) {
                            found = true;
                            break;
                        }
                    }
                    br.close();
                } catch (Exception ex) {}

                if (found) {
                    JOptionPane.showMessageDialog(loginFrame, "Login Success 🎉");
                    openMoodScreen();
                } else {
                    JOptionPane.showMessageDialog(loginFrame, "Invalid ❌");
                }
            });
        });

        // ================= SIGNUP =================
        signup.addActionListener(e -> {

            JFrame signupFrame = new JFrame("Signup");
            signupFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            signupFrame.setLayout(new GridLayout(1, 2));

            JPanel left = new JPanel(new GridBagLayout());
            left.setBackground(new Color(245, 235, 240));

            GridBagConstraints g = new GridBagConstraints();
            g.insets = new Insets(15, 100, 15, 15);
            g.gridx = 0;

            JTextField user = new JTextField(20);
            JPasswordField pass = new JPasswordField(20);

            JButton btn = new JButton("Signup");

            g.gridy = 0; left.add(new JLabel("Signup 💖"), g);
            g.gridy = 1; left.add(new JLabel("Username"), g);
            g.gridy = 2; left.add(user, g);
            g.gridy = 3; left.add(new JLabel("Password"), g);
            g.gridy = 4; left.add(pass, g);
            g.gridy = 5; left.add(btn, g);

            JPanel right = new JPanel();
            ImageIcon icon = new ImageIcon("C:\\Users\\HP\\MoodMusicApp\\record.png.jpeg");
            Image img = icon.getImage().getScaledInstance(500, 600, Image.SCALE_SMOOTH);
            right.add(new JLabel(new ImageIcon(img)));

            signupFrame.add(left);
            signupFrame.add(right);
            signupFrame.setVisible(true);

            btn.addActionListener(ev -> {
                try {
                    FileWriter fw = new FileWriter("users.txt", true);
                    fw.write(user.getText() + "," + new String(pass.getPassword()) + "\n");
                    fw.close();
                    JOptionPane.showMessageDialog(signupFrame, "Signup Done 🎉");
                } catch (Exception ex) {}
            });
        });
    }

    // ================= MOOD SCREEN =================
    public static void openMoodScreen() {

    JFrame frame = new JFrame("Mood");
    frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
    frame.setLayout(new GridLayout(1, 2)); // LEFT + RIGHT

    // 🎯 MOODS (fixed)
    ArrayList<String> moods = new ArrayList<>();
    moods.add("Happy 😊");
    moods.add("Sad 😢");
    moods.add("Chill 🎧");
    moods.add("Angry 😡");
    moods.add("Excited ✨");

    // ================= LEFT SIDE (VINYL) =================
    JPanel left = new JPanel() {

        double angle = 0;

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;

            int size = 500;
            int x = getWidth()/2 - size/2;
            int y = getHeight()/2 - size/2;

            int arc = 360 / moods.size();

            // 🎡 VINYL
            for (int i = 0; i < moods.size(); i++) {
                g2.setColor(Color.BLACK);
                g2.fillArc(x, y, size, size, (int)angle + i * arc, arc);

                g2.setColor(Color.WHITE);
                double theta = Math.toRadians((int)angle + i * arc + arc/2);
                int tx = (int)(x + size/2 + 150 * Math.cos(theta));
                int ty = (int)(y + size/2 + 150 * Math.sin(theta));
                g2.drawString(moods.get(i), tx, ty);
            }

            // center
            g2.setColor(Color.BLACK);
            g2.fillOval(x+200, y+200, 100, 100);

            g2.setColor(new Color(255, 182, 193));
            g2.fillOval(x+225, y+225, 50, 50);

            // 🎵 silver arm (fixed)
            g2.setColor(Color.GRAY);
            g2.fillRect(x+380, y+50, 10, 200);
            g2.fillRect(x+360, y+240, 40, 10);
        }

        void spinWheel() {
            Timer timer = new Timer(20, null);
            final double[] speed = {15};

            timer.addActionListener(e -> {
                angle += speed[0];
                speed[0] *= 0.97;
                repaint();

                if (speed[0] < 0.5) {
                    timer.stop();

                    int arc = 360 / moods.size();
                    int pointerAngle = (int)((360 - (angle % 360)) % 360);
                    int index = pointerAngle / arc;

                    JOptionPane.showMessageDialog(frame,
                            "Mood: " + moods.get(index));
                }
            });

            timer.start();
        }
    };

    // ================= RIGHT SIDE (BUTTONS) =================
    JPanel right = new JPanel();
    right.setLayout(new GridBagLayout());
    right.setBackground(new Color(245, 235, 240));

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(15, 15, 15, 15);
    gbc.gridx = 0;

    JLabel title = new JLabel("Choose Mood 💖");
    title.setFont(new Font("Serif", Font.BOLD, 30));

    gbc.gridy = 0;
    right.add(title, gbc);

    // 🎡 SPIN BUTTON
    JButton spin = new JButton("Spin 🎡");
    spin.setPreferredSize(new Dimension(200, 40));

    gbc.gridy = 1;
    right.add(spin, gbc);

    // 🎯 MOOD BUTTONS
    for (int i = 0; i < moods.size(); i++) {
        JButton btn = new JButton(moods.get(i));
        btn.setPreferredSize(new Dimension(200, 40));

        int index = i;
        btn.addActionListener(e ->
                JOptionPane.showMessageDialog(frame,
                        "Mood: " + moods.get(index)));

        gbc.gridy = i + 2;
        right.add(btn, gbc);
    }

    // ================= ACTION =================
    spin.addActionListener(e -> {
        try {
            left.getClass().getMethod("spinWheel").invoke(left);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    });

    // ================= ADD TO FRAME =================
    frame.add(left);
    frame.add(right);

    frame.setVisible(true);
}
}