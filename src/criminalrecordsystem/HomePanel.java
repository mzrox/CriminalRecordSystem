//Hemlo gffffg
package criminalrecordsystem;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Stack;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.Timer;
public class HomePanel extends javax.swing.JFrame {
    private int n = 0;
    private Criminal addCriminal = new Criminal();
    private Criminal criminal = new Criminal();
    private int addI = 0;
    public HomePanel(){
        initComponents();
    
    // Initial visibility settings
    Menu.setVisible(false);
    l1.setVisible(false);
    l2.setVisible(false);
    l3.setVisible(false);
    l4.setVisible(false);
    l5.setVisible(false);
    l6.setVisible(false);
    l7.setVisible(false);
    l8.setVisible(false);
    l9.setVisible(false);
    loadingScreen.setVisible(true);

    JPanel[] panels = {l1, l2, l3, l4, l5, l6, l7, l8, l9};
    Timer timer = new Timer(0, new ActionListener() {
        private int index = 0;

        @Override
        public void actionPerformed(ActionEvent e) {
            if (index < panels.length) {
                panels[index].setVisible(true);
                index++;
            } else {
                loadingScreen.setVisible(false);
                Menu.setVisible(true); // Make Menu visible after all panels have been shown
                ((Timer) e.getSource()).stop();
            }
        }
    });
    timer.setInitialDelay(0); // Start immediately
    timer.start();

    CriminalDataScrollPanel.setVisible(false);
    Crimirecord.setVisible(false);
    CriminalData.setVisible(false);
    CriminalDataPanel.setVisible(false);
    chargesFrame.setVisible(false);
 
    crimestats.setVisible(false);
    VisitorRecord.setVisible(false);
    VisitorData.setVisible(false);
    serverNotificationScroll.setVisible(false);
    settingPanel.setVisible(false);
    // Start the server
    startServer(true);
        
        
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        loadingScreen = new javax.swing.JPanel();
        l9 = new javax.swing.JPanel();
        l8 = new javax.swing.JPanel();
        l7 = new javax.swing.JPanel();
        l6 = new javax.swing.JPanel();
        l5 = new javax.swing.JPanel();
        l4 = new javax.swing.JPanel();
        l3 = new javax.swing.JPanel();
        l2 = new javax.swing.JPanel();
        l1 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        serverNotificationScroll = new javax.swing.JScrollPane();
        serverNotification = new javax.swing.JPanel();
        notificationCounter = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        Crimirecord = new javax.swing.JPanel();
        add = new javax.swing.JButton();
        edit = new javax.swing.JButton();
        search = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        jToggleButton1 = new javax.swing.JToggleButton();
        chargesFrame = new javax.swing.JInternalFrame();
        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        PenaltyField = new javax.swing.JTextField();
        OffenseDateField = new javax.swing.JTextField();
        OffenseLocationField = new javax.swing.JTextField();
        chargesAddNewButton = new javax.swing.JButton();
        OffenseField = new javax.swing.JComboBox<>();
        addRecord = new javax.swing.JPanel();
        chargesAddButton = new javax.swing.JButton();
        jLabel25 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        fullNameField = new javax.swing.JTextField();
        DOBField = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        startingdate = new javax.swing.JTextField();
        cnicField = new javax.swing.JTextField();
        jLabel30 = new javax.swing.JLabel();
        addressField = new javax.swing.JTextField();
        Save = new javax.swing.JButton();
        maleRadioButton = new javax.swing.JRadioButton();
        femaleRadioButton = new javax.swing.JRadioButton();
        jLabel10 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        endingdate = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        Jail = new javax.swing.JComboBox<>();
        EditPanel = new javax.swing.JPanel();
        editEnterCnic = new javax.swing.JPanel();
        jLabel63 = new javax.swing.JLabel();
        editCnicField = new javax.swing.JTextField();
        jToggleButton5 = new javax.swing.JToggleButton();
        editMainPanel = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        changeCharge = new javax.swing.JPanel();
        jLabel67 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel64 = new javax.swing.JLabel();
        jLabel66 = new javax.swing.JLabel();
        jLabel68 = new javax.swing.JLabel();
        Penalty = new javax.swing.JTextField();
        OffenseDate = new javax.swing.JTextField();
        OffenseLocation = new javax.swing.JTextField();
        chargesAddNewButton1 = new javax.swing.JButton();
        OffenseField1 = new javax.swing.JComboBox<>();
        changeJail = new javax.swing.JPanel();
        jLabel70 = new javax.swing.JLabel();
        Jail1 = new javax.swing.JComboBox<>();
        editjail = new javax.swing.JButton();
        changeAddress = new javax.swing.JPanel();
        addressField1 = new javax.swing.JTextField();
        jLabel65 = new javax.swing.JLabel();
        jButton11 = new javax.swing.JButton();
        editJailDate = new javax.swing.JPanel();
        jLabel69 = new javax.swing.JLabel();
        datefield = new javax.swing.JTextField();
        jButton13 = new javax.swing.JButton();
        editName = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jLabel62 = new javax.swing.JLabel();
        fullNameField1 = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        DeletePanel = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        deleteRecordField = new javax.swing.JTextField();
        deleteRecordButton = new javax.swing.JButton();
        jLabel28 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        SearchTab = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        searchNameField = new javax.swing.JTextField();
        jButton4 = new javax.swing.JButton();
        jLabel23 = new javax.swing.JLabel();
        NameSearchScrollPanel = new javax.swing.JScrollPane();
        NameSearchPanel = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel27 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jLabel29 = new javax.swing.JLabel();
        searchJailField = new javax.swing.JComboBox<>();
        JailSearchScrollPanel = new javax.swing.JScrollPane();
        JailSearchPanel = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        searchCnicField = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        searchByCnicJail = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        searchByCnicName = new javax.swing.JLabel();
        searchByCnicCnic = new javax.swing.JLabel();
        searchByCnicAddress = new javax.swing.JLabel();
        searchByCnicDob = new javax.swing.JLabel();
        searchByCnicCharges = new javax.swing.JLabel();
        searchByCnicGender = new javax.swing.JLabel();
        searchByCnicScrollPanel = new javax.swing.JScrollPane();
        searchByCnicPanel = new javax.swing.JPanel();
        jLabel74 = new javax.swing.JLabel();
        jLabel75 = new javax.swing.JLabel();
        edate = new javax.swing.JLabel();
        jLabel76 = new javax.swing.JLabel();
        jLabel77 = new javax.swing.JLabel();
        jLabel78 = new javax.swing.JLabel();
        sdate = new javax.swing.JLabel();
        Bg = new javax.swing.JLabel();
        settingPanel = new javax.swing.JPanel();
        changePassword2 = new javax.swing.JToggleButton();
        changePassword1 = new javax.swing.JToggleButton();
        changePassword = new javax.swing.JToggleButton();
        changePassword3 = new javax.swing.JToggleButton();
        jToggleButton6 = new javax.swing.JToggleButton();
        changePasswordPanel = new javax.swing.JPanel();
        jLabel71 = new javax.swing.JLabel();
        jLabel72 = new javax.swing.JLabel();
        jLabel73 = new javax.swing.JLabel();
        jButton14 = new javax.swing.JButton();
        jPasswordField1 = new javax.swing.JPasswordField();
        jPasswordField2 = new javax.swing.JPasswordField();
        jPasswordField3 = new javax.swing.JPasswordField();
        Bg2 = new javax.swing.JLabel();
        CriminalData = new javax.swing.JPanel();
        CriminalDataScrollPanel = new javax.swing.JScrollPane();
        CriminalDataPanel = new javax.swing.JPanel();
        jToggleButton2 = new javax.swing.JToggleButton();
        Bg1 = new javax.swing.JLabel();
        VisitorRecord = new javax.swing.JPanel();
        jLabel57 = new javax.swing.JLabel();
        jLabel58 = new javax.swing.JLabel();
        jLabel59 = new javax.swing.JLabel();
        jLabel61 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        Vnum = new javax.swing.JTextField();
        time = new javax.swing.JTextField();
        Vcnic = new javax.swing.JTextField();
        ccnic = new javax.swing.JTextField();
        Vname = new javax.swing.JTextField();
        cname = new javax.swing.JTextField();
        place = new javax.swing.JComboBox<>();
        jLabel60 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jToggleButton4 = new javax.swing.JToggleButton();
        jLabel56 = new javax.swing.JLabel();
        VisitorData = new javax.swing.JPanel();
        displayV = new javax.swing.JScrollPane();
        datavisitors = new javax.swing.JPanel();
        jToggleButton7 = new javax.swing.JToggleButton();
        jLabel87 = new javax.swing.JLabel();
        crimestats = new javax.swing.JPanel();
        crime1 = new javax.swing.JButton();
        crime2 = new javax.swing.JButton();
        crime3 = new javax.swing.JButton();
        crime4 = new javax.swing.JButton();
        crime5 = new javax.swing.JButton();
        crime6 = new javax.swing.JButton();
        crime7 = new javax.swing.JButton();
        crime8 = new javax.swing.JButton();
        crime9 = new javax.swing.JButton();
        crime10 = new javax.swing.JButton();
        robbery = new javax.swing.JLabel();
        rape = new javax.swing.JLabel();
        murder = new javax.swing.JLabel();
        motortheft = new javax.swing.JLabel();
        miscel = new javax.swing.JLabel();
        locallaws = new javax.swing.JLabel();
        kidnapping = new javax.swing.JLabel();
        PunjabCP = new javax.swing.JLabel();
        hurt = new javax.swing.JLabel();
        burglary = new javax.swing.JLabel();
        jToggleButton3 = new javax.swing.JToggleButton();
        jLabel11 = new javax.swing.JLabel();
        Menu = new javax.swing.JPanel();
        criminalrec = new javax.swing.JButton();
        visitor = new javax.swing.JButton();
        crimestat = new javax.swing.JButton();
        criminaldata = new javax.swing.JButton();
        setting = new javax.swing.JButton();
        displayvisitor = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        BGimage = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setMinimumSize(new java.awt.Dimension(960, 540));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        loadingScreen.setBackground(new java.awt.Color(24, 41, 42));
        loadingScreen.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        l9.setBackground(new java.awt.Color(160, 0, 0));
        loadingScreen.add(l9, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 279, 40, 17));

        l8.setBackground(new java.awt.Color(160, 0, 0));
        loadingScreen.add(l8, new org.netbeans.lib.awtextra.AbsoluteConstraints(565, 279, 30, 17));

