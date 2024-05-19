// Hel;o Friends Chayee Pee lo
package criminalrecordsystem;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JLabel;
import javax.swing.JPanel;
public class HomePanel extends javax.swing.JFrame {
    private int n = 0;
    private Criminal addCriminal = new Criminal();
    private Criminal criminal = new Criminal();
    private int addI = 0;
    public HomePanel() {
        initComponents();
        Crimirecord.setVisible(false);
       
        
        Menu.setVisible(true);
        chargesFrame.setVisible(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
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
        cnicField1 = new javax.swing.JTextField();
        cnicField = new javax.swing.JTextField();
        jLabel30 = new javax.swing.JLabel();
        addressField = new javax.swing.JTextField();
        Save = new javax.swing.JButton();
        maleRadioButton = new javax.swing.JRadioButton();
        femaleRadioButton = new javax.swing.JRadioButton();
        jLabel10 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        cnicField2 = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        Jail = new javax.swing.JComboBox<>();
        EditPanel = new javax.swing.JPanel();
        jTextField9 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        DeletePanel = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        deleteRecordField = new javax.swing.JTextField();
        deleteRecordButton = new javax.swing.JButton();
        jLabel28 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        SearchTab = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        searchCnicField = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        searchNameField = new javax.swing.JTextField();
        jButton4 = new javax.swing.JButton();
        jLabel23 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel27 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jLabel29 = new javax.swing.JLabel();
        searchJailField = new javax.swing.JComboBox<>();
        JailSearchScrollPanel = new javax.swing.JScrollPane();
        JailSearchPanel = new javax.swing.JPanel();
        Bg = new javax.swing.JLabel();
        Menu = new javax.swing.JPanel();
        criminalrec = new javax.swing.JButton();
        hearing = new javax.swing.JButton();
        visitor = new javax.swing.JButton();
        crimestat = new javax.swing.JButton();
        criminaldata = new javax.swing.JButton();
        setting = new javax.swing.JButton();
        BGimage = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        chargesFrame.getContentPane().add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 110, 90, -1));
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

