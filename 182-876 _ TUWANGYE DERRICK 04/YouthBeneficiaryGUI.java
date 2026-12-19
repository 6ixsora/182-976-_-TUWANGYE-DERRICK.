import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

class YouthBeneficiary {
    private int beneficiaryId;
    private String fullName;
    private int age;
    private String district;
    private String skillTrack;
    private double grantBalance;

    public YouthBeneficiary(int beneficiaryId, String fullName, int age,
                            String district, String skillTrack, double grantBalance) {
        this.beneficiaryId = beneficiaryId;
        this.fullName = fullName;
        this.age = age;
        this.district = district;
        this.skillTrack = skillTrack;
        this.grantBalance = grantBalance;
    }

    public int getBeneficiaryId() {
        return beneficiaryId;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public String getDistrict() {
        return district;
    }

    public String getSkillTrack() {
        return skillTrack;
    }

    public double getGrantBalance() {
        return grantBalance;
    }

    public String checkGrantEligibility() {
        if (age < 18) {
            return "NOT ELIGIBLE - below the minimum age of 18.";
        } else if (age > 35) {
            return "NOT ELIGIBLE - above the maximum age of 35.";
        } else if (grantBalance > 0) {
            return "NOT ELIGIBLE - has already received a grant (balance: UGX " + grantBalance + ").";
        } else if (skillTrack.equalsIgnoreCase("None")) {
            return "NOT ELIGIBLE - must be enrolled in a skill track.";
        } else {
            return "ELIGIBLE - qualifies for a micro-grant.";
        }
    }
}

public class YouthBeneficiaryGUI extends JFrame {

    private ArrayList<YouthBeneficiary> beneficiaries = new ArrayList<>();

    private JTextField idField = new JTextField();
    private JTextField nameField = new JTextField();
    private JTextField ageField = new JTextField();
    private JTextField districtField = new JTextField();
    private JTextField skillField = new JTextField();
    private JTextField balanceField = new JTextField("0");
    private JTextField searchField = new JTextField(10);

    private DefaultTableModel tableModel;
    private JTable table;

    public YouthBeneficiaryGUI() {
        setTitle("Youth Beneficiary Management");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // sample records
        beneficiaries.add(new YouthBeneficiary(101, "Achieng Grace", 22, "Gulu", "Tailoring", 0));
        beneficiaries.add(new YouthBeneficiary(102, "Mugisha Brian", 30, "Mbarara", "Welding", 500000));
        beneficiaries.add(new YouthBeneficiary(103, "Namutebi Sarah", 16, "Kampala", "Catering", 0));

        // registration form (left side)
        JPanel form = new JPanel(new GridLayout(0, 2, 5, 8));
        form.add(new JLabel("Beneficiary ID:"));
        form.add(idField);
        form.add(new JLabel("Full Name:"));
        form.add(nameField);
        form.add(new JLabel("Age:"));
        form.add(ageField);
        form.add(new JLabel("District:"));
        form.add(districtField);
        form.add(new JLabel("Skill Track:"));
        form.add(skillField);
        form.add(new JLabel("Grant Balance (UGX):"));
        form.add(balanceField);

        JButton registerButton = new JButton("Register Beneficiary");
        registerButton.addActionListener(e -> registerBeneficiary());

        JPanel left = new JPanel(new BorderLayout(5, 10));
        left.setBorder(BorderFactory.createTitledBorder("Register Beneficiary"));
        left.add(form, BorderLayout.NORTH);
        left.add(registerButton, BorderLayout.SOUTH);
        left.setPreferredSize(new Dimension(300, 0));

        // table (centre)
        String[] columns = {"ID", "Full Name", "Age", "District", "Skill Track", "Grant Balance"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setEnabled(false);

        // bottom buttons
        JButton displayButton = new JButton("Display All");
        displayButton.addActionListener(e -> displayAll());

        JButton searchButton = new JButton("Search by ID");
        searchButton.addActionListener(e -> searchBeneficiary());

        JButton eligibilityButton = new JButton("Check Eligibility");
        eligibilityButton.addActionListener(e -> checkEligibility());

        JButton exitButton = new JButton("Exit");
        exitButton.addActionListener(e -> System.exit(0));

        JPanel bottom = new JPanel(new FlowLayout());
        bottom.add(displayButton);
        bottom.add(new JLabel("Enter ID:"));
        bottom.add(searchField);
        bottom.add(searchButton);
        bottom.add(eligibilityButton);
        bottom.add(exitButton);

        add(left, BorderLayout.WEST);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        displayAll();
    }

    private YouthBeneficiary findById(int id) {
        for (YouthBeneficiary b : beneficiaries) {
            if (b.getBeneficiaryId() == id) {
                return b;
            }
        }
        return null;
    }

    private void displayAll() {
        tableModel.setRowCount(0);
        for (YouthBeneficiary b : beneficiaries) {
            Object[] row = {b.getBeneficiaryId(), b.getFullName(), b.getAge(),
                    b.getDistrict(), b.getSkillTrack(), b.getGrantBalance()};
            tableModel.addRow(row);
        }
    }

    private void registerBeneficiary() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            String district = districtField.getText().trim();
            String skill = skillField.getText().trim();
            double balance = Double.parseDouble(balanceField.getText().trim());

            if (name.isEmpty() || district.isEmpty() || skill.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all the fields.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else if (findById(id) != null) {
                JOptionPane.showMessageDialog(this, "A beneficiary with ID " + id + " already exists.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                beneficiaries.add(new YouthBeneficiary(id, name, age, district, skill, balance));
                displayAll();
                clearForm();
                JOptionPane.showMessageDialog(this, name + " has been registered.",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID, age and grant balance must be numbers.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchBeneficiary() {
        try {
            int id = Integer.parseInt(searchField.getText().trim());
            boolean found = false;

            for (int i = 0; i < beneficiaries.size(); i++) {
                YouthBeneficiary b = beneficiaries.get(i);
                if (b.getBeneficiaryId() == id) {
                    String details = "ID: " + b.getBeneficiaryId()
                            + "\nFull Name: " + b.getFullName()
                            + "\nAge: " + b.getAge()
                            + "\nDistrict: " + b.getDistrict()
                            + "\nSkill Track: " + b.getSkillTrack()
                            + "\nGrant Balance: UGX " + b.getGrantBalance();
                    JOptionPane.showMessageDialog(this, details,
                            "Record Found", JOptionPane.INFORMATION_MESSAGE);
                    found = true;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "No record found for ID " + id + ".",
                        "Not Found", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID number.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void checkEligibility() {
        try {
            int id = Integer.parseInt(searchField.getText().trim());
            YouthBeneficiary b = findById(id);

            if (b == null) {
                JOptionPane.showMessageDialog(this, "No record found for ID " + id + ".",
                        "Not Found", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        b.getFullName() + " (age " + b.getAge() + "):\n" + b.checkGrantEligibility(),
                        "Grant Eligibility", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID number.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        districtField.setText("");
        skillField.setText("");
        balanceField.setText("0");
    }

    public static void main(String[] args) {
        new YouthBeneficiaryGUI().setVisible(true);
    }
}