        l7.setBackground(new java.awt.Color(160, 0, 0));
        loadingScreen.add(l7, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 279, 30, 17));

        l6.setBackground(new java.awt.Color(160, 0, 0));
        loadingScreen.add(l6, new org.netbeans.lib.awtextra.AbsoluteConstraints(495, 279, 30, 17));

        l5.setBackground(new java.awt.Color(160, 0, 0));
        loadingScreen.add(l5, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 279, 30, 17));

        l4.setBackground(new java.awt.Color(160, 0, 0));
        loadingScreen.add(l4, new org.netbeans.lib.awtextra.AbsoluteConstraints(425, 279, 30, 17));

        l3.setBackground(new java.awt.Color(160, 0, 0));
        loadingScreen.add(l3, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 279, 30, 17));

        l2.setBackground(new java.awt.Color(160, 0, 0));
        loadingScreen.add(l2, new org.netbeans.lib.awtextra.AbsoluteConstraints(355, 279, 30, 17));

        l1.setBackground(new java.awt.Color(160, 0, 0));
        loadingScreen.add(l1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 279, 30, 17));

        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/loading-screen.png"))); // NOI18N
        loadingScreen.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 950, 540));

        getContentPane().add(loadingScreen, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 950, 540));

        serverNotificationScroll.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        serverNotification.setBackground(new java.awt.Color(24, 41, 42));
        serverNotificationScroll.setViewportView(serverNotification);

        getContentPane().add(serverNotificationScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 60, 320, 460));

        notificationCounter.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        notificationCounter.setForeground(new java.awt.Color(255, 255, 255));
        notificationCounter.setText("0");
        notificationCounter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                notificationCounterMouseClicked(evt);
            }
        });
        getContentPane().add(notificationCounter, new org.netbeans.lib.awtextra.AbsoluteConstraints(911, 18, 20, 20));

        jLabel1.setForeground(new java.awt.Color(170, 171, 171));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/noti_2.png"))); // NOI18N
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 20, 34, 37));

        Crimirecord.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        add.setBackground(new java.awt.Color(22, 41, 42));
        add.setFont(new java.awt.Font("SimSun", 0, 14)); // NOI18N
        add.setForeground(new java.awt.Color(153, 153, 153));
        add.setText("Add Record");
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });
        Crimirecord.add(add, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 190, 40));

        edit.setBackground(new java.awt.Color(22, 41, 42));
        edit.setFont(new java.awt.Font("SimSun", 0, 14)); // NOI18N
        edit.setForeground(new java.awt.Color(153, 153, 153));
        edit.setText("Edit Record");
        edit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editActionPerformed(evt);
            }
        });
        Crimirecord.add(edit, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 190, 40));

        search.setBackground(new java.awt.Color(22, 41, 42));
        search.setFont(new java.awt.Font("SimSun", 0, 14)); // NOI18N
        search.setForeground(new java.awt.Color(153, 153, 153));
        search.setText("Search Record");
        search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchActionPerformed(evt);
            }
        });
        Crimirecord.add(search, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 330, 190, 40));

        delete.setBackground(new java.awt.Color(22, 41, 42));
        delete.setFont(new java.awt.Font("SimSun", 0, 14)); // NOI18N
        delete.setForeground(new java.awt.Color(153, 153, 153));
        delete.setText("Delete Record");
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        Crimirecord.add(delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, 190, 40));

        jToggleButton1.setBackground(new java.awt.Color(22, 41, 42));
        jToggleButton1.setForeground(new java.awt.Color(170, 171, 171));
        jToggleButton1.setText("Back");
        jToggleButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton1ActionPerformed(evt);
            }
        });
        Crimirecord.add(jToggleButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 70, 20));

        chargesFrame.setBackground(new java.awt.Color(24, 41, 42));
        chargesFrame.setClosable(true);
        chargesFrame.setCursor(new java.awt.Cursor(java.awt.Cursor.SE_RESIZE_CURSOR));
        chargesFrame.setVisible(true);
        chargesFrame.getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setText("Penalty / Sentence");
        chargesFrame.getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 140, 110, -1));

        jLabel8.setText("Offense");
        chargesFrame.getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 50, -1));

        jLabel9.setText("Offense Date");
        chargesFrame.getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 80, 90, -1));

        jLabel16.setText("Offense Location");
        chargesFrame.getContentPane().add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 110, 100, -1));
        chargesFrame.getContentPane().add(PenaltyField, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 140, 160, -1));
        chargesFrame.getContentPane().add(OffenseDateField, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 80, 160, -1));
        chargesFrame.getContentPane().add(OffenseLocationField, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 110, 160, -1));

        chargesAddNewButton.setText("Submit");
        chargesAddNewButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chargesAddNewButtonActionPerformed(evt);
            }
        });
        chargesFrame.getContentPane().add(chargesAddNewButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 190, -1, -1));

        OffenseField.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "     -- Select Offense -- ", "Homicide", "Assault", "Robbery", "Sexual Assault", "Kidnapping", "Burglary Theft", "Motor Vehicle Theft", "Arson", "Vandalism", "Fraud", "Embezzlement", "Identity Theft", "Money Laundering", "Counterfeiting", "Drug Possession", "Drug Trafficking", "Drug Manufacturing", "Possession of Drug Paraphernalia", "Weapons Offenses", "Illegal Possession of Firearms", "Possession of Weapons", "Unlawful Discharge of a Firearm", "Sex Offenses", "Rape", "Sexual Assault", "Sexual Abuse", "Indecent Exposure", "Traffic Violations", "Reckless Driving", "Driving Under the Influence (DUI)", "Hit and Run", "Insider Trading", "Tax Evasion", "Ponzi Schemes", "Corporate Fraud", "Hacking", "Phishing", "Cyberstalking", "Identity Theft (Online)", "Domestic Violence", "Spousal Abuse", "Child Abuse", "Elder Abuse", "Public Order Offenses", "Disorderly Conduct", "Public Intoxication", "Trespassing", "Illegal Dumping", "Pollution Violations", "Wildlife Trafficking" }));
        chargesFrame.getContentPane().add(OffenseField, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 50, 160, -1));

        Crimirecord.add(chargesFrame, new org.netbeans.lib.awtextra.AbsoluteConstraints(335, 175, 420, 290));

        addRecord.setBackground(new java.awt.Color(22, 41, 42));
        addRecord.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        chargesAddButton.setBackground(new java.awt.Color(22, 41, 42));
        chargesAddButton.setFont(new java.awt.Font("SimSun", 0, 14)); // NOI18N
        chargesAddButton.setForeground(new java.awt.Color(153, 153, 153));
        chargesAddButton.setText("Add");
        chargesAddButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chargesAddButtonActionPerformed(evt);
            }
        });
        addRecord.add(chargesAddButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 190, 150, 30));

        jLabel25.setFont(new java.awt.Font("SimSun", 1, 24)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(170, 171, 171));
        jLabel25.setText("ADD CRIMINAL DETAILS");
        addRecord.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 30, -1, -1));

        jLabel4.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(153, 153, 153));
        jLabel4.setText("Full name");
        addRecord.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, -1, -1));

        jLabel6.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(153, 153, 153));
        jLabel6.setText("DateOfBirth");
        addRecord.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 90, -1, -1));

        jLabel7.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(170, 171, 171));
        jLabel7.setText("Address");
        addRecord.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 140, -1, -1));

        fullNameField.setBackground(new java.awt.Color(204, 204, 204));
        fullNameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fullNameFieldActionPerformed(evt);
            }
        });
        addRecord.add(fullNameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 90, 150, 30));

        DOBField.setBackground(new java.awt.Color(204, 204, 204));
        addRecord.add(DOBField, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 90, 150, 30));

        jLabel24.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(153, 153, 153));
        jLabel24.setText("Gender");
        addRecord.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 140, -1, -1));

        startingdate.setBackground(new java.awt.Color(204, 204, 204));
        addRecord.add(startingdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 240, 150, 30));

        cnicField.setBackground(new java.awt.Color(204, 204, 204));
        addRecord.add(cnicField, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 190, 150, 30));

        jLabel30.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(153, 153, 153));
        jLabel30.setText("Charges");
        addRecord.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 190, -1, -1));

        addressField.setBackground(new java.awt.Color(204, 204, 204));
        addRecord.add(addressField, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 140, 150, 30));

        Save.setBackground(new java.awt.Color(75, 75, 75));
        Save.setForeground(new java.awt.Color(170, 171, 171));
        Save.setText("Next");
        Save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SaveActionPerformed(evt);
            }
        });
        addRecord.add(Save, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 350, 260, -1));

        buttonGroup1.add(maleRadioButton);
        maleRadioButton.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        maleRadioButton.setForeground(new java.awt.Color(170, 171, 171));
        maleRadioButton.setText("Male");
        addRecord.add(maleRadioButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 150, -1, -1));

        buttonGroup1.add(femaleRadioButton);
        femaleRadioButton.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        femaleRadioButton.setForeground(new java.awt.Color(170, 171, 171));
        femaleRadioButton.setText("Female");
        femaleRadioButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                femaleRadioButtonActionPerformed(evt);
            }
        });
        addRecord.add(femaleRadioButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 150, -1, -1));

        jLabel10.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(153, 153, 153));
        jLabel10.setText("Date(Start)");
        addRecord.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 240, -1, -1));

        jLabel12.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(153, 153, 153));
        jLabel12.setText("CNIC");
        addRecord.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 190, -1, -1));

        jLabel13.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(153, 153, 153));
        jLabel13.setText("JAIL");
        addRecord.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 300, -1, -1));

        endingdate.setBackground(new java.awt.Color(204, 204, 204));
        addRecord.add(endingdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 240, 150, 30));

        jLabel14.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(153, 153, 153));
        jLabel14.setText("Date(End)");
        addRecord.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 240, -1, -1));

        Jail.setBackground(new java.awt.Color(170, 171, 171));
        Jail.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "             -- Select Jail -- ", "Kot Lakhpat Jail (Lahore)", "District Jail ", "Lahore Camp Jail", "Lahore Adiala Jail", "(Central Jail Rawalpindi)", "Central Jail Gujranwala", "Central Jail Faisalabad", "District Jail Sheikhupura", "District Jail Sialkot", "District Jail Multan", "District Jail Bahawalpur", "Central Prison Karachi", "Malir Jail Women Jail", "Karachi Central Jail", "Hyderabad District Jail", "Sukkur District Jail Larkana", "Central Prison Peshawar", "Haripur Central Jail", "District Jail Dera Ismail Khan", "District Jail Mardan", "Central Jail Quetta", "District Jail Gwadar", "District Jail Khuzdar", "Central Jail Gilgit", "Central Jail Mirpur", "District Jail Muzaffarabad" }));
        Jail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JailActionPerformed(evt);
            }
        });
        addRecord.add(Jail, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 290, 180, 30));

        Crimirecord.add(addRecord, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 130, 710, 400));

        EditPanel.setBackground(new java.awt.Color(22, 41, 42));
        EditPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        editEnterCnic.setBackground(new java.awt.Color(22, 41, 42));
        editEnterCnic.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel63.setFont(new java.awt.Font("SimSun", 1, 24)); // NOI18N
        jLabel63.setForeground(new java.awt.Color(170, 171, 171));
        jLabel63.setText("Enter CNIC:");
        editEnterCnic.add(jLabel63, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 130, 150, -1));

        editCnicField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editCnicFieldActionPerformed(evt);
            }
        });
        editEnterCnic.add(editCnicField, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 120, 340, 40));

        jToggleButton5.setBackground(new java.awt.Color(22, 41, 42));
        jToggleButton5.setFont(new java.awt.Font("SimSun", 1, 12)); // NOI18N
        jToggleButton5.setForeground(new java.awt.Color(170, 171, 171));
        jToggleButton5.setText("Submit");
        jToggleButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton5ActionPerformed(evt);
            }
        });
        editEnterCnic.add(jToggleButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 210, 110, 30));

        EditPanel.add(editEnterCnic, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 770, 360));

        editMainPanel.setBackground(new java.awt.Color(22, 41, 42));
        editMainPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton3.setBackground(new java.awt.Color(24, 41, 42));
        jButton3.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(170, 171, 171));
        jButton3.setText("Add Charges");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        editMainPanel.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, 180, 45));

        jButton6.setBackground(new java.awt.Color(24, 41, 42));
        jButton6.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        jButton6.setForeground(new java.awt.Color(170, 171, 171));
        jButton6.setText("Edit Name");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        editMainPanel.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 180, 45));

        jButton8.setBackground(new java.awt.Color(24, 41, 42));
        jButton8.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        jButton8.setForeground(new java.awt.Color(170, 171, 171));
        jButton8.setText("Jail End Date");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        editMainPanel.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 180, 45));

        jButton9.setBackground(new java.awt.Color(24, 41, 42));
        jButton9.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        jButton9.setForeground(new java.awt.Color(170, 171, 171));
        jButton9.setText("Address");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        editMainPanel.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 180, 45));

        jButton10.setBackground(new java.awt.Color(24, 41, 42));
        jButton10.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        jButton10.setForeground(new java.awt.Color(170, 171, 171));
        jButton10.setText("Shift Jail");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        editMainPanel.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 180, 45));

        changeCharge.setBackground(new java.awt.Color(45, 89, 91));
        changeCharge.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel67.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel67.setForeground(new java.awt.Color(153, 153, 153));
        jLabel67.setText("Charges");
        changeCharge.add(jLabel67, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 20, -1, -1));

        jLabel17.setForeground(new java.awt.Color(170, 171, 171));
        jLabel17.setText("Penalty / Sentence");
        changeCharge.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 160, 110, -1));

        jLabel64.setForeground(new java.awt.Color(170, 171, 171));
        jLabel64.setText("Offense");
        changeCharge.add(jLabel64, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 70, 50, -1));

        jLabel66.setForeground(new java.awt.Color(170, 171, 171));
        jLabel66.setText("Offense Date");
        changeCharge.add(jLabel66, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 90, -1));

        jLabel68.setForeground(new java.awt.Color(170, 171, 171));
        jLabel68.setText("Offense Location");
        changeCharge.add(jLabel68, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 130, 110, -1));

        Penalty.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PenaltyActionPerformed(evt);
            }
        });
        changeCharge.add(Penalty, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 160, 160, -1));
        changeCharge.add(OffenseDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 160, -1));
        changeCharge.add(OffenseLocation, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 130, 160, -1));

        chargesAddNewButton1.setText("Submit");
        chargesAddNewButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chargesAddNewButton1ActionPerformed(evt);
            }
        });
        changeCharge.add(chargesAddNewButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 210, -1, -1));

        OffenseField1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "     -- Select Offense -- ", "Homicide", "Assault", "Robbery", "Sexual Assault", "Kidnapping", "Burglary Theft", "Motor Vehicle Theft", "Arson", "Vandalism", "Fraud", "Embezzlement", "Identity Theft", "Money Laundering", "Counterfeiting", "Drug Possession", "Drug Trafficking", "Drug Manufacturing", "Possession of Drug Paraphernalia", "Weapons Offenses", "Illegal Possession of Firearms", "Possession of Weapons", "Unlawful Discharge of a Firearm", "Sex Offenses", "Rape", "Sexual Assault", "Sexual Abuse", "Indecent Exposure", "Traffic Violations", "Reckless Driving", "Driving Under the Influence (DUI)", "Hit and Run", "Insider Trading", "Tax Evasion", "Ponzi Schemes", "Corporate Fraud", "Hacking", "Phishing", "Cyberstalking", "Identity Theft (Online)", "Domestic Violence", "Spousal Abuse", "Child Abuse", "Elder Abuse", "Public Order Offenses", "Disorderly Conduct", "Public Intoxication", "Trespassing", "Illegal Dumping", "Pollution Violations", "Wildlife Trafficking" }));
        changeCharge.add(OffenseField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 70, 160, -1));

        editMainPanel.add(changeCharge, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, 470, 300));

        changeJail.setBackground(new java.awt.Color(45, 89, 91));
        changeJail.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel70.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel70.setForeground(new java.awt.Color(153, 153, 153));
        jLabel70.setText("JAIL");
        changeJail.add(jLabel70, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 114, -1, -1));

        Jail1.setBackground(new java.awt.Color(170, 171, 171));
        Jail1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "             -- Select Jail -- ", "Kot Lakhpat Jail (Lahore)", "District Jail ", "Lahore Camp Jail", "Lahore Adiala Jail", "(Central Jail Rawalpindi)", "Central Jail Gujranwala", "Central Jail Faisalabad", "District Jail Sheikhupura", "District Jail Sialkot", "District Jail Multan", "District Jail Bahawalpur", "Central Prison Karachi", "Malir Jail Women Jail", "Karachi Central Jail", "Hyderabad District Jail", "Sukkur District Jail Larkana", "Central Prison Peshawar", "Haripur Central Jail", "District Jail Dera Ismail Khan", "District Jail Mardan", "Central Jail Quetta", "District Jail Gwadar", "District Jail Khuzdar", "Central Jail Gilgit", "Central Jail Mirpur", "District Jail Muzaffarabad" }));
        Jail1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Jail1ActionPerformed(evt);
            }
        });
        changeJail.add(Jail1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 110, 180, 30));

        editjail.setBackground(new java.awt.Color(22, 41, 42));
        editjail.setForeground(new java.awt.Color(170, 171, 171));
        editjail.setText("Save");
        editjail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editjailActionPerformed(evt);
            }
        });
        changeJail.add(editjail, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 170, 110, 30));

        editMainPanel.add(changeJail, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, 470, 300));

        changeAddress.setBackground(new java.awt.Color(45, 89, 91));
        changeAddress.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        addressField1.setBackground(new java.awt.Color(204, 204, 204));
        changeAddress.add(addressField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 110, 230, 30));

        jLabel65.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel65.setForeground(new java.awt.Color(170, 171, 171));
        jLabel65.setText("Address");
        changeAddress.add(jLabel65, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 110, -1, -1));

        jButton11.setBackground(new java.awt.Color(22, 41, 42));
        jButton11.setForeground(new java.awt.Color(170, 171, 171));
        jButton11.setText("Save");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        changeAddress.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(213, 170, 130, 30));

        editMainPanel.add(changeAddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, 470, 300));

        editJailDate.setBackground(new java.awt.Color(45, 89, 91));
        editJailDate.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel69.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel69.setForeground(new java.awt.Color(153, 153, 153));
        jLabel69.setText("Date(End)");
        editJailDate.add(jLabel69, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 115, -1, -1));

        datefield.setBackground(new java.awt.Color(204, 204, 204));
        editJailDate.add(datefield, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 110, 210, 30));

        jButton13.setBackground(new java.awt.Color(22, 41, 42));
        jButton13.setForeground(new java.awt.Color(170, 171, 171));
        jButton13.setText("Save");
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });
        editJailDate.add(jButton13, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 170, 100, 30));

        editMainPanel.add(editJailDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, 470, 300));

        editName.setBackground(new java.awt.Color(45, 89, 91));
        editName.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton2.setBackground(new java.awt.Color(22, 41, 42));
        jButton2.setForeground(new java.awt.Color(170, 171, 171));
        jButton2.setText("Save");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        editName.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 170, 160, 30));

        jLabel62.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel62.setForeground(new java.awt.Color(153, 153, 153));
        jLabel62.setText("Full name");
        editName.add(jLabel62, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 125, -1, -1));

        fullNameField1.setBackground(new java.awt.Color(204, 204, 204));
        fullNameField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fullNameField1ActionPerformed(evt);
            }
        });
        editName.add(fullNameField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 120, 290, 30));

        editMainPanel.add(editName, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, 470, 300));

        EditPanel.add(editMainPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 770, 360));

        jLabel18.setFont(new java.awt.Font("SimSun", 1, 24)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(170, 171, 171));
        jLabel18.setText("Edit Record");
        EditPanel.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 40, 150, -1));

        Crimirecord.add(EditPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 130, 710, 400));

        DeletePanel.setBackground(new java.awt.Color(22, 41, 42));
        DeletePanel.setForeground(new java.awt.Color(170, 171, 171));
        DeletePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("SimSun", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(170, 171, 171));
        jLabel3.setText("Enter the criminal CNIC:");
        DeletePanel.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 170, 180, 20));

        deleteRecordField.setBackground(new java.awt.Color(204, 204, 204));
        deleteRecordField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteRecordFieldActionPerformed(evt);
            }
        });
        DeletePanel.add(deleteRecordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 160, 230, 30));

        deleteRecordButton.setBackground(new java.awt.Color(24, 41, 42));
        deleteRecordButton.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        deleteRecordButton.setForeground(new java.awt.Color(170, 171, 171));
        deleteRecordButton.setText("Delete");
        deleteRecordButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteRecordButtonActionPerformed(evt);
            }
        });
        DeletePanel.add(deleteRecordButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 160, 90, 30));

        jLabel28.setFont(new java.awt.Font("SimSun", 1, 24)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(170, 171, 171));
        jLabel28.setText("Delete Record");
        DeletePanel.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 70, 180, 20));
        DeletePanel.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 880, 520));

        Crimirecord.add(DeletePanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 130, 710, 400));

        SearchTab.setBackground(new java.awt.Color(22, 41, 42));
        SearchTab.setForeground(new java.awt.Color(170, 171, 171));
        SearchTab.setFont(new java.awt.Font("SimSun", 1, 12)); // NOI18N

        jPanel2.setBackground(new java.awt.Color(22, 41, 42));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel21.setForeground(new java.awt.Color(170, 171, 171));
        jLabel21.setText("Enter Criminal name:");
        jPanel2.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 60, 130, 20));

        searchNameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchNameFieldActionPerformed(evt);
            }
        });
        jPanel2.add(searchNameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 60, 120, 25));

        jButton4.setBackground(new java.awt.Color(22, 41, 42));
        jButton4.setForeground(new java.awt.Color(170, 171, 171));
        jButton4.setText("SEARCH");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 60, -1, -1));

        jLabel23.setFont(new java.awt.Font("SimSun", 1, 24)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(170, 171, 171));
        jLabel23.setText("Search Record");
        jPanel2.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 10, -1, -1));

        NameSearchScrollPanel.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        NameSearchScrollPanel.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        NameSearchPanel.setBackground(new java.awt.Color(22, 41, 42));
        NameSearchPanel.setForeground(new java.awt.Color(170, 171, 171));
        NameSearchPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        NameSearchScrollPanel.setViewportView(NameSearchPanel);

        jPanel2.add(NameSearchScrollPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 690, 260));

        SearchTab.addTab("BY NAME", jPanel2);

        jPanel4.setBackground(new java.awt.Color(22, 41, 42));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel27.setForeground(new java.awt.Color(170, 171, 171));
        jLabel27.setText("Name of Jail:");
        jPanel4.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 60, 80, 20));

        jButton7.setBackground(new java.awt.Color(22, 41, 42));
        jButton7.setForeground(new java.awt.Color(170, 171, 171));
        jButton7.setText("SEARCH");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 60, -1, -1));

        jLabel29.setFont(new java.awt.Font("SimSun", 1, 24)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(170, 171, 171));
        jLabel29.setText("Search Record");
        jPanel4.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 10, -1, -1));

        searchJailField.setBackground(new java.awt.Color(170, 171, 171));
        searchJailField.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "            -- Select Jail -- ", "Kot Lakhpat Jail (Lahore)", "District Jail ", "Lahore Camp Jail", "Lahore Adiala Jail", "(Central Jail Rawalpindi)", "Central Jail Gujranwala", "Central Jail Faisalabad", "District Jail Sheikhupura", "District Jail Sialkot", "District Jail Multan", "District Jail Bahawalpur", "Central Prison Karachi", "Malir Jail Women Jail", "Karachi Central Jail", "Hyderabad District Jail", "Sukkur District Jail Larkana", "Central Prison Peshawar", "Haripur Central Jail", "District Jail Dera Ismail Khan", "District Jail Mardan", "Central Jail Quetta", "District Jail Gwadar", "District Jail Khuzdar", "Central Jail Gilgit", "Central Jail Mirpur", "District Jail Muzaffarabad" }));
        searchJailField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchJailFieldActionPerformed(evt);
            }
        });
        jPanel4.add(searchJailField, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 60, 180, 20));

        JailSearchScrollPanel.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        JailSearchScrollPanel.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        JailSearchPanel.setBackground(new java.awt.Color(22, 41, 42));
        JailSearchPanel.setForeground(new java.awt.Color(170, 171, 171));
        JailSearchPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        JailSearchScrollPanel.setViewportView(JailSearchPanel);

        jPanel4.add(JailSearchScrollPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 690, 260));

        SearchTab.addTab("BY JAIL", jPanel4);

        jPanel3.setBackground(new java.awt.Color(22, 41, 42));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel3.add(searchCnicField, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 60, 120, 25));

        jButton5.setBackground(new java.awt.Color(22, 41, 42));
        jButton5.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        jButton5.setForeground(new java.awt.Color(170, 171, 171));
        jButton5.setText("SEARCH");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 60, 80, 20));

        jLabel19.setFont(new java.awt.Font("SimSun", 1, 24)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(170, 171, 171));
        jLabel19.setText("Search Record");
        jPanel3.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 10, -1, -1));

        jLabel31.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(170, 171, 171));
        jLabel31.setText("Enter Criminal's CNIC:");
        jPanel3.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 60, 150, 20));

        jLabel32.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(170, 171, 171));
        jLabel32.setText("JAIL:");
        jPanel3.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 290, 80, 20));

        jLabel33.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(170, 171, 171));
        jLabel33.setText("|");
        jPanel3.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 280, 20, 40));

        jLabel34.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(170, 171, 171));
        jLabel34.setText("CNIC:");
        jPanel3.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 90, 20));

        jLabel35.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(170, 171, 171));
        jLabel35.setText("ADDRESS:");
        jPanel3.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 90, 20));

        jLabel36.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(170, 171, 171));
        jLabel36.setText("DOB:");
        jPanel3.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 200, 80, 20));

        jLabel37.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(170, 171, 171));
        jLabel37.setText("CHARGES:");
        jPanel3.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 90, 20));

        jLabel38.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel38.setForeground(new java.awt.Color(170, 171, 171));
        jLabel38.setText("GENDER:");
        jPanel3.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, 90, 20));

        searchByCnicJail.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        searchByCnicJail.setForeground(new java.awt.Color(170, 171, 171));
        jPanel3.add(searchByCnicJail, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 290, 320, 20));

        jLabel40.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(170, 171, 171));
        jLabel40.setText("-----------------------------------------");
        jPanel3.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 420, 10));

        jLabel41.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel41.setForeground(new java.awt.Color(170, 171, 171));
        jLabel41.setText("-----------------------------------------");
        jPanel3.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 420, 10));

        jLabel42.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(170, 171, 171));
        jLabel42.setText("-----------------------------------------");
        jPanel3.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 420, 10));

        jLabel43.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel43.setForeground(new java.awt.Color(170, 171, 171));
        jLabel43.setText("-----------------------------------------");
        jPanel3.add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 190, 420, 10));

        jLabel44.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(170, 171, 171));
        jLabel44.setText("-----------------------------------------");
        jPanel3.add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, 420, 10));

        jLabel45.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel45.setForeground(new java.awt.Color(170, 171, 171));
        jLabel45.setText("-----------------------------------------");
        jPanel3.add(jLabel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, 420, 10));

        jLabel46.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel46.setForeground(new java.awt.Color(170, 171, 171));
        jLabel46.setText("-----------------------------------------");
        jPanel3.add(jLabel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, 420, 10));

        jLabel47.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel47.setForeground(new java.awt.Color(170, 171, 171));
        jLabel47.setText("-----------------------------------------");
        jPanel3.add(jLabel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, 420, 10));

        jLabel48.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel48.setForeground(new java.awt.Color(170, 171, 171));
        jLabel48.setText("-----------------------------------------");
        jPanel3.add(jLabel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, 420, 10));

        jLabel49.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel49.setForeground(new java.awt.Color(170, 171, 171));
        jLabel49.setText("|");
        jPanel3.add(jLabel49, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 100, 20, 40));

        jLabel50.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel50.setForeground(new java.awt.Color(170, 171, 171));
        jLabel50.setText("|");
        jPanel3.add(jLabel50, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 130, 20, 40));

        jLabel51.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel51.setForeground(new java.awt.Color(170, 171, 171));
        jLabel51.setText("|");
        jPanel3.add(jLabel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 160, 20, 40));

        jLabel52.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel52.setForeground(new java.awt.Color(170, 171, 171));
        jLabel52.setText("|");
        jPanel3.add(jLabel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 190, 20, 40));

        jLabel53.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel53.setForeground(new java.awt.Color(170, 171, 171));
        jLabel53.setText("|");
        jPanel3.add(jLabel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 220, 20, 40));

        jLabel54.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel54.setForeground(new java.awt.Color(170, 171, 171));
        jLabel54.setText("|");
        jPanel3.add(jLabel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 250, 20, 40));

        jLabel55.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel55.setForeground(new java.awt.Color(170, 171, 171));
        jLabel55.setText("NAME:");
        jPanel3.add(jLabel55, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, 90, 20));

        searchByCnicName.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        searchByCnicName.setForeground(new java.awt.Color(170, 171, 171));
        jPanel3.add(searchByCnicName, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 110, 320, 20));

        searchByCnicCnic.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        searchByCnicCnic.setForeground(new java.awt.Color(170, 171, 171));
        jPanel3.add(searchByCnicCnic, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 140, 320, 20));

        searchByCnicAddress.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        searchByCnicAddress.setForeground(new java.awt.Color(170, 171, 171));
        jPanel3.add(searchByCnicAddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 170, 320, 20));

        searchByCnicDob.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        searchByCnicDob.setForeground(new java.awt.Color(170, 171, 171));
        jPanel3.add(searchByCnicDob, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 200, 320, 20));

        searchByCnicCharges.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        searchByCnicCharges.setForeground(new java.awt.Color(170, 171, 171));
        jPanel3.add(searchByCnicCharges, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 230, 320, 20));

        searchByCnicGender.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        searchByCnicGender.setForeground(new java.awt.Color(170, 171, 171));
        jPanel3.add(searchByCnicGender, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 260, 320, 20));

        searchByCnicScrollPanel.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        searchByCnicPanel.setBackground(new java.awt.Color(22, 41, 42));
        searchByCnicScrollPanel.setViewportView(searchByCnicPanel);

        jPanel3.add(searchByCnicScrollPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 110, 230, 220));

        jLabel74.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel74.setForeground(new java.awt.Color(170, 171, 171));
        jLabel74.setText("S-DATE:");
        jPanel3.add(jLabel74, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 80, 20));

        jLabel75.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel75.setForeground(new java.awt.Color(170, 171, 171));
        jLabel75.setText("|");
        jPanel3.add(jLabel75, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 310, 20, 40));

        edate.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        edate.setForeground(new java.awt.Color(170, 171, 171));
        jPanel3.add(edate, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 320, 110, 20));

        jLabel76.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel76.setForeground(new java.awt.Color(170, 171, 171));
        jLabel76.setText("-----------------------------------------");
        jPanel3.add(jLabel76, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 340, 420, 10));

        jLabel77.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel77.setForeground(new java.awt.Color(170, 171, 171));
        jLabel77.setText("|");
        jPanel3.add(jLabel77, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 310, 20, 40));

        jLabel78.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel78.setForeground(new java.awt.Color(170, 171, 171));
        jLabel78.setText("E-DATE:");
        jPanel3.add(jLabel78, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 320, 80, 20));

        sdate.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        sdate.setForeground(new java.awt.Color(170, 171, 171));
        jPanel3.add(sdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 320, 110, 20));

        SearchTab.addTab("BY CNIC", jPanel3);

        Crimirecord.add(SearchTab, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 130, 710, 400));
        SearchTab.getAccessibleContext().setAccessibleName("");

        Bg.setBackground(new java.awt.Color(22, 41, 42));
        Bg.setForeground(new java.awt.Color(153, 153, 153));
        Bg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/Login-Screen-Criminal-management-System.png"))); // NOI18N
        Crimirecord.add(Bg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        getContentPane().add(Crimirecord, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        settingPanel.setMaximumSize(new java.awt.Dimension(960, 540));
        settingPanel.setMinimumSize(new java.awt.Dimension(960, 540));
        settingPanel.setPreferredSize(new java.awt.Dimension(960, 540));
        settingPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        changePassword2.setBackground(new java.awt.Color(22, 41, 42));
        changePassword2.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        changePassword2.setForeground(new java.awt.Color(170, 171, 171));
        changePassword2.setText("Stop Server");
        changePassword2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changePassword2ActionPerformed(evt);
            }
        });
        settingPanel.add(changePassword2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, 240, 40));

        changePassword1.setBackground(new java.awt.Color(22, 41, 42));
        changePassword1.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        changePassword1.setForeground(new java.awt.Color(170, 171, 171));
        changePassword1.setText("Start Server");
        changePassword1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changePassword1ActionPerformed(evt);
            }
        });
        settingPanel.add(changePassword1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 290, 240, 40));

        changePassword.setBackground(new java.awt.Color(22, 41, 42));
        changePassword.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        changePassword.setForeground(new java.awt.Color(170, 171, 171));
        changePassword.setText("Change Password");
        changePassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changePasswordActionPerformed(evt);
            }
        });
        settingPanel.add(changePassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, 240, 40));

        changePassword3.setBackground(new java.awt.Color(22, 41, 42));
        changePassword3.setFont(new java.awt.Font("SimSun", 0, 18)); // NOI18N
        changePassword3.setForeground(new java.awt.Color(170, 171, 171));
        changePassword3.setText("Sign Out");
        changePassword3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changePassword3ActionPerformed(evt);
            }
        });
        settingPanel.add(changePassword3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 430, 240, 40));

        jToggleButton6.setBackground(new java.awt.Color(22, 41, 42));
        jToggleButton6.setForeground(new java.awt.Color(170, 171, 171));
        jToggleButton6.setText("Back");
        jToggleButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton6ActionPerformed(evt);
            }
        });
        settingPanel.add(jToggleButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 70, 20));

        changePasswordPanel.setBackground(new java.awt.Color(22, 41, 42));
        changePasswordPanel.setForeground(new java.awt.Color(170, 171, 171));
        changePasswordPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel71.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        jLabel71.setForeground(new java.awt.Color(170, 171, 171));
        jLabel71.setText("New password");
        changePasswordPanel.add(jLabel71, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 140, 90, -1));

        jLabel72.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        jLabel72.setForeground(new java.awt.Color(170, 171, 171));
        jLabel72.setText("Confirm password");
        changePasswordPanel.add(jLabel72, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 200, 130, -1));

        jLabel73.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        jLabel73.setForeground(new java.awt.Color(170, 171, 171));
        jLabel73.setText("Old password");
        changePasswordPanel.add(jLabel73, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 80, 90, -1));

        jButton14.setBackground(new java.awt.Color(22, 41, 42));
        jButton14.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        jButton14.setForeground(new java.awt.Color(170, 171, 171));
        jButton14.setText("Change password");
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        changePasswordPanel.add(jButton14, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 300, -1, -1));
        changePasswordPanel.add(jPasswordField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 80, 150, -1));
        changePasswordPanel.add(jPasswordField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 150, 150, -1));
        changePasswordPanel.add(jPasswordField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 210, 150, -1));

        settingPanel.add(changePasswordPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 150, 670, 370));

        Bg2.setBackground(new java.awt.Color(22, 41, 42));
        Bg2.setForeground(new java.awt.Color(153, 153, 153));
        Bg2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/Login-Screen-Criminal-management-System.png"))); // NOI18N
        settingPanel.add(Bg2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        getContentPane().add(settingPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        CriminalData.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        CriminalDataScrollPanel.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        CriminalDataScrollPanel.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        CriminalDataPanel.setBackground(new java.awt.Color(15, 28, 29));
        CriminalDataPanel.setForeground(new java.awt.Color(170, 171, 171));
        CriminalDataPanel.setMinimumSize(new java.awt.Dimension(1350, 1350));
        CriminalDataPanel.setPreferredSize(new java.awt.Dimension(1350, 1350));
        CriminalDataPanel.setVerifyInputWhenFocusTarget(false);
        CriminalDataPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        CriminalDataScrollPanel.setViewportView(CriminalDataPanel);

        CriminalData.add(CriminalDataScrollPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 940, 440));

        jToggleButton2.setBackground(new java.awt.Color(22, 41, 42));
        jToggleButton2.setForeground(new java.awt.Color(170, 171, 171));
        jToggleButton2.setText("Back");
        jToggleButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton2ActionPerformed(evt);
            }
        });
        CriminalData.add(jToggleButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 70, 20));

        Bg1.setBackground(new java.awt.Color(22, 41, 42));
        Bg1.setForeground(new java.awt.Color(153, 153, 153));
        Bg1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/Login-Screen-Criminal-management-System.png"))); // NOI18N
        CriminalData.add(Bg1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        getContentPane().add(CriminalData, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        VisitorRecord.setBackground(new java.awt.Color(24, 41, 42));
        VisitorRecord.setMaximumSize(new java.awt.Dimension(960, 540));
        VisitorRecord.setMinimumSize(new java.awt.Dimension(960, 540));
        VisitorRecord.setPreferredSize(new java.awt.Dimension(960, 540));
        VisitorRecord.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel57.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel57.setForeground(new java.awt.Color(170, 171, 171));
        jLabel57.setText("Criminal CNIC");
        VisitorRecord.add(jLabel57, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 440, 190, 20));

        jLabel58.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel58.setForeground(new java.awt.Color(170, 171, 171));
        jLabel58.setText("Visiting Place");
        VisitorRecord.add(jLabel58, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 290, 150, 40));

        jLabel59.setFont(new java.awt.Font("SimSun", 1, 24)); // NOI18N
        jLabel59.setForeground(new java.awt.Color(204, 204, 255));
        jLabel59.setText("Criminal details");
        VisitorRecord.add(jLabel59, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 370, 220, 30));

        jLabel61.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel61.setForeground(new java.awt.Color(170, 171, 171));
        jLabel61.setText("Visitor's cnic");
        VisitorRecord.add(jLabel61, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 230, 180, 20));

        jLabel15.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(170, 171, 171));
        jLabel15.setText("Visitor's number");
        VisitorRecord.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 160, 190, 20));

        jLabel39.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(170, 171, 171));
        jLabel39.setText("Visitor's name");
        VisitorRecord.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 160, 160, 30));

        jLabel20.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(170, 171, 171));
        jLabel20.setText("Criminal name");
        VisitorRecord.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 440, 150, -1));
        VisitorRecord.add(Vnum, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 160, 170, 27));
        VisitorRecord.add(time, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 230, 170, 27));
        VisitorRecord.add(Vcnic, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 230, 170, 27));
        VisitorRecord.add(ccnic, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 440, 170, 27));
        VisitorRecord.add(Vname, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 160, 170, 27));
        VisitorRecord.add(cname, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 440, 170, 27));

        place.setBackground(new java.awt.Color(170, 171, 171));
        place.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "             -- Select Jail -- ", "Kot Lakhpat Jail (Lahore)", "District Jail ", "Lahore Camp Jail", "Lahore Adiala Jail", "(Central Jail Rawalpindi)", "Central Jail Gujranwala", "Central Jail Faisalabad", "District Jail Sheikhupura", "District Jail Sialkot", "District Jail Multan", "District Jail Bahawalpur", "Central Prison Karachi", "Malir Jail Women Jail", "Karachi Central Jail", "Hyderabad District Jail", "Sukkur District Jail Larkana", "Central Prison Peshawar", "Haripur Central Jail", "District Jail Dera Ismail Khan", "District Jail Mardan", "Central Jail Quetta", "District Jail Gwadar", "District Jail Khuzdar", "Central Jail Gilgit", "Central Jail Mirpur", "District Jail Muzaffarabad" }));
        place.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                placeActionPerformed(evt);
            }
        });
        VisitorRecord.add(place, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 300, 180, 20));

        jLabel60.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel60.setForeground(new java.awt.Color(170, 171, 171));
        jLabel60.setText("Time allowed");
        VisitorRecord.add(jLabel60, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 220, 130, 40));

        jButton1.setBackground(new java.awt.Color(24, 41, 42));
        jButton1.setForeground(new java.awt.Color(170, 171, 171));
        jButton1.setText("Save");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        VisitorRecord.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 500, 110, -1));

        jToggleButton4.setBackground(new java.awt.Color(22, 41, 42));
        jToggleButton4.setForeground(new java.awt.Color(170, 171, 171));
        jToggleButton4.setText("Back");
        jToggleButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton4ActionPerformed(evt);
            }
        });
        VisitorRecord.add(jToggleButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 70, 20));

        jLabel56.setBackground(new java.awt.Color(22, 41, 42));
        jLabel56.setForeground(new java.awt.Color(22, 41, 42));
        jLabel56.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/VISITOR-DETAIL.png"))); // NOI18N
        VisitorRecord.add(jLabel56, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        getContentPane().add(VisitorRecord, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        VisitorData.setBackground(new java.awt.Color(24, 41, 42));
        VisitorData.setMaximumSize(new java.awt.Dimension(960, 540));
        VisitorData.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        displayV.setBackground(new java.awt.Color(22, 41, 42));
        displayV.setForeground(new java.awt.Color(170, 171, 171));

        datavisitors.setBackground(new java.awt.Color(22, 41, 42));
        datavisitors.setMaximumSize(new java.awt.Dimension(960, 540));
        datavisitors.setMinimumSize(new java.awt.Dimension(960, 540));
        datavisitors.setPreferredSize(new java.awt.Dimension(960, 540));
        datavisitors.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        displayV.setViewportView(datavisitors);

        VisitorData.add(displayV, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 150, 960, 390));

        jToggleButton7.setBackground(new java.awt.Color(22, 41, 42));
        jToggleButton7.setForeground(new java.awt.Color(170, 171, 171));
        jToggleButton7.setText("Back");
        jToggleButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton7ActionPerformed(evt);
            }
        });
        VisitorData.add(jToggleButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 70, 20));

        jLabel87.setBackground(new java.awt.Color(22, 41, 42));
        jLabel87.setForeground(new java.awt.Color(22, 41, 42));
        jLabel87.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/VISITOR-DETAIL.png"))); // NOI18N
        VisitorData.add(jLabel87, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        getContentPane().add(VisitorData, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        crimestats.setFocusTraversalPolicyProvider(true);
        crimestats.setMaximumSize(new java.awt.Dimension(960, 540));
        crimestats.setMinimumSize(new java.awt.Dimension(960, 540));
        crimestats.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        crime1.setBackground(new java.awt.Color(22, 41, 42));
        crime1.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        crime1.setForeground(new java.awt.Color(170, 171, 171));
        crime1.setText("Burglary");
        crime1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        crime1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                crime1ActionPerformed(evt);
            }
        });
        crimestats.add(crime1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 120, 190, 30));

        crime2.setBackground(new java.awt.Color(22, 41, 42));
        crime2.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        crime2.setForeground(new java.awt.Color(170, 171, 171));
        crime2.setText("Hurt");
        crime2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        crime2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                crime2ActionPerformed(evt);
            }
        });
        crimestats.add(crime2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 160, 190, 30));

        crime3.setBackground(new java.awt.Color(22, 41, 42));
        crime3.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        crime3.setForeground(new java.awt.Color(170, 171, 171));
        crime3.setText("Punjab Crime Profile");
        crime3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        crime3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                crime3ActionPerformed(evt);
            }
        });
        crimestats.add(crime3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 200, 190, 30));

        crime4.setBackground(new java.awt.Color(22, 41, 42));
        crime4.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        crime4.setForeground(new java.awt.Color(170, 171, 171));
        crime4.setText("Kidnapping/Abduction");
        crime4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        crime4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                crime4ActionPerformed(evt);
            }
        });
        crimestats.add(crime4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 240, 190, 30));

        crime5.setBackground(new java.awt.Color(22, 41, 42));
        crime5.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        crime5.setForeground(new java.awt.Color(170, 171, 171));
        crime5.setText("Local and special laws");
        crime5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        crime5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                crime5ActionPerformed(evt);
            }
        });
        crimestats.add(crime5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 280, 190, 30));

        crime6.setBackground(new java.awt.Color(22, 41, 42));
        crime6.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        crime6.setForeground(new java.awt.Color(170, 171, 171));
        crime6.setText("Miscellaneous");
        crime6.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        crime6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                crime6ActionPerformed(evt);
            }
        });
        crimestats.add(crime6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 320, 190, 30));

        crime7.setBackground(new java.awt.Color(22, 41, 42));
        crime7.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        crime7.setForeground(new java.awt.Color(170, 171, 171));
        crime7.setText("Motor Vehicle Theft");
        crime7.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        crime7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                crime7ActionPerformed(evt);
            }
        });
        crimestats.add(crime7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 360, 190, 30));

        crime8.setBackground(new java.awt.Color(22, 41, 42));
        crime8.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        crime8.setForeground(new java.awt.Color(170, 171, 171));
        crime8.setText("Murder");
        crime8.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        crime8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                crime8ActionPerformed(evt);
            }
        });
        crimestats.add(crime8, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 400, 190, 30));

        crime9.setBackground(new java.awt.Color(22, 41, 42));
        crime9.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        crime9.setForeground(new java.awt.Color(170, 171, 171));
        crime9.setText("Robbery");
        crime9.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        crime9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                crime9ActionPerformed(evt);
            }
        });
        crimestats.add(crime9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 480, 190, 30));

        crime10.setBackground(new java.awt.Color(22, 41, 42));
        crime10.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        crime10.setForeground(new java.awt.Color(170, 171, 171));
        crime10.setText("Rape");
        crime10.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        crime10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                crime10ActionPerformed(evt);
            }
        });
        crimestats.add(crime10, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 440, 190, 30));

        robbery.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/10.png"))); // NOI18N
        crimestats.add(robbery, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 120, 570, 400));

        rape.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/9.png"))); // NOI18N
        crimestats.add(rape, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 120, 570, 400));

        murder.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/8.png"))); // NOI18N
        crimestats.add(murder, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 120, 570, 400));

        motortheft.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/7.png"))); // NOI18N
        crimestats.add(motortheft, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 120, 570, 400));

        miscel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/6.png"))); // NOI18N
        crimestats.add(miscel, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 120, 570, 400));

        locallaws.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/5.png"))); // NOI18N
        crimestats.add(locallaws, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 120, 570, 400));

        kidnapping.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/4.png"))); // NOI18N
        crimestats.add(kidnapping, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 120, 570, 400));

        PunjabCP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/3.png"))); // NOI18N
        crimestats.add(PunjabCP, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 120, 570, 400));

        hurt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/2.png"))); // NOI18N
        crimestats.add(hurt, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 120, 570, 400));

        burglary.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/1.png"))); // NOI18N
        crimestats.add(burglary, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 120, 570, 400));

        jToggleButton3.setBackground(new java.awt.Color(22, 41, 42));
        jToggleButton3.setForeground(new java.awt.Color(170, 171, 171));
        jToggleButton3.setText("Back");
        jToggleButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton3ActionPerformed(evt);
            }
        });
        crimestats.add(jToggleButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 70, 20));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/crime-Stat.png"))); // NOI18N
        crimestats.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, -1));

        getContentPane().add(crimestats, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        Menu.setMaximumSize(new java.awt.Dimension(960, 540));
        Menu.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                MenuAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        Menu.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        criminalrec.setBackground(new java.awt.Color(22, 41, 42));
        criminalrec.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        criminalrec.setForeground(new java.awt.Color(170, 171, 171));
        criminalrec.setText("Criminal records");
        criminalrec.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        criminalrec.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        criminalrec.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                criminalrecActionPerformed(evt);
            }
        });
        Menu.add(criminalrec, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 440, 130, 30));

        visitor.setBackground(new java.awt.Color(22, 41, 42));
        visitor.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        visitor.setForeground(new java.awt.Color(170, 171, 171));
        visitor.setText("Visitor's record");
        visitor.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        visitor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                visitorActionPerformed(evt);
            }
        });
        Menu.add(visitor, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 440, 130, 30));

        crimestat.setBackground(new java.awt.Color(22, 41, 42));
        crimestat.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        crimestat.setForeground(new java.awt.Color(170, 171, 171));
        crimestat.setText("Crime Stats");
        crimestat.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        crimestat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                crimestatActionPerformed(evt);
            }
        });
        Menu.add(crimestat, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 440, 130, 30));

        criminaldata.setBackground(new java.awt.Color(22, 41, 42));
        criminaldata.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        criminaldata.setForeground(new java.awt.Color(170, 171, 171));
        criminaldata.setText("Criminal's Data");
        criminaldata.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        criminaldata.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                criminaldataActionPerformed(evt);
            }
        });
        Menu.add(criminaldata, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 440, 130, 30));

        setting.setBackground(new java.awt.Color(22, 41, 42));
        setting.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        setting.setForeground(new java.awt.Color(170, 171, 171));
        setting.setText("Settings");
        setting.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        setting.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                settingActionPerformed(evt);
            }
        });
        Menu.add(setting, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 440, 130, 30));

        displayvisitor.setBackground(new java.awt.Color(22, 41, 42));
        displayvisitor.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        displayvisitor.setForeground(new java.awt.Color(170, 171, 171));
        displayvisitor.setText("Visitor's Data");
        displayvisitor.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        displayvisitor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                displayvisitorActionPerformed(evt);
            }
        });
        Menu.add(displayvisitor, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 440, 130, 30));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/modern-desktop-background-geometric-blue-design-vector/handcuffs-png-40823.png"))); // NOI18N
        Menu.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 110, 470, 290));

        BGimage.setBackground(new java.awt.Color(22, 41, 42));
        BGimage.setForeground(new java.awt.Color(170, 171, 171));
        BGimage.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/Login-Screen-Criminal-management-System.png"))); // NOI18N
        Menu.add(BGimage, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        getContentPane().add(Menu, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        pack();
    }// </editor-fold>//GEN-END:initComponents
private Stack<String> messageStack = new Stack<>();
private Thread serverThread;
private volatile boolean running;
private void playSound(String soundFilePath) {
    try {
        AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File(soundFilePath));
        Clip clip = AudioSystem.getClip();
        clip.open(audioInputStream);
        clip.start();
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error playing sound: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
private void startServer(Boolean var) {
    if (var) {
        running = true;
        serverThread = new Thread(this::Server);
        serverThread.start();
    } else {
        running = false;
        if (serverThread != null) {
            try {
                serverThread.join();
            } catch (InterruptedException e) {
                JOptionPane.showMessageDialog(null, "Error stopping server thread. " + e);
            }
        }
    }
}
private JTextArea textArea; 
private void Server() {
        ServerSocket serverSocket = null;
        try {
            serverSocket = new ServerSocket(1234);
//            JOptionPane.showMessageDialog(null, "Server started on port 1234.");

            // Initialize the JTextArea and add it to the serverNotification panel
            textArea = new JTextArea();
            textArea.setEditable(false);
            textArea.setFont(new Font("simsun", Font.PLAIN, 16));
            textArea.setForeground(new Color(171, 170, 170));
            textArea.setBackground(new Color(24,41,42));
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);

            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setBounds(0, 0, 310, 460);
            serverNotification.setLayout(null);
            serverNotification.setBackground(new Color(24,41,42));
            serverNotification.add(scrollPane);
            int a = 0;
            while (running) {
                try {
                    serverSocket.setSoTimeout(1000);  // Set timeout for accept() method to check running flag periodically
                    Socket s = serverSocket.accept();
                    DataInputStream dt = new DataInputStream(s.getInputStream());
                    String message = dt.readUTF();
                    messageStack.push(message);  // Push the message onto the stack
                    updateServerNotification();  // Update the server notification panel
                    notificationCounter.setText(""+messageStack.size());
                    if(a < messageStack.size()){
                        playSound("D:\\5th semester\\Advance computer programming\\Criminal Management System\\CriminalRecordSystem\\src\\IMAGES\\sound.wav");
                        a++;
                    }
                    s.close();  // Close the client socket after handling the message
                } catch (SocketTimeoutException e) {
                    // Timeout to check the running condition
                } catch (IOException e) {
                    if (!running) {
                        JOptionPane.showMessageDialog(null, "Server stopped.");
                        break;
                    }
                    JOptionPane.showMessageDialog(null, "ERROR CONNECTING. " + e);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Could not start server. " + e);
        } finally {
            try {
                if (serverSocket != null && !serverSocket.isClosed()) {
                    serverSocket.close();
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Error closing server socket. " + e);
            }
        }
    }

    private void updateServerNotification() {
        // Clear the text area
        textArea.setText("");

        // Append each message in the stack to the text area
        for (String message : messageStack) {
            textArea.append(message + "\n\n");
        }

        // Scroll to the bottom of the text area
        textArea.setCaretPosition(textArea.getDocument().getLength());
    }
    public void displaySavedData(Connection conn, String query, JPanel panel) {
    try {
        
        String sql = query;

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            
            panel.removeAll();
            panel.setLayout(null); 
            int yPosition = 20; 
            int lineHeight = 25; 
            
           
            addLabelToPanel(panel, "CNIC", 45, yPosition, 100, 25);
            addLabelToPanel(panel, "NAME", 160, yPosition, 100, 25);
            addLabelToPanel(panel, "GENDER", 350, yPosition, 200, 25);
            addLabelToPanel(panel, "DOB", 450, yPosition, 200, 25);
            addLabelToPanel(panel, "Address", 600, yPosition, 200, 25);
            addLabelToPanel(panel, "OFFENSE", 800, yPosition, 150, 25);
            addLabelToPanel(panel, "JAIL", 900, yPosition, 100, 25);
            addLabelToPanel(panel, "START-DATE", 1150, yPosition, 200, 25);
            addLabelToPanel(panel, "END-DATE", 1300, yPosition, 200, 25);
            yPosition += lineHeight;
            
            while (rs.next()) {
                String cnic = rs.getString("Cnic");
                String name = rs.getString("Name");
                String gender = rs.getString("gender");
                String dob = rs.getString("dob");
                String address = rs.getString("address");
                String offense = rs.getString("noOfCharges");
                String jail = rs.getString("Jail");
                String sDate = rs.getString("startingdate");
                String eDate = rs.getString("endingdate");
                
                
                if (name == null) name = "N/A";
                if (cnic == null) cnic = "N/A";
                if (dob == null) dob = "N/A";
                if (address == null) address = "N/A";
                if (gender == null) gender = "N/A";
                if (offense == null) offense = "N/A";
                if (jail == null) jail = "N/A";
                 if (sDate == null) sDate = "N/A";  
                 if (eDate == null) eDate = "N/A";
                
                // Create labels for each piece of data and add them to the panel
                addLabelToPanel(panel, cnic, 10, yPosition, 170, 25);
                addLabelToPanel(panel, name, 140, yPosition, 220, 25);
                addLabelToPanel(panel, gender, 350, yPosition, 200, 25);
                addLabelToPanel(panel, dob, 450, yPosition, 150, 25);
                addLabelToPanel(panel, address, 600, yPosition, 200, 25);
                addLabelToPanel(panel, offense, 800, yPosition, 150, 25);
                addLabelToPanel(panel, jail,900, yPosition, 350, 25);
                 addLabelToPanel(panel, sDate,1150, yPosition, 350, 25); 
                 addLabelToPanel(panel, eDate,1300, yPosition, 350, 25);
                
                yPosition += lineHeight; // Move to the next row
            }
            
            // Revalidate and repaint the panel to reflect changes
            panel.revalidate();
            panel.repaint();
            
            // Close ResultSet and PreparedStatement
            rs.close();
        }

    } catch (SQLException e) {
        System.err.println("Error fetching data: " + e.getMessage());
    }
}
    
/**************
********************
VALIDATION FUNCTIONS***********
********************
**************/
public static boolean isNumeric(String input) {
       // Regular expression that matches strings containing only digits (0-9)
       String regex = "^[0-9]+$";
       return input.matches(regex);
}
 
public static boolean isValidDateFormat(String date) {
    // Define a regular expression for dd/mm/yyyy format
    String regex = "\\d{2}/\\d{2}/\\d{4}";
    return date.matches(regex);
}

public static boolean isValidDate(String date) {
    // Specify the date format
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    try {
        // Parse the input date
        LocalDate.parse(date, formatter);
        return true;
    } catch (DateTimeParseException e) {
        return false;
    }
}
public static boolean isAlphabetic(String input) {
    // Regular expression that matches strings containing only alphabets (both lowercase and uppercase)
    String regex = "^[a-zA-Z ]*$";
    return input.matches(regex);
}
    private void criminaldataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_criminaldataActionPerformed
         Crimirecord.setVisible(false);
        CriminalData.setVisible(true);
        crimestats.setVisible(false);
        CriminalDataPanel.setVisible(true);
        CriminalDataScrollPanel.setVisible(true);
         Menu.setVisible(false);
        chargesFrame.setVisible(false);
       
            String name = searchNameField.getText(); // Assuming cnicField is a JTextField for CNIC input

        Connection conn = null;
        try {
            // Establish database connection
            String url = "jdbc:mysql://localhost:3306/mysql";
            String user = "root";
            String password = "1234";
            conn = DriverManager.getConnection(url, user, password);
            // Call displaySavedData method with the provided CNIC
            String query = "SELECT * FROM criminal";
            displaySavedData(conn, query, CriminalDataPanel);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error connecting to database: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            // Close the database connection
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }

    }//GEN-LAST:event_criminaldataActionPerformed

    private void settingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_settingActionPerformed
        crimestats.setVisible(false);
        settingPanel.setVisible(true);
        Menu.setVisible(false);
      
        changePasswordPanel.setVisible(false);
    }//GEN-LAST:event_settingActionPerformed

    private void visitorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_visitorActionPerformed
      Menu.setVisible(false);
        VisitorRecord.setVisible(true);
    
    }//GEN-LAST:event_visitorActionPerformed

    private void criminalrecActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_criminalrecActionPerformed
        Menu.setVisible(false);
        addRecord.setVisible(false);
        EditPanel.setVisible(false);
      SearchTab.setVisible(false);
      DeletePanel.setVisible(false);
        Crimirecord.setVisible(true);
        crimestats.setVisible(false);
       
    }//GEN-LAST:event_criminalrecActionPerformed

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed
       EditPanel.setVisible(false);
       addRecord.setVisible(false);
       DeletePanel.setVisible(false);
       SearchTab.setVisible(true);     
       
    }//GEN-LAST:event_searchActionPerformed
