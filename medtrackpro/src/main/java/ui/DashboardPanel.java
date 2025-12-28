package ui;

import dao.PatientDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DashboardPanel extends JPanel {

    private DefaultTableModel model;
    private JLabel total, normal, critical;
    private Set<Integer> alerted = new HashSet<>();

    public DashboardPanel(MainFrame frame) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        add(header(frame), BorderLayout.NORTH);
        add(center(), BorderLayout.CENTER);
        add(footer(), BorderLayout.SOUTH);

        loadPatients();
        startRealtimeVitals();
    }

    /* ---------- HEADER ---------- */
    private JPanel header(MainFrame frame) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(new Color(22, 63, 110));
        p.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel t = new JLabel("MedTrack Pro - Patient Monitoring System");
        t.setForeground(Color.WHITE);
        t.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JButton logout = new JButton("Logout");
        logout.setBackground(Color.RED);
        logout.setForeground(Color.WHITE);

        p.add(t, BorderLayout.WEST);
        p.add(logout, BorderLayout.EAST);
        return p;
    }

    /* ---------- CENTER ---------- */
    private JPanel center() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);

        JPanel cards = new JPanel(new GridLayout(1,3,20,0));
        cards.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        total = card("Total Patients", Color.BLUE);
        normal = card("Normal", new Color(0,150,0));
        critical = card("Critical", Color.RED);

        cards.add(total);
        cards.add(normal);
        cards.add(critical);

        model = new DefaultTableModel(
                new String[]{"ID","Patient Name","Heart Rate","Temperature (°C)","SpO₂ (%)","Status"},0
        );

        JTable table = new JTable(model);
        table.setRowHeight(35);

        JScrollPane sp = new JScrollPane(table);

        p.add(cards, BorderLayout.NORTH);
        p.add(sp, BorderLayout.CENTER);

        return p;
    }

    /* ---------- FOOTER ---------- */
    private JPanel footer() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        p.setBackground(Color.WHITE);

        JButton add = new JButton("Add Patient");
        JButton del = new JButton("Delete Selected");

        add.addActionListener(e -> addPatient());
        del.addActionListener(e -> deletePatient());

        p.add(add);
        p.add(del);
        return p;
    }

    /* ---------- LOGIC ---------- */
    private void addPatient() {
        String name = JOptionPane.showInputDialog(this, "Patient Name:");
        if (name == null || name.isBlank()) return;

        new SwingWorker<Void,Void>() {
            protected Void doInBackground() throws Exception {
                PatientDAO.addPatient(name, 0, "");
                return null;
            }
            protected void done() {
                loadPatients();
            }
        }.execute();
    }

    private void deletePatient() {
        int row = model.getRowCount() - 1;
        if (row < 0) return;

        int id = (int) model.getValueAt(row, 0);

        new SwingWorker<Void,Void>() {
            protected Void doInBackground() throws Exception {
                PatientDAO.deletePatient(id);
                return null;
            }
            protected void done() {
                loadPatients();
            }
        }.execute();
    }

    private void loadPatients() {
        new SwingWorker<List<Object[]>,Void>() {
            protected List<Object[]> doInBackground() throws Exception {
                return PatientDAO.fetchPatients();
            }
            protected void done() {
                try {
                    model.setRowCount(0);
                    for (Object[] r : get()) model.addRow(r);
                    updateStats();
                } catch (Exception e) { e.printStackTrace(); }
            }
        }.execute();
    }

    private void startRealtimeVitals() {
        new Timer(3000, e -> {
            for (int i=0;i<model.getRowCount();i++) {
                int hr = 70 + (int)(Math.random()*50);
                double temp = 36 + Math.random()*3;
                int spo2 = 90 + (int)(Math.random()*10);

                String status =
                        (hr>110 || temp>38.5 || spo2<92) ? "CRITICAL":"NORMAL";

                model.setValueAt(hr,i,2);
                model.setValueAt(temp,i,3);
                model.setValueAt(spo2,i,4);
                model.setValueAt(status,i,5);

                int id = (int) model.getValueAt(i,0);
                if ("CRITICAL".equals(status) && !alerted.contains(id)) {
                    Toolkit.getDefaultToolkit().beep();
                    alerted.add(id);
                }
            }
            updateStats();
        }).start();
    }

    private void updateStats() {
        int t = model.getRowCount(), n=0, c=0;
        for (int i=0;i<t;i++)
            if ("CRITICAL".equals(model.getValueAt(i,5))) c++; else n++;

        total.setText("Total Patients: "+t);
        normal.setText("Normal: "+n);
        critical.setText("Critical: "+c);
    }

    private JLabel card(String text, Color color) {
        JLabel l = new JLabel(text+": 0", SwingConstants.CENTER);
        l.setFont(new Font("Segoe UI", Font.BOLD, 18));
        l.setForeground(color);
        l.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        return l;
    }
}
