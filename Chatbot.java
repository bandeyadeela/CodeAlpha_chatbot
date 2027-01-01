import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class Chatbot extends JFrame {
    // Color
    static final Color BLUE = new Color(40, 70, 150);
    static final Color GREEN = new Color(0, 130, 70);
    static final Color ORANGE = new Color(230, 120, 20);
    static final Color LIGHT = new Color(245, 247, 251);

    JTextPane chatArea = new JTextPane();
    JTextField inputField = new JTextField();
    JButton sendButton = new JButton("Send");
    JButton clearButton = new JButton("Clear Chat");

    // Keywords are in singular form. Multi-word keywords are allowed.
    String[][] faq = {
        {"course,program,degree,bca,bba",
         "We offer BCA, BA, BSC, BBA and B.Com programs."},
        {"fee,cost,price,payment",
         "Please contact the office for the fee structure."},
        {"admission,apply,enroll,join",
         "Admissions open in June. Visit the college office for the form."},
        {"exam,test,paper",
         "End-semester exams are held twice a year."},
        {"result,mark,grade",
         "Results are published on the university website."},
        {"library,book",
         "The library is open from 9 AM to 5 PM."},
        {"timing,time,open,hour",
         "College timings are 9 AM to 4 PM, Monday to Saturday."},
        {"hostel,stay,accommodation",
         "Hostel facilities are available. Contact the office for details."},
        {"scholarship,financial aid",
         "Scholarships are available for eligible students. Ask the office."},
        {"placement,job,internship,career",
         "The placement cell holds campus drives every year."},
        {"contact,phone,email,address,location",
         "You can call the office or visit the college website."},
        {"syllabus,subject,curriculum",
         "The syllabus is available on the university website."},
        {"holiday,vacation",
         "The holiday list is on the notice board."},
        {"canteen,food,lunch",
         "The canteen is open from 9 AM to 4 PM."},
        {"how are you",
         "I'm doing great, thanks for asking! How can I help you?"},
        {"your name,who are you",
         "I'm CollegeBot, your college assistant."},
        {"thank",
         "You're welcome!"}
    };

    public Chatbot() {
        setTitle("CollegeBot");
        setSize(600, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top banner
        JLabel header = new JLabel("COLLEGE CHATBOT - Virtual Assistant", SwingConstants.CENTER);
        header.setOpaque(true);
        header.setBackground(BLUE);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("SansSerif", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(22, 10, 22, 10));
        add(header, BorderLayout.NORTH);

        chatArea.setEditable(false);
        chatArea.setBackground(LIGHT);
        chatArea.setFont(new Font("SansSerif", Font.PLAIN, 15));
        chatArea.setMargin(new Insets(8, 8, 8, 8));
        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        inputField.setFont(new Font("SansSerif", Font.PLAIN, 15));
        inputField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BLUE, 2),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));

        sendButton.setBackground(ORANGE);
        sendButton.setForeground(Color.WHITE);
        sendButton.setFont(new Font("SansSerif", Font.BOLD, 15));
        sendButton.setOpaque(true);
        sendButton.setBorderPainted(false);
        sendButton.setFocusPainted(false);
        sendButton.setPreferredSize(new Dimension(100, 40));

        JPanel bottom = new JPanel(new BorderLayout(8, 0));
        bottom.setBackground(BLUE);
        bottom.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        bottom.add(inputField, BorderLayout.CENTER);

        clearButton.setBackground(new Color(200, 50, 50));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFont(new Font("SansSerif", Font.BOLD, 15));
        clearButton.setOpaque(true);
        clearButton.setBorderPainted(false);
        clearButton.setFocusPainted(false);

        JPanel buttons = new JPanel(new BorderLayout(8, 0));
        buttons.setBackground(BLUE);
        buttons.add(sendButton, BorderLayout.WEST);
        buttons.add(clearButton, BorderLayout.EAST);
        bottom.add(buttons, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);

        showWelcome();

        ActionListener send = e -> sendMessage();
        sendButton.addActionListener(send);
        inputField.addActionListener(send);
        clearButton.addActionListener(e -> clearChat());

        setVisible(true);
    }

    void showWelcome() {
        addMessage("Bot", "Hello! Welcome to College Chatbot .", GREEN);

    }

    // Empties the chat and starts again (also works after 'bye')
    void clearChat() {
        chatArea.setText("");
        inputField.setText("");
        inputField.setEnabled(true);
        sendButton.setEnabled(true);
        showWelcome();
        inputField.requestFocusInWindow();
    }

    // Adds a message with a bold, coloured sender name
    void addMessage(String sender, String message, Color color) {
        StyledDocument doc = chatArea.getStyledDocument();
        SimpleAttributeSet style = new SimpleAttributeSet();
        StyleConstants.setBold(style, true);
        StyleConstants.setForeground(style, color);
        try {
            doc.insertString(doc.getLength(), sender + ": ", style);
            doc.insertString(doc.getLength(), message + "\n\n", null);
        } catch (BadLocationException e) {
            throw new IllegalStateException(e);
        }
        chatArea.setCaretPosition(doc.getLength());
    }

    void sendMessage() {
        String text = inputField.getText().trim();
        if (text.isEmpty()) return;
        addMessage("You", text, BLUE);
        inputField.setText("");

        addMessage("Bot", getReply(text), GREEN);

        if (text.equalsIgnoreCase("bye")) {
            inputField.setEnabled(false);
            sendButton.setEnabled(false);
        }
    }

    String getReply(String input) {
        // 1. Normalization: lowercase and remove punctuation
        String clean = input.toLowerCase().replaceAll("[^a-z0-9 ]", " ").trim();

        // 2. Tokenization: split the text into words
        String[] raw = clean.split("\\s+");

        // 3. Stemming: remove a plural "s" (fees -> fee)
        List<String> words = new ArrayList<>();
        for (String w : raw) {
            if (w.length() > 3 && w.endsWith("s") && !w.endsWith("ss")) {
                w = w.substring(0, w.length() - 1);
            }
            words.add(w);
        }
        clean = String.join(" ", words);

        // Greetings and small talk
        if (clean.equals("bye") || clean.equals("take care")) 
            return "Goodbye! Have a nice day.";
        if (clean.equals("hi") || clean.equals("hey") || clean.equals("hello"))
            return "Hi there! You need any information related to college .";
        if (clean.equals("ok") || clean.equals("okay") || clean.equals("fine")
                || clean.equals("ok fine") || clean.equals("cool") || clean.equals("great") || clean.equals("best"))
            return "Great! Let me know if you need anything else.";

                // 4. Keyword matching: collect the answer for every topic asked about
        StringBuilder answer = new StringBuilder();
        for (String[] entry : faq) {
            for (String keyword : entry[0].split(",")) {
                boolean match = keyword.contains(" ")
                        ? clean.contains(keyword)
                        : words.contains(keyword);
                if (match) {
                    if (answer.length() > 0) answer.append("\n");
                    answer.append(entry[1]);
                    break;   // add each answer only once
                }
            }
        }
        if (answer.length() > 0) return answer.toString();

        return "Sorry, I can't assist you with that.";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Chatbot::new);
    }
}