// Please Push
    private void crimestatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_crimestatActionPerformed

 Menu.setVisible(false);
        crimestats.setVisible(true);
         burglary.setVisible(false);
       hurt.setVisible(false);
       PunjabCP.setVisible(false);
       kidnapping.setVisible(false);
       locallaws.setVisible(false);
       miscel.setVisible(false);
       motortheft.setVisible(false);
       murder.setVisible(false);
       rape.setVisible(false);
       robbery.setVisible(false); 

    }//GEN-LAST:event_crimestatActionPerformed

    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed
        EditPanel.setVisible(false);
        SearchTab.setVisible(false);
        DeletePanel.setVisible(false);
        addRecord.setVisible(true);
    }//GEN-LAST:event_addActionPerformed

    private void fullNameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fullNameFieldActionPerformed
        
    }//GEN-LAST:event_fullNameFieldActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
         EditPanel.setVisible(false);
       addRecord.setVisible(false);
       SearchTab.setVisible(false);
       DeletePanel.setVisible(true);
    }//GEN-LAST:event_deleteActionPerformed

    private void jToggleButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton1ActionPerformed
        Crimirecord.setVisible(false);
        Menu.setVisible(true);
    }//GEN-LAST:event_jToggleButton1ActionPerformed

    private void editActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editActionPerformed
        addRecord.setVisible(false);
        EditPanel.setVisible(true);
        editMainPanel.setVisible(false);
        editEnterCnic.setVisible(true);
        changeCharge.setVisible(false);
        changeJail.setVisible(false);
        changeAddress.setVisible(false);
        editJailDate.setVisible(false);
        editName.setVisible(false);
    }//GEN-LAST:event_editActionPerformed

    private void deleteRecordFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteRecordFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_deleteRecordFieldActionPerformed