        Crimirecord.add(chargesFrame, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 175, 420, 290));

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

        cnicField1.setBackground(new java.awt.Color(204, 204, 204));
        addRecord.add(cnicField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 240, 150, 30));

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

        cnicField2.setBackground(new java.awt.Color(204, 204, 204));
        addRecord.add(cnicField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 240, 150, 30));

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

        jTextField9.setBackground(new java.awt.Color(204, 204, 204));
        jTextField9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField9ActionPerformed(evt);
            }
        });
        EditPanel.add(jTextField9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 120, 160, -1));

        jButton2.setBackground(new java.awt.Color(22, 41, 42));
        jButton2.setForeground(new java.awt.Color(170, 171, 171));
        jButton2.setText("Save");
        EditPanel.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 410, -1, -1));

        jLabel2.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(170, 171, 171));
        jLabel2.setText("Behaviour");
        EditPanel.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 120, -1, -1));

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Best", "Good", "Moderate", "Bad" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        EditPanel.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 120, 160, -1));

        jLabel18.setFont(new java.awt.Font("SimSun", 1, 24)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(170, 171, 171));
        jLabel18.setText("Edit Record");
        EditPanel.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 40, 200, -1));

        jLabel17.setFont(new java.awt.Font("SimSun", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(170, 171, 171));
        jLabel17.setText("Relief");
        EditPanel.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 120, 90, -1));

        jButton6.setBackground(new java.awt.Color(22, 41, 42));
        jButton6.setForeground(new java.awt.Color(170, 171, 171));
        jButton6.setText("Save");
        EditPanel.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 340, -1, -1));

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
        DeletePanel.add(deleteRecordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 160, 120, 30));

        deleteRecordButton.setBackground(new java.awt.Color(24, 41, 42));
        deleteRecordButton.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        deleteRecordButton.setForeground(new java.awt.Color(170, 171, 171));
        deleteRecordButton.setText("Delete");
        deleteRecordButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteRecordButtonActionPerformed(evt);
            }
        });
        DeletePanel.add(deleteRecordButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 160, -1, -1));

        jLabel28.setFont(new java.awt.Font("SimSun", 1, 24)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(170, 171, 171));
        jLabel28.setText("Delete Record");
        DeletePanel.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 100, 180, 20));
        DeletePanel.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 710, 410));

        Crimirecord.add(DeletePanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 130, 710, 400));

        SearchTab.setBackground(new java.awt.Color(22, 41, 42));
        SearchTab.setForeground(new java.awt.Color(170, 171, 171));
        SearchTab.setFont(new java.awt.Font("SimSun", 1, 12)); // NOI18N

        jPanel3.setBackground(new java.awt.Color(22, 41, 42));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel22.setForeground(new java.awt.Color(170, 171, 171));
        jLabel22.setText("Enter Criminal's CNIC:");
        jPanel3.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 60, 150, 20));
        jPanel3.add(searchCnicField, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 60, 120, 20));

        jButton5.setBackground(new java.awt.Color(22, 41, 42));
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

        SearchTab.addTab("BY CNIC", jPanel3);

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
        jPanel2.add(searchNameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 60, 120, 20));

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
        searchJailField.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "            -- Select Jail -- ", "Muhammad", "Kot Lakhpat Jail (Lahore)", "District Jail ", "Lahore Camp Jail", "Lahore Adiala Jail", "(Central Jail Rawalpindi)", "Central Jail Gujranwala", "Central Jail Faisalabad", "District Jail Sheikhupura", "District Jail Sialkot", "District Jail Multan", "District Jail Bahawalpur", "Central Prison Karachi", "Malir Jail Women Jail", "Karachi Central Jail", "Hyderabad District Jail", "Sukkur District Jail Larkana", "Central Prison Peshawar", "Haripur Central Jail", "District Jail Dera Ismail Khan", "District Jail Mardan", "Central Jail Quetta", "District Jail Gwadar", "District Jail Khuzdar", "Central Jail Gilgit", "Central Jail Mirpur", "District Jail Muzaffarabad" }));
        searchJailField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchJailFieldActionPerformed(evt);
            }
        });
        jPanel4.add(searchJailField, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 60, 180, 20));

        JailSearchScrollPanel.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        JailSearchPanel.setBackground(new java.awt.Color(22, 41, 42));
        JailSearchPanel.setForeground(new java.awt.Color(170, 171, 171));
        JailSearchPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        JailSearchScrollPanel.setViewportView(JailSearchPanel);

        jPanel4.add(JailSearchScrollPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 690, 260));

        SearchTab.addTab("BY JAIL", jPanel4);

        Crimirecord.add(SearchTab, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 130, 710, 400));
        SearchTab.getAccessibleContext().setAccessibleName("");

        Bg.setBackground(new java.awt.Color(22, 41, 42));
        Bg.setForeground(new java.awt.Color(153, 153, 153));
        Bg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/Login-Screen-Criminal-management-System.png"))); // NOI18N
        Crimirecord.add(Bg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        getContentPane().add(Crimirecord, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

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
        Menu.add(criminalrec, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 440, 160, 30));

        hearing.setBackground(new java.awt.Color(22, 41, 42));
        hearing.setFont(new java.awt.Font("SimSun", 1, 14)); // NOI18N
        hearing.setForeground(new java.awt.Color(170, 171, 171));
        hearing.setText("Today's Hearing");
        hearing.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        hearing.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hearingActionPerformed(evt);
            }
        });
        Menu.add(hearing, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 440, 160, 30));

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
        Menu.add(visitor, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 440, 160, 30));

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
        Menu.add(crimestat, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 440, 160, 30));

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
        Menu.add(criminaldata, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 440, 160, 30));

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
        Menu.add(setting, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 440, 160, 30));

        BGimage.setBackground(new java.awt.Color(22, 41, 42));
        BGimage.setForeground(new java.awt.Color(170, 171, 171));
        BGimage.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/Login-Screen-Criminal-management-System.png"))); // NOI18N
        Menu.add(BGimage, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 950, 540));

        getContentPane().add(Menu, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 530));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void criminaldataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_criminaldataActionPerformed
    
    }//GEN-LAST:event_criminaldataActionPerformed

    private void settingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_settingActionPerformed
     
    }//GEN-LAST:event_settingActionPerformed

    private void visitorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_visitorActionPerformed
     
    }//GEN-LAST:event_visitorActionPerformed

    private void criminalrecActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_criminalrecActionPerformed
        Menu.setVisible(false);
        addRecord.setVisible(false);
        EditPanel.setVisible(false);
      SearchTab.setVisible(false);
      DeletePanel.setVisible(false);
        Crimirecord.setVisible(true);
    }//GEN-LAST:event_criminalrecActionPerformed

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed
       EditPanel.setVisible(false);
       addRecord.setVisible(false);
       DeletePanel.setVisible(false);
       SearchTab.setVisible(true);     
       
    }//GEN-LAST:event_searchActionPerformed

    private void hearingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hearingActionPerformed

    }//GEN-LAST:event_hearingActionPerformed

    private void crimestatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_crimestatActionPerformed
       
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
    }//GEN-LAST:event_editActionPerformed

    private void deleteRecordFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteRecordFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_deleteRecordFieldActionPerformed
      public void deleteRecordByCNIC(Connection connection, String cnic) throws SQLException {
        // SQL DELETE statement with a parameter placeholder
        String sql = "DELETE FROM criminal WHERE cnic = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            // Set the CNIC parameter for the PreparedStatement
            pstmt.setString(1, cnic);

            // Execute the delete operation
            int rowsAffected = pstmt.executeUpdate();

            // Check if any rows were deleted
            if (rowsAffected > 0) {
                System.out.println("Record with CNIC " + cnic + " deleted successfully.");
            } else {
                System.out.println("No record found with CNIC " + cnic + ". No deletion performed.");
            }
        } catch (SQLException e) {
            // Handle any SQL exceptions
            System.err.println("Error deleting record with CNIC " + cnic + ": " + e.getMessage());
            throw e; // Rethrow the exception or handle it based on your application's needs
        }
    }
    private void deleteRecordButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteRecordButtonActionPerformed
        String cnic = deleteRecordField.getText();
        try {
            deleteRecordByCNIC(null , cnic);
        } catch (SQLException ex) {
            Logger.getLogger(HomePanel.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_deleteRecordButtonActionPerformed

    private void SaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveActionPerformed
        String name = fullNameField.getText();
       
        String dob = DOBField.getText();
        String address = addressField.getText();
        String cnic = cnicField.getText();
        String gender;
        String jail = (String) Jail.getSelectedItem();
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
            String sql = "INSERT INTO criminal (name, dob, address, cnic, gender, noOfCharges, Jail) VALUES (?, ?, ?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);

            // Set parameters for the prepared statement
            pstmt.setString(1, name);
            pstmt.setString(2, dob);
            pstmt.setString(3, address);
            pstmt.setString(4, cnic);
            pstmt.setString(5, gender);
            pstmt.setInt(6, addI);
            pstmt.setString(7, jail);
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

            // Print the data for each row
            System.out.println(name + "\t" + dob + "\t" + address + "\t" + cnic + "\t" +
                               gender + "\t" + offense + "\t" + offenseDate + "\t" +
                               offenseLocation + "\t" + penalty);
        }

        // Close ResultSet and PreparedStatement
        rs.close();
        pstmt.close();

    } catch (SQLException e) {
        System.err.println("Error fetching data: " + e.getMessage());
    }
}
private void displaySavedDataName(Connection conn, String n) {
    try {
        // SQL query to fetch criminal and charges data based on CNIC
        String sql = "SELECT * FROM criminal c INNER JOIN charges ch ON c.cnic = ch.Ccnic WHERE c.name LIKE ?";

        String namePattern = "%" + n + "%";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, namePattern); // Set the CNIC parameter

        ResultSet rs = pstmt.executeQuery();

        // Print column headers
        System.out.println("Name\t\tDOB\t\tAddress\t\tCNIC\t\tGender\t\tOffense\t\tOffense Date\t\tOffense Location\t\tPenalty\t\tJail");

        // Iterate through the result set and print each row
        while (rs.next()) {
            String name = rs.getString("Name");
            String cnic = rs.getString("Cnic");
            String dob = rs.getString("dob");
            String address = rs.getString("address");
            String gender = rs.getString("gender");
            String offense = rs.getString("offense");
            String offenseDate = rs.getString("offenseDate");
            String offenseLocation = rs.getString("offenseLocation");
            String penalty = rs.getString("penalty");
            String jail = rs.getString("Jail");
            if (name == null) {
                name = "N/A"; // Replace null name with "N/A"
            }
            if (cnic == null) {
                cnic = "N/A"; // Replace null CNIC with "N/A"
            }
            if (dob == null) {
                dob = "N/A"; // Replace null date of birth with "N/A"
            }
            if (address == null) {
                address = "N/A"; // Replace null address with "N/A"
            }
            if (gender == null) {
                gender = "N/A"; // Replace null gender with "N/A"
            }
            if (offense == null) {
                offense = "N/A"; // Replace null offense with "N/A"
            }
            if (offenseDate == null) {
                offenseDate = "N/A"; // Replace null offense date with "N/A"
            }
            if (offenseLocation == null) {
                offenseLocation = "N/A"; // Replace null offense location with "N/A"
            }
            if (penalty == null) {
                penalty = "N/A"; // Replace null penalty with "N/A"
            }
            if (jail == null){
                jail = "N/A";
            }
            // Print the data for each row
            System.out.println(name + "\t" + dob + "\t" + address + "\t" + cnic + "\t" +
                               gender + "\t" + offense + "\t" + offenseDate + "\t" +
                               offenseLocation + "\t" + penalty + "\t" + jail);
        }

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
        addCriminal.setNoc(addI + 1);
        addI++;
        chargesFrame.setVisible(false);
        OffenseField.setSelectedItem(null);
        OffenseDateField.setText("");
        OffenseLocationField.setText("");
        PenaltyField.setText("");
        
    }//GEN-LAST:event_chargesAddNewButtonActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jTextField9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField9ActionPerformed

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
        String name = searchNameField.getText().trim(); // Assuming cnicField is a JTextField for CNIC input

        if (name.isEmpty()) {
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
            displaySavedDataName(conn, name);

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
public void displaySavedDataJail(Connection conn, String j, String query) {
    try {
        // SQL query to fetch criminal and charges data based on CNIC
        String sql = query;

        String jailPattern = "%" + j + "%";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, jailPattern); // Set the CNIC parameter

        ResultSet rs = pstmt.executeQuery();

        // Clear the JailSearchPanel before adding new data
        JailSearchPanel.removeAll();
        JailSearchPanel.setLayout(null); // Use absolute positioning
        int yPosition = 20; // Initial y position for the first row of data
        int lineHeight = 25; // Height of each row

        // Add column headers
        addLabelToPanel(JailSearchPanel, "Name", 10, yPosition, 100, 25);
        addLabelToPanel(JailSearchPanel, "DOB", 120, yPosition, 100, 25);
        addLabelToPanel(JailSearchPanel, "Address", 230, yPosition, 200, 25);
        addLabelToPanel(JailSearchPanel, "CNIC", 440, yPosition, 150, 25);
        addLabelToPanel(JailSearchPanel, "Gender", 600, yPosition, 100, 25);
        addLabelToPanel(JailSearchPanel, "Offense", 710, yPosition, 100, 25);
        addLabelToPanel(JailSearchPanel, "Offense Date", 820, yPosition, 100, 25);
        addLabelToPanel(JailSearchPanel, "Offense Location", 930, yPosition, 150, 25);
        addLabelToPanel(JailSearchPanel, "Penalty", 1090, yPosition, 100, 25);
//        addLabelToPanel(JailSearchPanel, "Jail", 1200, yPosition, 100, 25);

        yPosition += lineHeight; // Move to the next row

        // Iterate through the result set and add each row's data to the JailSearchPanel
        while (rs.next()) {
            String name = rs.getString("Name");
            String cnic = rs.getString("Cnic");
            String dob = rs.getString("dob");
            String address = rs.getString("address");
            String gender = rs.getString("gender");
            String offense = rs.getString("offense");
            String offenseDate = rs.getString("offenseDate");
            String offenseLocation = rs.getString("offenseLocation");
            String penalty = rs.getString("penalty");
//            String jail = rs.getString("Jail");

            if (name == null) name = "N/A";
            if (cnic == null) cnic = "N/A";
            if (dob == null) dob = "N/A";
            if (address == null) address = "N/A";
            if (gender == null) gender = "N/A";
            if (offense == null) offense = "N/A";
            if (offenseDate == null) offenseDate = "N/A";
            if (offenseLocation == null) offenseLocation = "N/A";
            if (penalty == null) penalty = "N/A";
//            if (jail == null) jail = "N/A";

            // Create labels for each piece of data and add them to the panel
            addLabelToPanel(JailSearchPanel, name, 10, yPosition, 100, 25);
            addLabelToPanel(JailSearchPanel, dob, 120, yPosition, 100, 25);
            addLabelToPanel(JailSearchPanel, address, 230, yPosition, 200, 25);
            addLabelToPanel(JailSearchPanel, cnic, 440, yPosition, 150, 25);
            addLabelToPanel(JailSearchPanel, gender, 600, yPosition, 100, 25);
            addLabelToPanel(JailSearchPanel, offense, 710, yPosition, 100, 25);
            addLabelToPanel(JailSearchPanel, offenseDate, 820, yPosition, 100, 25);
            addLabelToPanel(JailSearchPanel, offenseLocation, 930, yPosition, 150, 25);
            addLabelToPanel(JailSearchPanel, penalty, 1090, yPosition, 100, 25);
//            addLabelToPanel(JailSearchPanel, jail, 1200, yPosition, 100, 25);

            yPosition += lineHeight; // Move to the next row
        }

        // Revalidate and repaint the panel to reflect changes
        JailSearchPanel.revalidate();
        JailSearchPanel.repaint();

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
            String query = "SELECT * FROM criminal c INNER JOIN charges ch ON c.cnic = ch.Ccnic WHERE c.name LIKE ?";
            displaySavedDataJail(conn, jail, query);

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
    private javax.swing.JPanel Crimirecord;
    private javax.swing.JTextField DOBField;
    private javax.swing.JPanel DeletePanel;
    private javax.swing.JPanel EditPanel;
    private javax.swing.JComboBox<String> Jail;
    private javax.swing.JPanel JailSearchPanel;
    private javax.swing.JScrollPane JailSearchScrollPanel;
    private javax.swing.JPanel Menu;
    private javax.swing.JTextField OffenseDateField;
    private javax.swing.JComboBox<String> OffenseField;
    private javax.swing.JTextField OffenseLocationField;
    private javax.swing.JTextField PenaltyField;
    private javax.swing.JButton Save;
    private javax.swing.JTabbedPane SearchTab;
    private javax.swing.JButton add;
    private javax.swing.JPanel addRecord;
    private javax.swing.JTextField addressField;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton chargesAddButton;
    private javax.swing.JButton chargesAddNewButton;
    private javax.swing.JInternalFrame chargesFrame;
    private javax.swing.JTextField cnicField;
    private javax.swing.JTextField cnicField1;
    private javax.swing.JTextField cnicField2;
    private javax.swing.JButton crimestat;
    private javax.swing.JButton criminaldata;
    private javax.swing.JButton criminalrec;
    private javax.swing.JButton delete;
    private javax.swing.JButton deleteRecordButton;
    private javax.swing.JTextField deleteRecordField;
    private javax.swing.JButton edit;
    private javax.swing.JRadioButton femaleRadioButton;
    private javax.swing.JTextField fullNameField;
    private javax.swing.JButton hearing;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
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
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField jTextField9;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JRadioButton maleRadioButton;
    private javax.swing.JButton search;
    private javax.swing.JTextField searchCnicField;
    private javax.swing.JComboBox<String> searchJailField;
    private javax.swing.JTextField searchNameField;
    private javax.swing.JButton setting;
    private javax.swing.JButton visitor;
    // End of variables declaration//GEN-END:variables
}