public void deleteRecordByCNIC(Connection connection, String cnic) throws SQLException {
    // SQL DELETE statements with parameter placeholders
    String deleteChargesSql = "DELETE FROM charges WHERE Ccnic = ?";
    String deleteCriminalSql = "DELETE FROM criminal WHERE cnic = ?";

    // Use try-with-resources to ensure the PreparedStatements are closed properly
    try (PreparedStatement deleteChargesStmt = connection.prepareStatement(deleteChargesSql);
         PreparedStatement deleteCriminalStmt = connection.prepareStatement(deleteCriminalSql)) {

        // Set the CNIC parameter for both PreparedStatements
        deleteChargesStmt.setString(1, cnic);
        deleteCriminalStmt.setString(1, cnic);

        // Execute the delete operation for charges first
        int chargesRowsAffected = deleteChargesStmt.executeUpdate();
        
        // Execute the delete operation for criminal record
        int criminalRowsAffected = deleteCriminalStmt.executeUpdate();

        // Check if any rows were deleted in the criminal table
        if (criminalRowsAffected > 0) {
            JOptionPane.showMessageDialog(null, "Record with CNIC " + cnic + " and related charges deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "No record found with CNIC " + cnic + ". No deletion performed.", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    } catch (SQLException e) {
        // Handle any SQL exceptions
        System.err.println("Error deleting record with CNIC " + cnic + ": " + e.getMessage());
        throw e; // Rethrow the exception or handle it based on your application's needs
    }
}
    private void deleteRecordButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteRecordButtonActionPerformed
            String cnic = deleteRecordField.getText();
    Connection conn = null;
    try {
        String url = "jdbc:mysql://localhost:3306/mysql";
        String user = "root";
        String password = "1234";
        conn = DriverManager.getConnection(url, user, password);
        deleteRecordByCNIC(conn, cnic);
    } catch (SQLException ex) {
        Logger.getLogger(HomePanel.class.getName()).log(Level.SEVERE, null, ex);
        JOptionPane.showMessageDialog(null, "Error deleting record: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    } finally {
        // Ensure the connection is closed after the operation
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(HomePanel.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, "Error closing connection: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    deleteRecordField.setText("");
    }//GEN-LAST:event_deleteRecordButtonActionPerformed

    private void SaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveActionPerformed
        String name = fullNameField.getText();
       
        String dob = DOBField.getText();
        String address = addressField.getText();
        String cnic = cnicField.getText();
        String gender;
        String jail = (String) Jail.getSelectedItem();
        String StartDate = startingdate.getText();
        String EndingDate = endingdate.getText();
        if (!isNumeric(cnic)) {
                JOptionPane.showMessageDialog(null, "CNIC should only be in numbers.");
                return;
        }
        if (!isAlphabetic(name)) {
                JOptionPane.showMessageDialog(null, "NAME should only contains alphabets.");
                return;
        }
        if (StartDate == null||EndingDate == null || dob == null) {
            // User canceled input dialog
            JOptionPane.showMessageDialog(null, "Operation canceled.", "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        if (isValidDateFormat(dob)) {
            if (isValidDate(dob)) {
               // JOptionPane.showMessageDialog(null, "Valid date: " + dob, "Information", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid date: " + dob, "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } else {
            JOptionPane.showMessageDialog(null, "Invalid date format. Please use dd/mm/yyyy.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (isValidDateFormat(EndingDate)) {
            if (isValidDate(EndingDate)) {
                //JOptionPane.showMessageDialog(null, "Valid date: " + EndingDate, "Information", JOptionPane.INFORMATION_MESSAGE);
           
            } else {
                JOptionPane.showMessageDialog(null, "Invalid date: " + EndingDate, "Error", JOptionPane.ERROR_MESSAGE);
            return;
            }
        } else {
            JOptionPane.showMessageDialog(null, "Invalid date format. Please use dd/mm/yyyy.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
        }
        
        if (isValidDateFormat(StartDate)) {
            if (isValidDate(StartDate)) {
               // JOptionPane.showMessageDialog(null, "Valid date: " + StartDate, "Information", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid date: " + StartDate, "Error", JOptionPane.ERROR_MESSAGE);
             return;
            }
        } else {
            JOptionPane.showMessageDialog(null, "Invalid date format. Please use dd/mm/yyyy.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
        }
        
        if(name.equals("") || dob.equals("") || address.equals("") || cnic.equals("")){
            JOptionPane.showMessageDialog(this, "Please Fill all Fields");
            return;
        }
        if(maleRadioButton.isSelected() == true){
            gender = "Male";
        }else if(femaleRadioButton.isSelected() == true){
            gender = "Female";
        }else{
            JOptionPane.showMessageDialog(this, "Please select a gender.", "Gender Selection", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            // Establish database connection
            String url = "jdbc:mysql://localhost:3306/mysql";
            String user = "root";
            String password = "1234";
            conn = DriverManager.getConnection(url, user, password);

            // SQL insert statement
            String sql = "INSERT INTO criminal (name, dob, address, cnic, gender, noOfCharges, Jail,startingdate, endingdate) VALUES (?, ?, ?, ?, ?, ?, ?, ? ,?)";
            pstmt = conn.prepareStatement(sql);

            // Set parameters for the prepared statement
            pstmt.setString(1, name);
            pstmt.setString(2, dob);
            pstmt.setString(3, address);
            pstmt.setString(4, cnic);
            pstmt.setString(5, gender);
            pstmt.setInt(6, addI);
            pstmt.setString(7, jail);
            pstmt.setString(8, StartDate);
            pstmt.setString(9,EndingDate);
            // Execute the insert statement
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " row(s) inserted.");

            // Optionally show success message
            JOptionPane.showMessageDialog(this, "Data saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            // Clear input fields after successful insertion
            fullNameField.setText("");
            DOBField.setText("");
            addressField.setText("");
            cnicField.setText("");
            maleRadioButton.setSelected(false);
            femaleRadioButton.setSelected(false);
            endingdate.setText("");
            startingdate.setText("");
            Jail.setSelectedItem(null);
            
           // displaySavedData(conn);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error saving data: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            // Close PreparedStatement and Connection
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                System.err.println("Error closing resources: " + e.getMessage());
            }
        }
        
        /************
        CHARGES TABLE
        *************/
        for(int i=0; i<addI; i++)
        {
            try {
            // Establish database connection
            String url = "jdbc:mysql://localhost:3306/mysql";
            String user = "root";
            String password = "1234";
            conn = DriverManager.getConnection(url, user, password);

            // SQL insert statement
            String sql = "INSERT INTO charges (Ccnic, offense, offenseDate, offenseLocation, penalty) VALUES (?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);

            // Set parameters for the prepared statement
            pstmt.setString(1, cnic);
            pstmt.setString(2, addCriminal.charge[i].Offense);
            pstmt.setString(3, addCriminal.charge[i].OffenseDate);
            pstmt.setString(4, addCriminal.charge[i].OffenseLocation);
            pstmt.setString(5, addCriminal.charge[i].penalty);
            

            // Execute the insert statement
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " row(s) inserted.");
            JOptionPane.showMessageDialog(this, "Charges Data saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error saving charges data: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            } finally {
                // Close PreparedStatement and Connection
                try {
                    if (pstmt != null) {
                        pstmt.close();
                    }
                    if (conn != null) {
                        conn.close();
                    }
                } catch (SQLException e) {
                    System.err.println("Error closing resources: " + e.getMessage());
                }
            }
        }
        
        addCriminal = null;
        addI = 0;
    }//GEN-LAST:event_SaveActionPerformed
private void displaySavedData(Connection conn, String cnic) {
    try {
        // SQL query to fetch criminal and charges data based on CNIC
        String sql = "SELECT * FROM criminal c INNER JOIN charges ch ON c.cnic = ch.Ccnic WHERE c.cnic = ?";

        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, cnic); // Set the CNIC parameter

        ResultSet rs = pstmt.executeQuery();

        // Print column headers
        System.out.println("Name\tDOB\tAddress\tCNIC\tGender\tOffense\tOffense Date\tOffense Location\tPenalty");
        searchByCnicPanel.removeAll();
        searchByCnicPanel.setLayout(new BoxLayout(searchByCnicPanel, BoxLayout.Y_AXIS));
        // Iterate through the result set and print each row
        while (rs.next()) {
            String name = rs.getString("name");
            String dob = rs.getString("dob");
            String address = rs.getString("address");
            String gender = rs.getString("gender");
            String offense = rs.getString("offense");
            String offenseDate = rs.getString("offenseDate");
            String offenseLocation = rs.getString("offenseLocation");
            String penalty = rs.getString("penalty");
            int charges = rs.getInt("noOfCharges");
            String jail = rs.getString("Jail");
            String stDate = rs.getString("startingdate");
               String enDate = rs.getString("endingdate");
            searchByCnicName.setText(name);
            searchByCnicDob.setText(dob);
            searchByCnicAddress.setText(address);
            searchByCnicGender.setText(gender);
            searchByCnicCnic.setText(cnic);
            searchByCnicCharges.setText(""+charges);
            searchByCnicJail.setText(jail);
            sdate.setText(stDate);
            edate.setText(enDate);
            Color color = new Color(171,170,170);
            Font simsun = new Font("simsun",0,16);
            
            JLabel offenseLabel = new JLabel("Offense: " + offense);
            JLabel offenseDateLabel = new JLabel("Offense Date: " + offenseDate);
            JLabel offenseLocationLabel = new JLabel("Offense Location: " + offenseLocation);
            JLabel penaltyLabel = new JLabel("Penalty: " + penalty);
            JLabel line = new JLabel("----------------");
            
            offenseLabel.setForeground(color);
            offenseLabel.setFont(simsun);
            offenseDateLabel.setForeground(color);
            offenseDateLabel.setFont(simsun);
            offenseLocationLabel.setForeground(color);
            offenseLocationLabel.setFont(simsun);
            penaltyLabel.setForeground(color);
            penaltyLabel.setFont(simsun);
            line.setForeground(color);
            line.setFont(simsun);
            // Add the labels to the searchByCnicPanel
            searchByCnicPanel.add(offenseLabel);
            searchByCnicPanel.add(offenseDateLabel);
            searchByCnicPanel.add(offenseLocationLabel);
            searchByCnicPanel.add(penaltyLabel);
            searchByCnicPanel.add(line);
            searchByCnicPanel.add(Box.createRigidArea(new Dimension(0, 10))); // Add space between e
            
        }
        searchByCnicPanel.revalidate();
        searchByCnicPanel.repaint();
        // Close ResultSet and PreparedStatement
        rs.close();
        pstmt.close();

    } catch (SQLException e) {
        System.err.println("Error fetching data: " + e.getMessage());
    }
}

    private void chargesAddButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chargesAddButtonActionPerformed
        
        chargesFrame.setVisible(true);
        
    }//GEN-LAST:event_chargesAddButtonActionPerformed

    private void chargesAddNewButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chargesAddNewButtonActionPerformed
            if(OffenseField.getSelectedItem().equals("") || OffenseDateField.getText().equals("") || OffenseLocationField.getText().equals("") || PenaltyField.getText().equals("")){
            JOptionPane.showMessageDialog(this, "Fill all the input Fields");
            return;
        }
        addCriminal.charge[addI].Offense = (String) OffenseField.getSelectedItem();
        addCriminal.charge[addI].OffenseDate = OffenseDateField.getText();
        addCriminal.charge[addI].OffenseLocation = OffenseLocationField.getText();
        addCriminal.charge[addI].penalty = PenaltyField.getText();
        if (addCriminal.charge[addI].OffenseDate == null) {
            // User canceled input dialog
            JOptionPane.showMessageDialog(null, "Operation canceled.", "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        if (!isAlphabetic(addCriminal.charge[addI].OffenseLocation)||!isAlphabetic(addCriminal.charge[addI].penalty = PenaltyField.getText())) {
                JOptionPane.showMessageDialog(null, "The input string contains characters other than alphabets.");
                return;
        } 
        if (isValidDateFormat(addCriminal.charge[addI].OffenseDate)) {
            if (isValidDate(addCriminal.charge[addI].OffenseDate)) {
              //  JOptionPane.showMessageDialog(null, "Valid date: " + addCriminal.charge[addI].OffenseDate, "Information", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid date: " + addCriminal.charge[addI].OffenseDate, "Error", JOptionPane.ERROR_MESSAGE);
             return;
            }
        } else {
            JOptionPane.showMessageDialog(null, "Invalid date format. Please use dd/mm/yyyy.", "Error", JOptionPane.ERROR_MESSAGE);
         return;
        }
        addCriminal.setNoc(addI + 1);
        addI++;
        chargesFrame.setVisible(false);
        OffenseField.setSelectedItem(null);
        OffenseDateField.setText("");
        OffenseLocationField.setText("");
        PenaltyField.setText("");
        
        
        
    }//GEN-LAST:event_chargesAddNewButtonActionPerformed

    private void femaleRadioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_femaleRadioButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_femaleRadioButtonActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
          
    String cnic = searchCnicField.getText().trim(); // Assuming cnicField is a JTextField for CNIC input

    if (cnic.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter a CNIC to search.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    Connection conn = null;
    try {
        // Establish database connection
        String url = "jdbc:mysql://localhost:3306/mysql";
        String user = "root";
        String password = "1234";
        conn = DriverManager.getConnection(url, user, password);

        // Call displaySavedData method with the provided CNIC
        displaySavedData(conn, cnic);

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error connecting to database: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    } finally {
        // Close the database connection
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
    String name = searchNameField.getText(); // Assuming cnicField is a JTextField for CNIC input

        if (name.equals("")) {
            JOptionPane.showMessageDialog(this, "Please select Jail to search.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Connection conn = null;
        try {
            // Establish database connection
            String url = "jdbc:mysql://localhost:3306/mysql";
            String user = "root";
            String password = "1234";
            conn = DriverManager.getConnection(url, user, password);

            // Call displaySavedData method with the provided CNIC
            String query = "SELECT * FROM criminal c  WHERE c.name LIKE ?";
            displaySavedDataJail(conn, name, query, NameSearchPanel);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error connecting to database: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            // Close the database connection
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
        
    }//GEN-LAST:event_jButton4ActionPerformed

    private void searchNameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchNameFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchNameFieldActionPerformed

    private void JailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JailActionPerformed
public void displaySavedDataJail(Connection conn, String j, String query, JPanel panel) {
    try {
        // SQL query to fetch criminal and charges data based on CNIC
        String sql = query;

        String jailPattern = "%" + j + "%";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, jailPattern); // Set the CNIC parameter

        ResultSet rs = pstmt.executeQuery();

        // Clear the JailSearchPanel before adding new data
        panel.removeAll();
        panel.setLayout(null); // Use absolute positioning
        int yPosition = 20; // Initial y position for the first row of data
        int lineHeight = 25; // Height of each row

        // Add column headers
        addLabelToPanel(panel, "CNIC", 45, yPosition, 100, 25);
        addLabelToPanel(panel, "NAME", 220, yPosition, 100, 25);
        addLabelToPanel(panel, "GENDER", 350, yPosition, 200, 25);
        addLabelToPanel(panel, "OFFENSE", 440, yPosition, 150, 25);
//        addLabelToPanel(JailSearchPanel, "Gender", 600, yPosition, 100, 25);
//        addLabelToPanel(JailSearchPanel, "Offense", 710, yPosition, 100, 25);
//        addLabelToPanel(JailSearchPanel, "Offense Date", 820, yPosition, 100, 25);
//        addLabelToPanel(JailSearchPanel, "Offense Location", 930, yPosition, 150, 25);
//        addLabelToPanel(JailSearchPanel, "Penalty", 1090, yPosition, 100, 25);
        addLabelToPanel(panel, "JAIL", 560, yPosition, 100, 25);
        
        yPosition += lineHeight; // Move to the next row

        // Iterate through the result set and add each row's data to the JailSearchPanel
        while (rs.next()) {
            String name = rs.getString("Name");
            String cnic = rs.getString("Cnic");
//            String dob = rs.getString("dob");
//            String address = rs.getString("address");
            String gender = rs.getString("gender");
            String offense = rs.getString("noOfCharges");
//            String offenseDate = rs.getString("offenseDate");
//            String offenseLocation = rs.getString("offenseLocation");
//            String penalty = rs.getString("penalty");
            String jail = rs.getString("Jail");

            if (name == null) name = "N/A";
            if (cnic == null) cnic = "N/A";
//            if (dob == null) dob = "N/A";
//            if (address == null) address = "N/A";
            if (gender == null) gender = "N/A";
            if (offense == null) offense = "N/A";
//            if (offenseDate == null) offenseDate = "N/A";
//            if (offenseLocation == null) offenseLocation = "N/A";
//            if (penalty == null) penalty = "N/A";
            if (jail == null) jail = "N/A";

            // Create labels for each piece of data and add them to the panel
            addLabelToPanel(panel, cnic, 10, yPosition, 170, 25);
            addLabelToPanel(panel, name, 140, yPosition, 220, 25);
            addLabelToPanel(panel, gender, 350, yPosition, 200, 25);
            addLabelToPanel(panel, offense, 460, yPosition, 150, 25);
//            addLabelToPanel(JailSearchPanel, gender, 600, yPosition, 100, 25);
//            addLabelToPanel(JailSearchPanel, offense, 710, yPosition, 100, 25);
//            addLabelToPanel(JailSearchPanel, offenseDate, 820, yPosition, 100, 25);
//            addLabelToPanel(JailSearchPanel, offenseLocation, 930, yPosition, 150, 25);
//            addLabelToPanel(JailSearchPanel, penalty, 1090, yPosition, 100, 25);
            addLabelToPanel(panel, jail, 520, yPosition, 150, 25);

            yPosition += lineHeight; // Move to the next row
        }

        // Revalidate and repaint the panel to reflect changes
        panel.revalidate();
        panel.repaint();

        // Close ResultSet and PreparedStatement
        rs.close();
        pstmt.close();

    } catch (SQLException e) {
        System.err.println("Error fetching data: " + e.getMessage());
    }
}

private void addLabelToPanel(JPanel panel, String text, int x, int y, int width, int height) {
    JLabel label = new JLabel(text);
    label.setBounds(x, y, width, height);
    Color color = new Color(171,170,170);
    label.setForeground(color);
    Font simsun = new Font("simsun",0,16);
    label.setFont(simsun);
    panel.add(label);
    JLabel line = new JLabel("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
    line.setBounds(10,y+17,1500,10);
    line.setForeground(color);
    panel.add(line);
}


    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
            String jail = (String) searchJailField.getSelectedItem(); // Assuming cnicField is a JTextField for CNIC input

        if (jail.equals("-- Select Jail --")) {
            JOptionPane.showMessageDialog(this, "Please select Jail to search.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Connection conn = null;
        try {
            // Establish database connection
            String url = "jdbc:mysql://localhost:3306/mysql";
            String user = "root";
            String password = "1234";
            conn = DriverManager.getConnection(url, user, password);

            // Call displaySavedData method with the provided CNIC
            String query = "SELECT * FROM criminal c  c.Jail LIKE ?";
            displaySavedDataJail(conn, jail, query, JailSearchPanel);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error connecting to database: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            // Close the database connection
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }//GEN-LAST:event_jButton7ActionPerformed

    private void searchJailFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchJailFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchJailFieldActionPerformed

    private void jToggleButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton2ActionPerformed
      Menu.setVisible(true);
      CriminalData.setVisible(false);
      
    }//GEN-LAST:event_jToggleButton2ActionPerformed

    private void MenuAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_MenuAncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_MenuAncestorAdded
boolean b = false;
    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        if(b == true){
            b = false;
            serverNotificationScroll.setVisible(b);
        }else{
            b = true;
            serverNotificationScroll.setVisible(b);
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel1MouseClicked

    private void notificationCounterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_notificationCounterMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_notificationCounterMouseClicked

    private void crime7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_crime7ActionPerformed
  burglary.setVisible(false);
       hurt.setVisible(false);
       PunjabCP.setVisible(false);
       kidnapping.setVisible(false);
       locallaws.setVisible(false);
       miscel.setVisible(false);
       motortheft.setVisible(true);
       murder.setVisible(false);
       rape.setVisible(false);
       robbery.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_crime7ActionPerformed

    private void crime3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_crime3ActionPerformed
        burglary.setVisible(false);
       hurt.setVisible(false);
       PunjabCP.setVisible(true);
       kidnapping.setVisible(false);
       locallaws.setVisible(false);
       miscel.setVisible(false);
       motortheft.setVisible(false);
       murder.setVisible(false);
       rape.setVisible(false);
       robbery.setVisible(false);
    }//GEN-LAST:event_crime3ActionPerformed

    private void crime5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_crime5ActionPerformed
  burglary.setVisible(false);
       hurt.setVisible(false);
       PunjabCP.setVisible(false);
       kidnapping.setVisible(false);
       locallaws.setVisible(true);
       miscel.setVisible(false);
       motortheft.setVisible(false);
       murder.setVisible(false);
       rape.setVisible(false);
       robbery.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_crime5ActionPerformed

    private void crime6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_crime6ActionPerformed
  burglary.setVisible(true);
       hurt.setVisible(false);
       PunjabCP.setVisible(false);
       kidnapping.setVisible(false);
       locallaws.setVisible(false);
       miscel.setVisible(false);
       motortheft.setVisible(false);
       murder.setVisible(false);
       rape.setVisible(false);
       robbery.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_crime6ActionPerformed

    private void crime2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_crime2ActionPerformed
        burglary.setVisible(false);
       hurt.setVisible(false);
       PunjabCP.setVisible(false);
       kidnapping.setVisible(false);
       locallaws.setVisible(false);
       miscel.setVisible(true);
       motortheft.setVisible(false);
       murder.setVisible(false);
       rape.setVisible(false);
       robbery.setVisible(false);
    }//GEN-LAST:event_crime2ActionPerformed

    private void crime1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_crime1ActionPerformed
       burglary.setVisible(false);
       hurt.setVisible(false);
       PunjabCP.setVisible(false);
       kidnapping.setVisible(false);
       locallaws.setVisible(false);
       miscel.setVisible(false);
       motortheft.setVisible(false);
       murder.setVisible(true);
       rape.setVisible(false);
       robbery.setVisible(false);
    }//GEN-LAST:event_crime1ActionPerformed

    private void crime8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_crime8ActionPerformed
          burglary.setVisible(true);
       hurt.setVisible(false);
       PunjabCP.setVisible(false);
       kidnapping.setVisible(false);
       locallaws.setVisible(false);
       miscel.setVisible(false);
       motortheft.setVisible(false);
       murder.setVisible(false);
       rape.setVisible(false);
       robbery.setVisible(false);
    }//GEN-LAST:event_crime8ActionPerformed

    private void crime9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_crime9ActionPerformed
  burglary.setVisible(false);
       hurt.setVisible(false);
       PunjabCP.setVisible(false);
       kidnapping.setVisible(false);
       locallaws.setVisible(false);
       miscel.setVisible(false);
       motortheft.setVisible(false);
       murder.setVisible(false);
       rape.setVisible(false);
       robbery.setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_crime9ActionPerformed

    private void crime4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_crime4ActionPerformed
  burglary.setVisible(false);
       hurt.setVisible(false);
       PunjabCP.setVisible(false);
       kidnapping.setVisible(true);
       locallaws.setVisible(false);
       miscel.setVisible(false);
       motortheft.setVisible(false);
       murder.setVisible(false);
       rape.setVisible(false);
       robbery.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_crime4ActionPerformed

    private void jToggleButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton3ActionPerformed
           Menu.setVisible(true);
      crimestats.setVisible(false);
    }//GEN-LAST:event_jToggleButton3ActionPerformed

    private void crime10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_crime10ActionPerformed
  burglary.setVisible(false);
       hurt.setVisible(false);
       PunjabCP.setVisible(false);
       kidnapping.setVisible(false);
       locallaws.setVisible(false);
       miscel.setVisible(false);
       motortheft.setVisible(false);
       murder.setVisible(false);
       rape.setVisible(true);
       robbery.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_crime10ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String visitorName = Vname.getText();
        String visitorCnic = Vcnic.getText();
        String visitTime = time.getText();
        String visitorNum = Vnum.getText();
        String Place = (String) place.getSelectedItem();
        String criminalName = cname.getText();
        String criminalCnic = ccnic.getText();

        // Database connection details
        String url = "jdbc:mysql://localhost:3306/mysql"; // Adjust URL as needed
        String username = "root"; // Replace with your MySQL username
        String password = "1234"; // Replace with your MySQL password

        String checkCnicSql = "SELECT COUNT(*) FROM criminal WHERE cnic = ?";
        String insertSql = "INSERT INTO visitors (visitorname, visitorcnic, timeallowed, visitorno, visitingplace, criminalname, criminalCnic) VALUES (?, ?, ?, ?, ?, ?, ?)";
  if (visitorName.isEmpty() || visitorCnic.isEmpty() || visitTime.isEmpty() || visitorNum.isEmpty() ||
            Place == null || criminalName.isEmpty() || criminalCnic.isEmpty()) {
        JOptionPane.showMessageDialog(null, "All fields must be filled out.");
        return;
    }

    // Validate that visitor CNIC and criminal CNIC are numeric
    if (!isNumeric(visitorCnic) || !isNumeric(criminalCnic)) {
        JOptionPane.showMessageDialog(null, "Visitor CNIC and Criminal CNIC must be numeric.");
        return;
    }

    // Validate that visitor name and criminal name contain only alphabetic characters
    if (!isAlphabetic(visitorName) || !isAlphabetic(criminalName)) {
        JOptionPane.showMessageDialog(null, "Visitor Name and Criminal Name must contain only alphabetic characters.");
        return;
    }
        try (Connection conn = DriverManager.getConnection(url, username, password);
            PreparedStatement checkCnicStmt = conn.prepareStatement(checkCnicSql);
            PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {

            // Check if the CNIC exists in the criminalrecord table
            checkCnicStmt.setString(1, criminalCnic);
            ResultSet rs = checkCnicStmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                // CNIC exists, proceed with insertion
                insertStmt.setString(1, visitorName);
                insertStmt.setString(2, visitorCnic);
                insertStmt.setString(3, visitTime);
                insertStmt.setString(4, visitorNum);
                insertStmt.setString(5, Place);
                insertStmt.setString(6, criminalName);
                insertStmt.setString(7, criminalCnic);

                insertStmt.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data saved successfully");
            } else {
                // CNIC does not exist, show an error message
                JOptionPane.showMessageDialog(null, "Criminal CNIC does not exist in the criminal record");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error saving data: " + e.getMessage());
        }     
        Vname.setText("");
        Vcnic.setText("");
       time.setText("");
        Vnum.setText("");
        place.setSelectedItem(null);
        cname.setText("");
        ccnic.setText("");
    }//GEN-LAST:event_jButton1ActionPerformed

    private void placeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_placeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_placeActionPerformed

    private void jToggleButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton4ActionPerformed
       VisitorRecord.setVisible(false);
       Menu.setVisible(true);
    }//GEN-LAST:event_jToggleButton4ActionPerformed

    private void Jail1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Jail1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Jail1ActionPerformed
String editCnic;
    private void jToggleButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton5ActionPerformed
    
    editCnic = editCnicField.getText();
    if(!isNumeric(editCnic)){
        JOptionPane.showMessageDialog(null, "CNIC Should be in Number only.");
            return;
    }
    Connection conn = null;
    try { 
        String url = "jdbc:mysql://localhost:3306/mysql";
        String user = "root";
        String password = "1234";
        conn = DriverManager.getConnection(url, user, password);
        
        if (checkCNICExists(conn, editCnic)) {
            editMainPanel.setVisible(true);
            editEnterCnic.setVisible(false);
        } else {
            JOptionPane.showMessageDialog(null, "No such CNIC found", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
    } catch (SQLException ex) {
        Logger.getLogger(HomePanel.class.getName()).log(Level.SEVERE, null, ex);
        JOptionPane.showMessageDialog(null, "Error checking CNIC: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    } finally {
        // Ensure the connection is closed after the operation
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(HomePanel.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, "Error closing connection: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
        editCnicField.setText("");
    }//GEN-LAST:event_jToggleButton5ActionPerformed

    private void fullNameField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fullNameField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fullNameField1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
  String name = fullNameField1.getText(); // Retrieve the name from the text field
  

    // Validate CNIC and name
      if (name.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Name is required.");
        return;
    }

    // Validate that the name contains only alphabetic characters
    if (!isAlphabetic(name)) {
        JOptionPane.showMessageDialog(null, "Name must contain only alphabetic characters.");
        return;
    }



    Connection conn = null;
    PreparedStatement pstmt = null;

    try {
        // Establish connection to the database
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mysql", "root", "1234");

        // Prepare the SQL UPDATE statement
        String updateSql = "UPDATE criminal SET name = ? WHERE cnic = ?";
        pstmt = conn.prepareStatement(updateSql);
        pstmt.setString(1, name);
        pstmt.setString(2, editCnic);

        // Execute the update
        int rowsUpdated = pstmt.executeUpdate();

        if (rowsUpdated > 0) {
            JOptionPane.showMessageDialog(null, "Name updated successfully.");
        } else {
            JOptionPane.showMessageDialog(null, "Failed to update name.");
        }
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
    } finally {
        // Close resources in reverse order of their opening
        try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
        try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
    }
fullNameField1.setText("");
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
      String address = addressField1.getText(); // Retrieve the address from the text field
   

    // Validate CNIC and address
    if (editCnic.isEmpty() || address.isEmpty()) {
        JOptionPane.showMessageDialog(null, "CNIC and address are required.");
        return;
    }

    Connection conn = null;
    PreparedStatement pstmt = null;

    try {
        // Establish connection to the database
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mysql", "root", "1234");

        // Prepare the SQL UPDATE statement
        String updateSql = "UPDATE criminal SET address = ? WHERE cnic = ?";
        pstmt = conn.prepareStatement(updateSql);
        pstmt.setString(1, address);
        pstmt.setString(2, editCnic);

        // Execute the update
        int rowsUpdated = pstmt.executeUpdate();

        if (rowsUpdated > 0) {
            JOptionPane.showMessageDialog(null, "Address updated successfully.");
        } else {
            JOptionPane.showMessageDialog(null, "Failed to update address.");
        }
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
    } finally {
        // Close resources in reverse order of their opening
        try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
        try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
    }
    addressField1.setText("");
    }//GEN-LAST:event_jButton11ActionPerformed

    private void editjailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editjailActionPerformed
      String selectedJail = (String) Jail1.getSelectedItem(); // Retrieve selected jail from the JComboBox
 

    // Validate CNIC and selected jail
    if (editCnic.isEmpty() || selectedJail == null) {
        JOptionPane.showMessageDialog(null, "CNIC and jail selection are required.");
        return;
    }

    Connection conn = null;
    PreparedStatement pstmt = null;

    try {
        // Establish connection to the database
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mysql", "root", "1234");

        // Prepare the SQL UPDATE statement
        String updateSql = "UPDATE criminal SET jail = ? WHERE cnic = ?";
        pstmt = conn.prepareStatement(updateSql);
        pstmt.setString(1, selectedJail);
        pstmt.setString(2, editCnic);

        // Execute the update
        int rowsUpdated = pstmt.executeUpdate();

        if (rowsUpdated > 0) {
            JOptionPane.showMessageDialog(null, "Jail updated successfully.");
        } else {
            JOptionPane.showMessageDialog(null, "Failed to update jail.");
        }
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
    } finally {
        // Close resources in reverse order of their opening
        try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
        try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
    }
Jail1.setSelectedItem(null);
    }//GEN-LAST:event_editjailActionPerformed

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
       String endingDate = datefield.getText(); // Retrieve the ending date from the text field
   

    // Validate CNIC and ending date
     if (editCnic.isEmpty() || endingDate.isEmpty()) {
        JOptionPane.showMessageDialog(null, "CNIC and ending date are required.");
        return;
    }

    // Validate CNIC is numeric
    if (!isNumeric(editCnic)) {
        JOptionPane.showMessageDialog(null, "CNIC must be numeric.");
        return;
    }

    // Validate date format and date validity
    if (!isValidDateFormat(endingDate) || !isValidDate(endingDate)) {
        JOptionPane.showMessageDialog(null, "Ending Date must be in the format dd/MM/yyyy and be a valid date.");
        return;
    }
    Connection conn = null;
    PreparedStatement pstmt = null;

    try {
        // Establish connection to the database
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mysql", "root", "1234");

        // Prepare the SQL UPDATE statement
        String updateSql = "UPDATE criminal SET endingDate = ? WHERE cnic = ?";
        pstmt = conn.prepareStatement(updateSql);
        pstmt.setString(1, endingDate);
        pstmt.setString(2, editCnic);

        // Execute the update
        int rowsUpdated = pstmt.executeUpdate();

        if (rowsUpdated > 0) {
            JOptionPane.showMessageDialog(null, "Ending date updated successfully.");
        } else {
            JOptionPane.showMessageDialog(null, "Failed to update ending date.");
        }
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
    } finally {
        // Close resources in reverse order of their opening
        try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
        try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
    }
    datefield.setText("");
    }//GEN-LAST:event_jButton13ActionPerformed

    private void chargesAddNewButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chargesAddNewButton1ActionPerformed

    // Retrieve values from the form fields
    String offense = (String) OffenseField1.getSelectedItem();
    String offenseDate = OffenseDate.getText();
    String offenseLocation = OffenseLocation.getText();
    String penalty = Penalty.getText();
   // String editCnic = editCnicField.getText(); // Get the CNIC from the field

    // Validate the input values
    if (offense == null || offenseDate.isEmpty() || offenseLocation.isEmpty() || penalty.isEmpty() || editCnic.isEmpty()) {
        JOptionPane.showMessageDialog(null, "All fields must be filled out.");
        return;
    }

    // Validate each field
    if (!isValidDateFormat(offenseDate) || !isValidDate(offenseDate)) {
        JOptionPane.showMessageDialog(null, "Offense Date must be in the format dd/MM/yyyy and be a valid date.");
        return;
    }

    if (!isAlphabetic(offenseLocation)) {
        JOptionPane.showMessageDialog(null, "Offense Location must contain only alphabetic characters.");
        return;
    }

    if (!isNumeric(penalty)) {
        JOptionPane.showMessageDialog(null, "Penalty must be numeric.");
        return;
    }

    if (!isNumeric(editCnic)) {
        JOptionPane.showMessageDialog(null, "CNIC must be numeric.");
        return;
    }

    Connection conn = null;
    PreparedStatement pstmt = null;

    try {
        // Establish connection to the database
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mysql", "root", "1234");
  conn.setAutoCommit(false);
        // Prepare the SQL INSERT statement
        String insertSql = "INSERT INTO charges (Ccnic, offense, offenseDate, offenselocation, penalty) VALUES (?, ?, ?, ?, ?)";
        pstmt = conn.prepareStatement(insertSql);
        pstmt.setString(1, editCnic);
        pstmt.setString(2, offense);
        pstmt.setString(3, offenseDate);
        pstmt.setString(4, offenseLocation);
        pstmt.setString(5, penalty);

        // Execute the INSERT statement
        int rowsInserted = pstmt.executeUpdate();

         if (rowsInserted > 0) {
            // Step 2: Increment the noOfCharges in the criminal table
            String updateSql = "UPDATE criminal SET noOfCharges = noOfCharges + 1 WHERE cnic = ?";
            pstmt = conn.prepareStatement(updateSql);
            pstmt.setString(1, editCnic);
            int rowsUpdated = pstmt.executeUpdate();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Charge added successfully.");
                conn.commit(); // Commit the transaction
            } else {
                conn.rollback(); // Rollback the transaction
                JOptionPane.showMessageDialog(null, "Failed to update noOfCharges.");
            }
        } else {
            conn.rollback(); // Rollback the transaction
            JOptionPane.showMessageDialog(null, "Failed to add charge.");
        }
    } catch (SQLException e) {
        try {
            if (conn != null) {
                conn.rollback(); // Rollback the transaction on SQL exception
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
    } finally {
        // Close resources in reverse order of their opening
           try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
        try { if (conn != null) { conn.setAutoCommit(true); conn.close(); } } catch (SQLException e) { e.printStackTrace(); }
    }

   OffenseField1.setSelectedItem(null);
        OffenseDate.setText("");
        OffenseLocation.setText("");
        Penalty.setText("");
    }//GEN-LAST:event_chargesAddNewButton1ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        changeCharge.setVisible(false);
        changeJail.setVisible(false);
        changeAddress.setVisible(false);
        editJailDate.setVisible(false);
        editName.setVisible(true);
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        changeCharge.setVisible(false);
        changeJail.setVisible(false);
        changeAddress.setVisible(false);
        editJailDate.setVisible(true);
        editName.setVisible(false);
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        changeCharge.setVisible(false);
        changeJail.setVisible(false);
        changeAddress.setVisible(true);
        editJailDate.setVisible(false);
        editName.setVisible(false);
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        changeCharge.setVisible(false);
        changeJail.setVisible(true);
        changeAddress.setVisible(false);
        editJailDate.setVisible(false);
        editName.setVisible(false);
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        changeCharge.setVisible(true);
        changeJail.setVisible(false);
        changeAddress.setVisible(false);
        editJailDate.setVisible(false);
        editName.setVisible(false);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jToggleButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton6ActionPerformed
        settingPanel.setVisible(false);
        Menu.setVisible(true);
    }//GEN-LAST:event_jToggleButton6ActionPerformed

    private void changePasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changePasswordActionPerformed
        changePasswordPanel.setVisible(true);
        
    }//GEN-LAST:event_changePasswordActionPerformed

    private void changePassword1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changePassword1ActionPerformed
        if(running == true){
            JOptionPane.showMessageDialog(null, "Server Already Running");
            return;
        }
        startServer(true);
    }//GEN-LAST:event_changePassword1ActionPerformed

    private void changePassword2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changePassword2ActionPerformed
        if(running == false){
            JOptionPane.showMessageDialog(null, "Server Already Stopped");
            return;
        }
        startServer(false);
    }//GEN-LAST:event_changePassword2ActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
  String oldPasswordInput = new String(jPasswordField1.getPassword());
    String newPasswordInput = new String(jPasswordField2.getPassword());
    String confirmPasswordInput = new String(jPasswordField3.getPassword());
    String userId = "admin"; // ID for the user to update, in this case "admin"

    if (!newPasswordInput.equals(confirmPasswordInput)) {
        JOptionPane.showMessageDialog(null, "New password and confirm password do not match.");
        return;
    }

    if (newPasswordInput.length() != 4) {
        JOptionPane.showMessageDialog(null, "Password length should be exactly 4 characters.");
        return;
    }

    Connection conn = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null; 

    try {
        // Establish connection to the database
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mysql", "root", "1234");

        // Step 1: Verify the old password
        String selectSql = "SELECT password FROM login WHERE username = ?";
        pstmt = conn.prepareStatement(selectSql);
        pstmt.setString(1, userId);
        rs = pstmt.executeQuery();

        if (rs.next()) {
            String oldPasswordFromDB = rs.getString("password");

            if (!oldPasswordFromDB.equals(oldPasswordInput)) {
                JOptionPane.showMessageDialog(null, "Old password is incorrect.");
                return;
            }

            if (oldPasswordFromDB.equals(newPasswordInput)) {
                JOptionPane.showMessageDialog(null, "New password should not be the same as the old password.");
                return;
            }

            // Step 2: Update the password
            String updateSql = "UPDATE login SET password = ? WHERE username = ?";
            pstmt = conn.prepareStatement(updateSql);
            pstmt.setString(1, newPasswordInput);
            pstmt.setString(2, userId);
            int rowsUpdated = pstmt.executeUpdate();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Password updated successfully.");
            } else {
                JOptionPane.showMessageDialog(null, "Password update failed.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "User not found.");
        }
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
    } finally {
        // Close resources in reverse order of their opening
        try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
        try { if (pstmt != null) pstmt.close(); } catch (SQLException e) { e.printStackTrace(); }
        try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
    }
jPasswordField1.setText("");
jPasswordField2.setText("");
jPasswordField3.setText("");
    }//GEN-LAST:event_jButton14ActionPerformed

    private void changePassword3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changePassword3ActionPerformed
        startServer(false);
        new Criminalrecord().setVisible(true);
        this.setVisible(false); 
       
    }//GEN-LAST:event_changePassword3ActionPerformed

    private void PenaltyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PenaltyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PenaltyActionPerformed

    private void displayvisitorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_displayvisitorActionPerformed
    VisitorData.setVisible(true);
    displayV.setVisible(true);
    Crimirecord.setVisible(false);
    CriminalData.setVisible(false);
    crimestats.setVisible(false);
    CriminalDataPanel.setVisible(false);
    CriminalDataScrollPanel.setVisible(false);
    Menu.setVisible(false);
    chargesFrame.setVisible(false);

    String visitorName = searchNameField.getText(); // Assuming searchNameField is a JTextField for visitor name input
    Connection conn = null;
    try {
        // Establish database connection
        String url = "jdbc:mysql://localhost:3306/mysql";
        String user = "root";
        String password = "1234";
        conn = DriverManager.getConnection(url, user, password);
        
        // Define the query to select all records from the visitors table
        String query = "SELECT * FROM visitors";
        
        // Prepare the statement
        PreparedStatement pstmt = conn.prepareStatement(query);
       
        
        // Execute the query and get the result set
        ResultSet rs = pstmt.executeQuery();
        
        // Call displayVisitorData method to display the data in the appropriate panel
        displayVisitorData(conn, rs, datavisitors); // Assuming displayV is the panel where the data should be displayed

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error connecting to database: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    } finally {
        // Close the database connection
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
    }//GEN-LAST:event_displayvisitorActionPerformed
private void displayVisitorData(Connection conn, ResultSet rs, JPanel panel) {
    try {
        panel.removeAll();
        panel.setLayout(null); 
        int yPosition = 20; 
        int lineHeight = 25; 
        
        // Add headers for the visitor data
        addLabelToPanel(panel, "Visitor Name", 10, yPosition, 150, 25);
        addLabelToPanel(panel, "Visitor No", 160, yPosition, 150, 25);
        addLabelToPanel(panel, "Visitor CNIC", 320, yPosition, 150, 25);
        addLabelToPanel(panel, "Time Allowed", 480, yPosition, 150, 25);
        addLabelToPanel(panel, "Visiting Place", 640, yPosition, 150, 25);
        addLabelToPanel(panel, "Criminal Name", 800, yPosition, 150, 25);
        addLabelToPanel(panel, "Criminal CNIC", 960, yPosition, 150, 25);
        yPosition += lineHeight;
        
        while (rs.next()) {
            String visitorName = rs.getString("visitorname");
            String visitorNo = rs.getString("visitorno");
            String visitorCnic = rs.getString("visitorcnic");
            String timeAllowed = rs.getString("timeallowed");
            String visitingPlace = rs.getString("visitingplace");
            String criminalName = rs.getString("criminalName");
            String criminalCnic = rs.getString("criminalCnic");
            
            if (visitorName == null) visitorName = "N/A";
            if (visitorNo == null) visitorNo = "N/A";
            if (visitorCnic == null) visitorCnic = "N/A";
            if (timeAllowed == null) timeAllowed = "N/A";
            if (visitingPlace == null) visitingPlace = "N/A";
            if (criminalName == null) criminalName = "N/A";
            if (criminalCnic == null) criminalCnic = "N/A";
            
            // Create labels for each piece of data and add them to the panel
            addLabelToPanel(panel, visitorName, 10, yPosition, 150, 25);
            addLabelToPanel(panel, visitorNo, 160, yPosition, 150, 25);
            addLabelToPanel(panel, visitorCnic, 320, yPosition, 150, 25);
            addLabelToPanel(panel, timeAllowed, 480, yPosition, 150, 25);
            addLabelToPanel(panel, visitingPlace, 640, yPosition, 150, 25);
            addLabelToPanel(panel, criminalName, 800, yPosition, 150, 25);
            addLabelToPanel(panel, criminalCnic, 960, yPosition, 150, 25);
            
            yPosition += lineHeight; // Move to the next row
        }
        
        // Revalidate and repaint the panel to reflect changes
        panel.revalidate();
        panel.repaint();
        
        // Close ResultSet
        rs.close();
    } catch (SQLException e) {
        System.err.println("Error fetching data: " + e.getMessage());
    }
}




    private void jToggleButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton7ActionPerformed
       Menu.setVisible(true);
       VisitorData.setVisible(false);
    }//GEN-LAST:event_jToggleButton7ActionPerformed

    private void editCnicFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editCnicFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_editCnicFieldActionPerformed
private boolean checkCNICExists(Connection conn, String cnic) throws SQLException {
    String query = "SELECT COUNT(*) FROM criminal WHERE cnic = ?";
    try (PreparedStatement pstmt = conn.prepareStatement(query)) {
        pstmt.setString(1, cnic);
        try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        }
    }
    return false;
}
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(HomePanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(HomePanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(HomePanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(HomePanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                
                new HomePanel().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BGimage;
    private javax.swing.JLabel Bg;
    private javax.swing.JLabel Bg1;
    private javax.swing.JLabel Bg2;
    private javax.swing.JPanel CriminalData;
    private javax.swing.JPanel CriminalDataPanel;
    private javax.swing.JScrollPane CriminalDataScrollPanel;
    private javax.swing.JPanel Crimirecord;
    private javax.swing.JTextField DOBField;
    private javax.swing.JPanel DeletePanel;
    private javax.swing.JPanel EditPanel;
    private javax.swing.JComboBox<String> Jail;
    private javax.swing.JComboBox<String> Jail1;
    private javax.swing.JPanel JailSearchPanel;
    private javax.swing.JScrollPane JailSearchScrollPanel;
    private javax.swing.JPanel Menu;
    private javax.swing.JPanel NameSearchPanel;
    private javax.swing.JScrollPane NameSearchScrollPanel;
    private javax.swing.JTextField OffenseDate;
    private javax.swing.JTextField OffenseDateField;
    private javax.swing.JComboBox<String> OffenseField;
    private javax.swing.JComboBox<String> OffenseField1;
    private javax.swing.JTextField OffenseLocation;
    private javax.swing.JTextField OffenseLocationField;
    private javax.swing.JTextField Penalty;
    private javax.swing.JTextField PenaltyField;
    private javax.swing.JLabel PunjabCP;
    private javax.swing.JButton Save;
    private javax.swing.JTabbedPane SearchTab;
    private javax.swing.JTextField Vcnic;
    private javax.swing.JPanel VisitorData;
    private javax.swing.JPanel VisitorRecord;
    private javax.swing.JTextField Vname;
    private javax.swing.JTextField Vnum;
    private javax.swing.JButton add;
    private javax.swing.JPanel addRecord;
    private javax.swing.JTextField addressField;
    private javax.swing.JTextField addressField1;
    private javax.swing.JLabel burglary;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JTextField ccnic;
    private javax.swing.JPanel changeAddress;
    private javax.swing.JPanel changeCharge;
    private javax.swing.JPanel changeJail;
    private javax.swing.JToggleButton changePassword;
    private javax.swing.JToggleButton changePassword1;
    private javax.swing.JToggleButton changePassword2;
    private javax.swing.JToggleButton changePassword3;
    private javax.swing.JPanel changePasswordPanel;
    private javax.swing.JButton chargesAddButton;
    private javax.swing.JButton chargesAddNewButton;
    private javax.swing.JButton chargesAddNewButton1;
    private javax.swing.JInternalFrame chargesFrame;
    private javax.swing.JTextField cname;
    private javax.swing.JTextField cnicField;
    private javax.swing.JButton crime1;
    private javax.swing.JButton crime10;
    private javax.swing.JButton crime2;
    private javax.swing.JButton crime3;
    private javax.swing.JButton crime4;
    private javax.swing.JButton crime5;
    private javax.swing.JButton crime6;
    private javax.swing.JButton crime7;
    private javax.swing.JButton crime8;
    private javax.swing.JButton crime9;
    private javax.swing.JButton crimestat;
    private javax.swing.JPanel crimestats;
    private javax.swing.JButton criminaldata;
    private javax.swing.JButton criminalrec;
    private javax.swing.JPanel datavisitors;
    private javax.swing.JTextField datefield;
    private javax.swing.JButton delete;
    private javax.swing.JButton deleteRecordButton;
    private javax.swing.JTextField deleteRecordField;
    private javax.swing.JScrollPane displayV;
    private javax.swing.JButton displayvisitor;
    private javax.swing.JLabel edate;
    private javax.swing.JButton edit;
    private javax.swing.JTextField editCnicField;
    private javax.swing.JPanel editEnterCnic;
    private javax.swing.JPanel editJailDate;
    private javax.swing.JPanel editMainPanel;
    private javax.swing.JPanel editName;
    private javax.swing.JButton editjail;
    private javax.swing.JTextField endingdate;
    private javax.swing.JRadioButton femaleRadioButton;
    private javax.swing.JTextField fullNameField;
    private javax.swing.JTextField fullNameField1;
    private javax.swing.JLabel hurt;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel75;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JLabel jLabel77;
    private javax.swing.JLabel jLabel78;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel87;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JPasswordField jPasswordField2;
    private javax.swing.JPasswordField jPasswordField3;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JToggleButton jToggleButton2;
    private javax.swing.JToggleButton jToggleButton3;
    private javax.swing.JToggleButton jToggleButton4;
    private javax.swing.JToggleButton jToggleButton5;
    private javax.swing.JToggleButton jToggleButton6;
    private javax.swing.JToggleButton jToggleButton7;
    private javax.swing.JLabel kidnapping;
    private javax.swing.JPanel l1;
    private javax.swing.JPanel l2;
    private javax.swing.JPanel l3;
    private javax.swing.JPanel l4;
    private javax.swing.JPanel l5;
    private javax.swing.JPanel l6;
    private javax.swing.JPanel l7;
    private javax.swing.JPanel l8;
    private javax.swing.JPanel l9;
    private javax.swing.JPanel loadingScreen;
    private javax.swing.JLabel locallaws;
    private javax.swing.JRadioButton maleRadioButton;
    private javax.swing.JLabel miscel;
    private javax.swing.JLabel motortheft;
    private javax.swing.JLabel murder;
    private javax.swing.JLabel notificationCounter;
    private javax.swing.JComboBox<String> place;
    private javax.swing.JLabel rape;
    private javax.swing.JLabel robbery;
    private javax.swing.JLabel sdate;
    private javax.swing.JButton search;
    private javax.swing.JLabel searchByCnicAddress;
    private javax.swing.JLabel searchByCnicCharges;
    private javax.swing.JLabel searchByCnicCnic;
    private javax.swing.JLabel searchByCnicDob;
    private javax.swing.JLabel searchByCnicGender;
    private javax.swing.JLabel searchByCnicJail;
    private javax.swing.JLabel searchByCnicName;
    private javax.swing.JPanel searchByCnicPanel;
    private javax.swing.JScrollPane searchByCnicScrollPanel;
    private javax.swing.JTextField searchCnicField;
    private javax.swing.JComboBox<String> searchJailField;
    private javax.swing.JTextField searchNameField;
    private javax.swing.JPanel serverNotification;
    private javax.swing.JScrollPane serverNotificationScroll;
    private javax.swing.JButton setting;
    private javax.swing.JPanel settingPanel;
    private javax.swing.JTextField startingdate;
    private javax.swing.JTextField time;
    private javax.swing.JButton visitor;
    // End of variables declaration//GEN-END:variables
}
